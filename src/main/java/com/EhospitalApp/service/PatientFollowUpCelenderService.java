package com.EhospitalApp.service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.FollowUpCalendarDto;
import com.EhospitalApp.models.DoctorSlotAvailabilitySub;
import com.EhospitalApp.repo.CalendarRepository;
import com.EhospitalApp.repo.DoctorSlotAvailabilitySubRepository;
import com.EhospitalApp.repo.FollowUpCalendarRepository;

import io.jsonwebtoken.io.IOException;

@Service
public class PatientFollowUpCelenderService {

	@Autowired
	private JdbcTemplate jdbc;
	
	
	@Autowired
	private FollowUpCalendarRepository followUpCalendarRepository;
	
	
	@Autowired
	private CalendarRepository calendarRepository;
	
	@Autowired
	private DoctorSlotAvailabilitySubRepository doctorSlotAvailabilitySubRepository;

	
	@Autowired
	private NamedParameterJdbcTemplate jdbcNamed;
	 
	
	
	
	
	public List<FollowUpCalendarDto> fetchFollowUpCalendarData(
            int hospitalId, int deptId, int unitId, int clinicId, int docId,
            int appType, int appCat, String isAutoDoc, int calMonth,
            int isPAUser, int isPADoc) {

        // compute month start and end based on calMonth offset
        YearMonth ym = YearMonth.now().plusMonths(calMonth);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        // fetch rows for basic filters; we'll apply optional filters in java
        List<DoctorSlotAvailabilitySub> rows = doctorSlotAvailabilitySubRepository.findSlotsForRange(hospitalId, appType, deptId, start, end);

        // apply optional filters: unitId, clinicId (if provided), docId/isAutoDoc/isPAUser
        List<DoctorSlotAvailabilitySub> filtered = rows.stream()
                .filter(r -> unitId <= 0 || r.getId().getUnitId() == unitId)
                .filter(r -> clinicId <= 0 || r.getId().getClinicId() == clinicId)
                .filter(r -> {
                    if ("N".equalsIgnoreCase(isAutoDoc)) {
                        return r.getId().getDocId() == docId && (r.getIsPa() == null || r.getIsPa() == 0);
                    } else {
                        // isAutoDoc = Y => include all docs but filter out PA if needed
                        return (r.getIsPa() == null || r.getIsPa() == 0);
                    }
                })
                .collect(Collectors.toList());

        // Group by date
        Map<LocalDate, List<DoctorSlotAvailabilitySub>> byDate = filtered.stream()
                .collect(Collectors.groupingBy(d -> d.getId().getAppDate()));


        List<FollowUpCalendarDto> result = new ArrayList<>();

        // iterate every date in month and build DTO (ensures empty days included)
        for (LocalDate date = start; !date.isAfter(end); date = date.plusDays(1)) {
            List<DoctorSlotAvailabilitySub> dayRows = byDate.getOrDefault(date, Collections.emptyList());

            // aggregate sums for the day
            int counterActual = sum(dayRows, DoctorSlotAvailabilitySub::getCounterActual);
            int counterGiven = sum(dayRows, DoctorSlotAvailabilitySub::getCounterGiven);
            int counterAdvance = sum(dayRows, DoctorSlotAvailabilitySub::getCounterAdvance);
            int counterOverbook = sum(dayRows, DoctorSlotAvailabilitySub::getCounterOverbook);
            int portalCounterOverbook = sum(dayRows, DoctorSlotAvailabilitySub::getPortalCounterOverbook);
            int portalCounterGiven = sum(dayRows, DoctorSlotAvailabilitySub::getPortalCounterGiven);

            int webActual = sum(dayRows, DoctorSlotAvailabilitySub::getWebActual);
            int webGiven = sum(dayRows, DoctorSlotAvailabilitySub::getWebGiven);
            int webAdvance = sum(dayRows, DoctorSlotAvailabilitySub::getWebAdvance);
            int portalWebOverbook = sum(dayRows, DoctorSlotAvailabilitySub::getPortalWebOverbook);
            int portalWebGiven = sum(dayRows, DoctorSlotAvailabilitySub::getPortalWebGiven);

            int phoneActual = sum(dayRows, DoctorSlotAvailabilitySub::getPhoneActual);
            int phoneGiven = sum(dayRows, DoctorSlotAvailabilitySub::getPhoneGiven);

            int emailActual = sum(dayRows, DoctorSlotAvailabilitySub::getEmailActual);
            int emailGiven = sum(dayRows, DoctorSlotAvailabilitySub::getEmailGiven);

            int otherActual = sum(dayRows, DoctorSlotAvailabilitySub::getOtherActual);
            int otherGiven = sum(dayRows, DoctorSlotAvailabilitySub::getOtherGiven);

            // decide totals — follow legacy logic:
            // If date == today use portal_*_overbook for totals (if present) else use *_advance for future dates
            boolean isToday = date.equals(LocalDate.now());
            int counterTotal = isToday ? (portalCounterOverbook > 0 ? portalCounterOverbook : counterOverbook) : (counterAdvance > 0 ? counterAdvance : counterOverbook);
            int webTotal = isToday ? (portalWebOverbook > 0 ? portalWebOverbook : webOverbookFallback(dayRows)) : (webAdvance > 0 ? webAdvance : webOverbookFallback(dayRows));
            int phoneTotal = phoneActual;     // fallback: use actual if no advance/overbook defined
            int emailTotal = emailActual;
            int otherTotal = otherActual;

            // remaining values:
            int counterRemaning = counterTotal - counterGiven;
            int webRemaning = webTotal - webGiven;
            int phoneRemaning = phoneTotal - phoneGiven;
            int emailRemaning = emailTotal - emailGiven;
            int otherRemaning = otherTotal - otherGiven;

            int counterActualRemaning = counterActual - counterGiven;
            int webActualRemaning = webActual - webGiven;
            int phoneActualRemaning = phoneActual - phoneGiven;
            int emailActualRemaning = emailActual - emailGiven;
            int otherActualRemaning = otherActual - otherGiven;

            // compute flag following appCat logic
            int flag = 1;
            switch (appCat) {
                case 0:
                    flag = (counterRemaning <= 0) ? 2 : (counterActualRemaning <= 0 ? 3 : 1);
                    break;
                case 1:
                    flag = (webRemaning <= 0) ? 2 : (webActualRemaning <= 0 ? 3 : 1);
                    break;
                case 2:
                    flag = (phoneRemaning <= 0) ? 2 : (phoneActualRemaning <= 0 ? 3 : 1);
                    break;
                case 3:
                    flag = (emailRemaning <= 0) ? 2 : (emailActualRemaning <= 0 ? 3 : 1);
                    break;
                case 4:
                    flag = (otherRemaning <= 0) ? 2 : (otherActualRemaning <= 0 ? 3 : 1);
                    break;
                default:
                    flag = 1;
            }

            // Build on_mouse string in same pattern as legacy:
            // "'counterRemaning/counterTotal','webRemaning/webTotal',...'dd/MM/yyyy'"
            String onMouse = String.join(",",
                    wrap(counterRemaning, counterTotal),
                    wrap(webRemaning, webTotal),
                    wrap(phoneRemaning, phoneTotal),
                    wrap(emailRemaning, emailTotal),
                    wrap(otherRemaning, otherTotal),
                    "'" + date.format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "'"
            );

            // if no rows for that date, set flag 0 and empty onMouse (legacy used union to include date rows)
            int outFlag = dayRows.isEmpty() ? 0 : flag;
            String outOnMouse = dayRows.isEmpty() ? "" : onMouse;

            FollowUpCalendarDto dto = new FollowUpCalendarDto(outFlag, outOnMouse, date);
            result.add(dto);
        }

        // result is already ordered by date because we iterated dates in order
        return result;
    }

	private static <T> int sum(List<T> rows, java.util.function.Function<T, Integer> getter) {
		return rows.stream().map(getter).filter(Objects::nonNull).mapToInt(Integer::intValue).sum();
	}

	private static String wrap(int rem, int total) {
		return "'" + Math.max(0, rem) + "/" + Math.max(0, total) + "'";
	}

	private static int webOverbookFallback(List<DoctorSlotAvailabilitySub> rows) {
		// attempt to sum web_overbook if present; return 0 otherwise
		return rows.stream().map(DoctorSlotAvailabilitySub::getWebOverbook).filter(Objects::nonNull)
				.mapToInt(Integer::intValue).sum();
	}
	
	
	
	
	
	
	public Map<String, Object> PrepareAppointmentCalenderFollowup(int hospitalId, int deptId, int unitId, int clinicId,
			int roomId, int docId, int appType, int appCat, String isAutoDoc, int calMonth, int isPAUser, int isPADoc) throws IOException, java.io.IOException {

		Map<String, Object> outerData = new HashMap<>();

		// 1) event calendar (holidays + employee_event_calender)
		List<Map<String, Object>> eventCalendar = fetchEventCalendar(hospitalId, calMonth, clinicId, docId);

		// 2) first month first day / clinic info
		List<Map<String, Object>> startDay = fetchStartDay(hospitalId, deptId, calMonth);

		// 3) calendar data (big SQL)
		List<Map<String, Object>> calendarData = calendarRepository.fetchCalendarDataFollowUp(hospitalId, deptId, unitId, clinicId, docId, appType,
				appCat, isAutoDoc, calMonth, isPAUser, isPADoc);

		outerData.put("eventCalender", eventCalendar);
		outerData.put("startDay", startDay);
		outerData.put("calenderData", calendarData);

		return outerData;

	}

	
	public List<Map<String, Object>> fetchEventCalendar(int hospitalId, int calMonth, Integer clinicId, Integer docId) {
		int[] monthYear = computeMonthYearLegacy(calMonth);
		int targetMonth = monthYear[0]; // 1–12
		int targetYear = monthYear[1];

		int aiimsHosId = (hospitalId == 4) ? 0 : hospitalId;

		String sql = "SELECT calender_month, calender_day, event_name, leave_type FROM hr.event_calender "
				+ "WHERE classification = :aiimsHosId AND calender_year = :year AND calender_month = :month "
				+ "AND to_date(calender_year::text||'-'||calender_month::text||'-'||calender_day::text,'yyyy-MM-dd') > current_date "
				+ "UNION " + "SELECT calender_month, calender_day, 'Holiday' as event_name, 'GH' as leave_type "
				+ "FROM hr.employee_event_calender WHERE hospital_id = :hospitalId AND calender_year = :year AND calender_month = :month "
				+ "AND clinic_id = :clinicId AND employee_id = :docId "
				+ "AND to_date(calender_year::text||'-'||calender_month::text||'-'||calender_day::text,'yyyy-MM-dd') > current_date "
				+ "ORDER BY calender_day";

		MapSqlParameterSource params = new MapSqlParameterSource().addValue("aiimsHosId", aiimsHosId)
				.addValue("hospitalId", hospitalId).addValue("month", targetMonth).addValue("year", targetYear)
				.addValue("clinicId", clinicId).addValue("docId", docId);

		try {
			return jdbcNamed.queryForList(sql, params);
		} catch (Exception ex) {
			return Collections.emptyList();
		}
	}

	public List<Map<String, Object>> fetchStartDay(int hospitalId, int deptId, int calMonth) {
		String sql = "SELECT clinic_id, clinic_name, "
				+ "EXTRACT(DOW FROM date_trunc('month', (current_date + interval ':calMonth month')::date))::int AS temp_1st_day_id "
				+ "FROM (SELECT clinic_name, clinic_id FROM mas_clinic WHERE hospitalid = :hospitalId AND clinic_id = "
				+ "(SELECT clinic_id FROM appointment.mas_department_clinic WHERE hospital_id = :hospitalId AND dept_id = :deptId "
				+ "ORDER BY clinic_id LIMIT 1)) t";

		sql = sql.replace(":calMonth", String.valueOf(calMonth));

		MapSqlParameterSource params = new MapSqlParameterSource().addValue("hospitalId", hospitalId).addValue("deptId",
				deptId);

		try {
			List<Map<String, Object>> rows = jdbcNamed.queryForList(sql, params);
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

	@SuppressWarnings("deprecation")
	public List<Map<String, Object>> fetchCalendarData(
	        int hospitalId, int deptId, int unitId, int clinicId, int docId,
	        int appType, int appCat, String isAutoDoc, int calMonth,
	        int isPAUser, int isPADoc) throws IOException, java.io.IOException {
	
		return followUpCalendarRepository.getCalendarData(hospitalId, deptId, appType, unitId, clinicId, docId, calMonth);
	}

	private int[] computeMonthYearLegacy(int calMonthOffset) {
		Calendar cal = Calendar.getInstance();
		int month = cal.get(Calendar.MONTH); // 0–11
		int year = cal.get(Calendar.YEAR);

		month += calMonthOffset;

		if (month > 11) {
			year += month / 12;
			month = month % 12;
		}

		return new int[] { month + 1, year };
	}

}
