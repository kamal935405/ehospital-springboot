package com.EhospitalApp.repo;

import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CalendarRepository {

	private final NamedParameterJdbcTemplate jdbc;

	@Autowired
	public CalendarRepository(NamedParameterJdbcTemplate jdbc) {
		this.jdbc = jdbc;
	}

	public List<Map<String, Object>> fetchEventCalendar(int hospitalId, int calMonth, Integer clinicId, Integer docId) {

		int[] monthYear = computeMonthYearLegacy(calMonth);
		int targetMonth = monthYear[0]; // 1–12
		int targetYear = monthYear[1];

		String sql = "select holi_month as calender_month, holi_day as calender_day, holi_description as event_name, 'GH'::text as leave_type "
				+ "FROM hr.mas_holiday where holiday_association = :hospitalId and holi_year = :year and holi_month = :month "
				+ "and to_date(holi_year::text||'-'||holi_month::text||'-'||holi_day::text,'yyyy-MM-dd') > current_date "
				+ "union " + "SELECT calender_month, calender_day, 'Holiday' as event_name, 'GH' as leave_type "
				+ "FROM hr.employee_event_calender WHERE hospital_id = :hospitalId and calender_year = :year and calender_month = :month "
				+ "and clinic_id = :clinicId and employee_id = :docId "
				+ "and to_date(calender_year::text||'-'||calender_month::text||'-'||calender_day::text,'yyyy-MM-dd') > current_date "
				+ "order by calender_day";

		MapSqlParameterSource params = new MapSqlParameterSource().addValue("hospitalId", hospitalId)
				.addValue("month", targetMonth).addValue("year", targetYear).addValue("clinicId", clinicId)
				.addValue("docId", docId);

		try {
			return jdbc.queryForList(sql, params);
		} catch (Exception ex) {
			return Collections.emptyList();
		}
	}

	public List<Map<String, Object>> fetchStartDay(int hospitalId, int deptId, int calMonth) {
		String sql = "select clinic_id, clinic_name, extract(dow from date_trunc('month', (current_date + interval ':calMonth month')::date))::int as temp_1st_day_id "
				+ "from (select get_clinic_name(hospital_id,clinic_id) AS clinic_name, clinic_id from appointment.mas_department_clinic where hospital_id = :hospitalId and dept_id = :deptId union select ' '::text as clinic_name, 0::integer as clinic_id order by clinic_id desc limit 1) t";

		sql = sql.replace(":calMonth", String.valueOf(calMonth));

		MapSqlParameterSource params = new MapSqlParameterSource().addValue("hospitalId", hospitalId).addValue("deptId",
				deptId);

		try {
			List<Map<String, Object>> rows = jdbc.queryForList(sql, params);
			if (rows.isEmpty())
				return Collections.emptyList();
			Map<String, Object> r = new HashMap<>();
			r.put("first_mnt_1st_day", rows.get(0).get("temp_1st_day_id"));
			r.put("clinic_id", rows.get(0).get("clinic_id"));
			r.put("clinic_name", rows.get(0).get("clinic_name"));
			return Collections.singletonList(r);
		} catch (Exception ex) {
			return Collections.emptyList();
		}
	}

	public List<Map<String, Object>> fetchCalendarData(int hospitalId, int deptId, int unitId, int clinicId, int docId,
			int appType, int appCat, String isAutoDoc, int calMonth, int isPAUser, int isPADoc) {
		// This method recreates the very large SQL from the original.
		// For clarity we build it step by step. You may prefer to move this into a DB
		// view.

		StringBuilder sql = new StringBuilder();

		// Start of conditional flag prefix
		if (hospitalId == 4 && appType == 0 && (deptId == 14 || deptId == 16 || deptId == 17)) {
			sql.append(
					"select case when app_date<=current_date+2 then 4 else case when trim(upper(to_char(app_date::date, 'Day')))=upper('SUNDAY') then 5 else sum(flag) end end as flag, ");
		} else if (hospitalId != 5009 && hospitalId != 5010) {
			sql.append(
					"select case when app_date<=current_date then 4 else case when trim(upper(to_char(app_date::date, 'Day')))=upper('SUNDAY') then 5 else sum(flag) end end as flag, ");
		} else {
			sql.append(
					"select case when app_date<current_date then 4 else case when app_date=current_date and (extract(hour from current_timestamp)*60 +extract(minute from current_timestamp))::integer>780 then 4 else  sum(flag) end end as flag, ");
		}

		sql.append(
				" string_agg(on_mouse,'') as on_mouse, app_date,to_char(app_date,'dd/MM/yyyy') as app_date_, to_char(app_date,'MM') as mon_, to_char(app_date,'dd') as day_ , to_char(app_date,'yyyy') as yr_ from  (select flag,on_mouse,app_date from (select ");

		// app_cat dependent part
		switch (appCat) {
		case 0:
			sql.append(
					" case when counter_remaning<=0 then 2 else case when counter_actual_remaning<=0 then 3 else 1 end end as flag , ");
			break;
		case 1:
			sql.append(
					" case when web_remaning<=0 then 2 else case when web_actual_remaning<=0 then 3 else  1 end end as flag, ");
			break;
		case 2:
			sql.append(
					" case when phone_remaning<=0 then 2 else case when phone_actual_remaning<=0 then 3 else  1 end end as flag, ");
			break;
		case 3:
			sql.append(
					" case when email_remaning<=0 then 2 else case when email_actual_remaning<=0 then 3 else  1 end end as flag, ");
			break;
		case 4:
			sql.append(
					" case when other_remaning<=0 then 2 else case when other_actual_remaning<=0 then 3 else  1 end end as flag, ");
			break;
		default:
			sql.append(" 1 as flag, ");
		}

		// Remaining long SQL - for brevity we append the rest of the original SQL
		// structure.
		sql.append(
				" ''''||case when counter_remaning <0 then 0 else counter_remaning end||'/'||counter_total||''','''||case when web_remaning<0 then 0 else web_remaning end ||'/'||web_total||''','''||phone_remaning||'/'||phone_total||''','''||email_remaning||'/'||email_total||''','''||other_remaning||'/'||other_total||''','''||to_char(app_date,'dd/MM/yyyy') ||'''' as on_mouse, app_date,counter_total,counter_given,counter_remaning,web_total,web_given,web_remaning,phone_total,phone_given,phone_remaning, email_total,email_given,email_remaning,other_total,other_given,other_remaning from  (select app_date,counter_actual-counter_given as counter_actual_remaning,web_actual-web_given as web_actual_remaning, phone_actual-phone_given as phone_actual_remaning,email_actual-email_given as email_actual_remaning, other_actual-other_given as other_actual_remaning,counter_total,counter_given,counter_total-counter_given as counter_remaning,web_total,web_given, web_total-web_given as web_remaning,phone_total,phone_given,phone_total-phone_given as phone_remaning,email_total, email_given,email_total-email_given as email_remaning,other_total,other_given,other_total-other_given as other_remaning from (select app_date,sum(coalesce(counter_actual,0))  as counter_actual,sum(coalesce(web_actual,0))  as web_actual,sum(coalesce(phone_actual,0))  as phone_actual, sum(coalesce(email_actual,0))  as email_actual,sum(coalesce(other_actual,0))  as other_actual, ");

		if (hospitalId != 5009 && hospitalId != 5010) {
			sql.append(
					" case when app_date=current_date then sum(coalesce(counter_overbook,0)) when app_date>current_date  then sum(coalesce(counter_advance,0)) end as counter_total,sum(coalesce(counter_given,0)) as counter_given, case when app_date=current_date then sum(coalesce(web_overbook,0)) when app_date>current_date then sum(coalesce(web_advance,0)) end as web_total, sum(coalesce(web_given,0)) as web_given,case when app_date=current_date then sum(coalesce(phone_overbook,0)) when app_date>current_date  then sum(coalesce(phone_advance,0)) end as phone_total,sum(coalesce(phone_given,0)) as phone_given,case when app_date=current_date  then sum(coalesce(email_overbook,0)) when app_date>current_date then sum(coalesce(email_advance,0)) end as email_total, sum(coalesce(email_given,0)) as email_given,case when app_date=current_date then sum(coalesce(other_overbook,0))  when app_date>current_date then sum(coalesce(other_advance,0)) end as other_total,sum(coalesce(other_given,0)) as other_given ");
		} else {
			sql.append(
					" case when app_date=current_date then sum(coalesce(counter_advance,0)) when app_date>current_date  then sum(coalesce(counter_advance,0)) end as counter_total,sum(coalesce(counter_given,0)) as counter_given, case when app_date=current_date then sum(coalesce(web_advance,0)) when app_date>current_date then sum(coalesce(web_advance,0)) end as web_total, sum(coalesce(web_given,0)) as web_given,case when app_date=current_date then sum(coalesce(phone_advance,0)) when app_date>current_date  then sum(coalesce(phone_advance,0)) end as phone_total,sum(coalesce(phone_given,0)) as phone_given,case when app_date=current_date  then sum(coalesce(email_advance,0)) when app_date>current_date then sum(coalesce(email_advance,0)) end as email_total, sum(coalesce(email_given,0)) as email_given,case when app_date=current_date then sum(coalesce(other_advance,0))  when app_date>current_date then sum(coalesce(other_advance,0)) end as other_total,sum(coalesce(other_given,0)) as other_given ");
		}

		sql.append(
				" from (select app_date,dept_id,unit_id,clinic_id,doc_id,counter_actual,web_actual,phone_actual,email_actual,other_actual,case when app_date=current_date then portal_counter_overbook else counter_overbook end as counter_overbook,counter_advance,case when app_date=current_date then portal_counter_given else counter_given end as  counter_given,case when app_date=current_date then portal_web_overbook else web_overbook end as  web_overbook,web_advance,case when app_date=current_date then portal_web_given else web_given end as web_given,phone_overbook,phone_advance,phone_given,email_overbook,email_advance,email_given,other_overbook,other_advance,other_given  from appointment.doctor_slot_availability_sub ");

		sql.append(" where hospital_id = :hospitalId and app_type = :appType and dept_id = :deptId ");
		if (hospitalId == 4)
			sql.append(" and is_ors_display=1 ");
		if (unitId > 0)
			sql.append(" and unit_id = :unitId ");

		sql.append(
				" and clinic_id = ( select clinic_id from appointment.mas_department_clinic where hospital_id = :hospitalId and dept_id = :deptId order by clinic_id limit 1 ) ");

		if ("N".equalsIgnoreCase(isAutoDoc)) {
			sql.append(" and doc_id = :docId ");
		} else if ("Y".equalsIgnoreCase(isAutoDoc)) {
			sql.append(" and is_pa = 0 AND is_vacation = false ");
		}

		sql.append(" and is_available = true and app_date < valid_upto ");

		if (appCat == 3) {
			sql.append(" and (app_date = current_date) ");
		} else if (isPAUser == 0) {
			if (appType == 0) {
				if (isPADoc == 1) {
					sql.append(" and (app_date = current_date) ");
				} else if (calMonth == 0) {
					sql.append(" and (app_date between (current_date + interval '" + calMonth
							+ " month')::date and (date_trunc('month', (current_date + interval '" + calMonth
							+ " month')::date)+'1month'::interval-'1day'::interval)::date) ");
				} else {
					sql.append(" and (app_date between date_trunc('month', (current_date + interval '" + calMonth
							+ " month')::date)::date and (date_trunc('month', (current_date + interval '" + calMonth
							+ " month')::date)+'1month'::interval-'1day'::interval)::date) ");
				}
			} else if (calMonth == 0) {
				sql.append(" and (app_date between (current_date + interval '" + calMonth
						+ " month')::date and (date_trunc('month', (current_date + interval '" + calMonth
						+ " month')::date)+'1month'::interval-'1day'::interval)::date) ");
			} else {
				sql.append(" and (app_date between date_trunc('month', (current_date + interval '" + calMonth
						+ " month')::date)::date and (date_trunc('month', (current_date + interval '" + calMonth
						+ " month')::date)+'1month'::interval-'1day'::interval)::date) ");
			}
		} else if (calMonth == 0) {
			sql.append(" and (app_date between (current_date+1 + interval '" + calMonth
					+ " month')::date and (date_trunc('month', (current_date + interval '" + calMonth
					+ " month')::date)+'1month'::interval-'1day'::interval)::date) ");
		} else {
			sql.append(" and (app_date between date_trunc('month', (current_date+1 + interval '" + calMonth
					+ " month')::date)::date and (date_trunc('month', (current_date + interval '" + calMonth
					+ " month')::date)+'1month'::interval-'1day'::interval)::date) ");
		}

		sql.append(
				" and app_date <= current_date + (select day_limit_new_app from mas_clinic where hospitalid = :hospitalId and clinic_id = (select clinic_id from appointment.mas_department_clinic where hospital_id = :hospitalId and dept_id = :deptId order by clinic_id limit 1)) group by app_date,case when app_date=current_date then portal_counter_overbook else counter_overbook end ,case when app_date=current_date then portal_counter_given else counter_given end,case when app_date=current_date then portal_web_overbook else web_overbook end ,case when app_date=current_date then portal_web_given else web_given end,dept_id,unit_id,clinic_id,doc_id,counter_actual,web_actual,phone_actual,email_actual,other_actual,counter_advance,web_advance,phone_overbook,phone_advance,phone_given,email_overbook,email_advance,email_given,other_overbook,other_advance,other_given ) f ");

		sql.append("  group by app_date  ");
		sql.append(" )t)t1");
		sql.append(
				" )t2 union select 0 as flag,'' as on_mouse,dt::date as app_date from  generate_series(date_trunc('month', (current_date + interval '"
						+ calMonth + " month')::date),  (date_trunc('month', (current_date + interval '" + calMonth
						+ " month')::date)+'1month'::interval-'1day'::interval)::date, '1 day'::interval) dt)t3 group by  app_date order by app_date");

		MapSqlParameterSource params = new MapSqlParameterSource().addValue("hospitalId", hospitalId)
				.addValue("deptId", deptId).addValue("unitId", unitId).addValue("clinicId", clinicId)
				.addValue("docId", docId).addValue("appType", appType).addValue("calMonth", calMonth);

		try {
			// named parameter template for this SQL (note: some parts of the SQL were
			// injected because of interval usage)
			return jdbc.queryForList(sql.toString(), params);
		} catch (Exception ex) {
			ex.printStackTrace();
			return Collections.emptyList();
		}
	}

	private int[] computeMonthYearLegacy(int calMonthOffset) {
		Calendar cal = Calendar.getInstance();

		int month = cal.get(Calendar.MONTH); // 0–11
		int year = cal.get(Calendar.YEAR);

		// Apply offset
		month += calMonthOffset;

		// Adjust year/month if overflow occurs
		if (month > 11) {
			year += month / 12;
			month = month % 12; // keep month in 0–11
		}

		// Convert month to 1–12 format before returning
		return new int[] { month + 1, year };
	}

	
	  public List<Map<String, Object>> fetchCalendarDataFollowUp(int hospital_id, int dept_id, int unit_id, int clinic_id, int doc_id,
				int appType, int app_cat, String is_auto_doc, int cal_month, int isPAUser, int isPADoc) {
			
			
			int app_type = 1;
			
			String sql_query = "";

			 if (hospital_id != 4 || dept_id != 14 && dept_id != 16 && dept_id != 17) {
	            sql_query = "select case when app_date<=current_date then 4 else  sum(flag)  end as flag, ";
	         } else {
	            sql_query = "select case when app_date<=current_date+2 then 4 else  sum(flag)  end as flag, ";
	         }

			sql_query = sql_query + " string_agg(on_mouse,'') as on_mouse, app_date,to_char(app_date,'dd/MM/yyyy') as app_date_, to_char(app_date,'MM') as mon_, to_char(app_date,'dd') as day_ , to_char(app_date,'yyyy') as yr_ from  (select flag,on_mouse,app_date from (select ";
	         if (app_cat == 0) {
	            sql_query = sql_query + " case when counter_remaning<=0 then 2 else case when counter_actual_remaning<=0 then 3 else 1 end end as flag , ";
	         } else if (app_cat == 1) {
	            sql_query = sql_query + " case when web_remaning<=0 then 2 else case when web_actual_remaning<=0 then 3 else  1 end end as flag, ";
	         } else if (app_cat == 2) {
	            sql_query = sql_query + " case when phone_remaning<=0 then 2 else case when phone_actual_remaning<=0 then 3 else  1 end end as flag, ";
	         } else if (app_cat == 3) {
	            sql_query = sql_query + " case when email_remaning<=0 then 2 else case when email_actual_remaning<=0 then 3 else  1 end end as flag, ";
	         } else if (app_cat == 4) {
	            sql_query = sql_query + " case when other_remaning<=0 then 2 else case when other_actual_remaning<=0 then 3 else  1 end end as flag, ";
	         }
			 
			 
			 

			sql_query = sql_query + " ''''||case when counter_remaning <0 then 0 else counter_remaning end||'/'||counter_total||''','''||case when web_remaning<0 then 0 else web_remaning end ||'/'||web_total||''','''||phone_remaning||'/'||phone_total||''','''||email_remaning||'/'||email_total||''','''||other_remaning||'/'||other_total||''','''||to_char(app_date,'dd/MM/yyyy') ||'''' as on_mouse, app_date,counter_total,counter_given,counter_remaning,web_total,web_given,web_remaning,phone_total,phone_given,phone_remaning, email_total,email_given,email_remaning,other_total,other_given,other_remaning from  (select app_date,counter_actual-counter_given as counter_actual_remaning,web_actual-web_given as web_actual_remaning, phone_actual-phone_given as phone_actual_remaning,email_actual-email_given as email_actual_remaning, other_actual-other_given as other_actual_remaning,counter_total,counter_given,counter_total-counter_given as counter_remaning,web_total,web_given, web_total-web_given as web_remaning,phone_total,phone_given,phone_total-phone_given as phone_remaning,email_total, email_given,email_total-email_given as email_remaning,other_total,other_given,other_total-other_given as other_remaning from (select app_date,sum(coalesce(counter_actual,0))  as counter_actual,sum(coalesce(web_actual,0))  as web_actual,sum(coalesce(phone_actual,0))  as phone_actual, sum(coalesce(email_actual,0))  as email_actual,sum(coalesce(other_actual,0))  as other_actual, case when app_date=current_date then sum(coalesce(counter_overbook,0)) when app_date>current_date  then sum(coalesce(counter_advance,0)) end as counter_total,sum(coalesce(counter_given,0)) as counter_given, case when app_date=current_date then sum(coalesce(web_overbook,0)) when app_date>current_date then sum(coalesce(web_advance,0)) end as web_total, sum(coalesce(web_given,0)) as web_given,case when app_date=current_date then sum(coalesce(phone_overbook,0)) when app_date>current_date  then sum(coalesce(phone_advance,0)) end as phone_total,sum(coalesce(phone_given,0)) as phone_given,case when app_date=current_date  then sum(coalesce(email_overbook,0)) when app_date>current_date then sum(coalesce(email_advance,0)) end as email_total, sum(coalesce(email_given,0)) as email_given,case when app_date=current_date then sum(coalesce(other_overbook,0))  when app_date>current_date then sum(coalesce(other_advance,0)) end as other_total,sum(coalesce(other_given,0)) as other_given  from (select app_date,dept_id,unit_id,clinic_id,doc_id,counter_actual,web_actual,phone_actual,email_actual,other_actual,case when app_date=current_date then portal_counter_overbook else counter_overbook end as counter_overbook,counter_advance,case when app_date=current_date then portal_counter_given else counter_given end as  counter_given,case when app_date=current_date then portal_web_overbook else web_overbook end as  web_overbook,web_advance,case when app_date=current_date then portal_web_given else web_given end as web_given,phone_overbook,phone_advance,phone_given,email_overbook,email_advance,email_given,other_overbook,other_advance,other_given  from appointment.doctor_slot_availability_sub  ";
	         sql_query = sql_query + " where hospital_id=" + hospital_id + " and app_type=" + app_type + " and dept_id=" + dept_id + "";
	         if (hospital_id == 4) {
	            sql_query = sql_query + " and is_ors_display=1 ";
	         }

	         if (unit_id > 0) {
	            sql_query = sql_query + " and unit_id=" + unit_id + "";
	         }

	         if (clinic_id > 0) {
	            sql_query = sql_query + " and clinic_id=" + clinic_id;
	         } else {
	            sql_query = sql_query + " and clinic_id=( select clinic_id from appointment.mas_department_clinic where hospital_id=" + hospital_id + " and dept_id=" + dept_id + " order by clinic_id limit 1 ) ";
	         }

	         if (doc_id == 0) {
	            is_auto_doc = "Y";
	         }

	         if (is_auto_doc.equalsIgnoreCase("N")) {
	            sql_query = sql_query + " and doc_id=" + doc_id + " and is_pa=0 ";
	         } else if (is_auto_doc.equalsIgnoreCase("Y")) {
	            sql_query = sql_query + " and is_pa=0 ";
	         }

	         sql_query = sql_query + "and is_available=true and app_date<valid_upto ";
	         if (cal_month == 0) {
	            sql_query = sql_query + " and (app_date between   (current_date + interval '" + cal_month + " month')::date and (date_trunc('month',  (current_date + interval '" + cal_month + " month')::date)+'1month'::interval-'1day'::interval)::date) ";
	         } else {
	            sql_query = sql_query + " and (app_date between  date_trunc('month', (current_date + interval '" + cal_month + " month')::date)::date  and (date_trunc('month',  (current_date + interval '" + cal_month + " month')::date)+'1month'::interval-'1day'::interval)::date) ";
	         }

	         sql_query = sql_query + " and app_date<=current_date+(select day_limit_followup_app from mas_clinic where hospitalid=" + hospital_id + " and clinic_id=(select clinic_id from appointment.mas_department_clinic where hospital_id=" + hospital_id + " and  dept_id=" + dept_id + " order by clinic_id limit 1))   ";
	         sql_query = sql_query + " group by app_date,case when app_date=current_date then portal_counter_overbook else counter_overbook end ,case when app_date=current_date then portal_counter_given else counter_given end,case when app_date=current_date then portal_web_overbook else web_overbook end ,case when app_date=current_date then portal_web_given else web_given end,dept_id,unit_id,clinic_id,doc_id,counter_actual,web_actual,phone_actual,email_actual,other_actual,counter_advance,web_advance,phone_overbook,phone_advance,phone_given,email_overbook,email_advance,email_given,other_overbook,other_advance,other_given ) f ";
	         sql_query = sql_query + "  group by app_date  ";
	         sql_query = sql_query + " )t)t1";
	         sql_query = sql_query + " )t2 union select 0 as flag,'' as on_mouse,dt::date as app_date from  generate_series(date_trunc('month', (current_date + interval '" + cal_month + " month')::date),  (date_trunc('month', (current_date + interval '" + cal_month + " month')::date)+'1month'::interval-'1day'::interval)::date, '1 day'::interval) dt)t3 group by  app_date order by app_date";


			MapSqlParameterSource params = new MapSqlParameterSource().addValue("hospitalId", hospital_id)
					.addValue("deptId", dept_id).addValue("unitId", unit_id).addValue("clinicId", clinic_id)
					.addValue("docId", doc_id).addValue("appType", appType).addValue("calMonth", cal_month);

			try {

				 List<Map<String, Object>> queryForList = jdbc.queryForList(sql_query.toString(), params);
				 return queryForList;
				
			} catch (Exception ex) {
				ex.printStackTrace();
				return Collections.emptyList();
			}
		}

}
