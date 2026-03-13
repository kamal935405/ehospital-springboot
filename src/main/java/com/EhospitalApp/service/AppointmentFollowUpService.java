package com.EhospitalApp.service;

import java.math.BigDecimal;
import java.net.URLDecoder;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.FixAppointmentFollowUpResponseDTO;
import com.EhospitalApp.dto.FixAppointmentFollowUpResponseFinalDTO;
import com.EhospitalApp.dto.FollowUpFixRequestDTO;
import com.EhospitalApp.repo.DoctorSlotAvailabilitySubRepository;

@Service
public class AppointmentFollowUpService {

	@Autowired
	private DoctorSlotAvailabilitySubRepository doctorSlotAvailabilitySubRepository;
	
	@Autowired
    private JdbcTemplate jdbcTemplate;
	
	

	/*
	 * public FixAppointmentFollowUpResponseDTO
	 * save_fix_appointmnet_followup(FollowUpFixRequestDTO dto) {
	 * 
	 * String tmpAppId = "0"; String appTimeStr = "08:00"; // or dynamic String
	 * isAutoDoc = dto.getAppType() == 1 ? "N" : "Y"; String isWithUhid = "Y"; int
	 * appCat = 0; int entrySource = 7;
	 * 
	 * // Convert dd/MM/yyyy → java.sql.Date Date sqlDate =
	 * convertToSqlDate(dto.getAppDate());
	 * 
	 * Map<String, Object> out =
	 * doctorSlotAvailabilitySubRepository.saveFollowUpAppointment(
	 * dto.getHospitalId(), dto.getDeptId(), dto.getUnitId(), dto.getClinicId(),
	 * dto.getRoomId(), dto.getDocId(), sqlDate, dto.getRegNo(), tmpAppId,
	 * dto.getUid(), dto.getEntSystem(), dto.getAppType(), appCat, appTimeStr,
	 * isAutoDoc, isWithUhid, entrySource );
	 * 
	 * return convertToDto(out, dto.getAppDate()); }
	 * 
	 * private Date convertToSqlDate(String appDate) { try { java.util.Date utilDate
	 * = new SimpleDateFormat("dd/MM/yyyy").parse(appDate); return new
	 * java.sql.Date(utilDate.getTime()); } catch (Exception e) { throw new
	 * RuntimeException("Invalid date format. Expected dd/MM/yyyy"); } }
	 * 
	 * 
	 * private FixAppointmentFollowUpResponseDTO convertToDto(Map<String, Object>
	 * map, String confirmAppDate) {
	 * 
	 * FixAppointmentFollowUpResponseDTO dto = new
	 * FixAppointmentFollowUpResponseDTO();
	 * 
	 * dto.setErrorCode((Integer) map.getOrDefault("out_error_int", 1));
	 * dto.setAppointmentId( (map.get("out_appointment_id") != null) ?
	 * Integer.parseInt(map.get("out_appointment_id").toString()) : 0);
	 * dto.setQueueNo((Integer) map.getOrDefault("out_queue_no", 0));
	 * 
	 * dto.setDeptName((String) map.getOrDefault("out_dept_name", "NA"));
	 * dto.setClinicName((String) map.getOrDefault("out_clinic_name", "NA"));
	 * dto.setDocName((String) map.getOrDefault("out_doctor_name", "NA"));
	 * dto.setErrorString((String) map.getOrDefault("out_error_str", "NA"));
	 * dto.setRoomName((String) map.getOrDefault("out_room_name", "NA"));
	 * dto.setHid((String) map.getOrDefault("out_hid", "NA"));
	 * dto.setAppTime((String) map.getOrDefault("out_app_time_str", "NA"));
	 * 
	 * dto.setAppDate(confirmAppDate); dto.setUnitName((String)
	 * map.getOrDefault("out_unit_name", "NA")); dto.setPatientName((String)
	 * map.getOrDefault("out_patient_name", "NA"));
	 * dto.setSexId(parseIntSafe(map.get("out_sex_id"))); dto.setP_dob((String)
	 * map.getOrDefault("out_p_dob", "NA"));
	 * 
	 * dto.setPatientCurrentAge((String) map.getOrDefault("out_patient_current_age",
	 * "NA")); dto.setP_address((String) map.getOrDefault("out_p_address", "NA"));
	 * dto.setScode((String) map.getOrDefault("out_scode", "NA"));
	 * dto.setpSubCatId(parseIntSafe(map.get("out_p_sub_cat_id")));
	 * dto.setRaceId(parseIntSafe(map.get("out_race_id")));
	 * dto.setEmail_addr((String) map.getOrDefault("out_email_addr", "NA"));
	 * dto.setP_mobile_no((String) map.getOrDefault("out_p_mobile_no", "NA"));
	 * dto.setFathersName((String) map.getOrDefault("out_fathers_name", "NA"));
	 * dto.setMothersName((String) map.getOrDefault("out_mothers_name", "NA"));
	 * dto.setGuardianRel((String) map.getOrDefault("out_guardian_rel", "NA"));
	 * 
	 * return dto; }
	 * 
	 * private Integer parseIntSafe(Object v) { try { return v == null ? null :
	 * Integer.parseInt(v.toString()); } catch (Exception ex) { return null; } }
	 */
	
	
	public FixAppointmentFollowUpResponseFinalDTO save_fix_appointmnet_followup(
	        int hos_id,
	        int dept_id,
	        int unit_id,
	        int clinic_id,
	        int room_id,
	        int doc_id,
	        String app_date,   
	        int app_type,
	        String regno,
	        int uid,
	        String ent_system) {

	    // same date format helpers you used earlier
	    final SimpleDateFormat INPUT_DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");
	    final SimpleDateFormat OUTPUT_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

	    try {
	        // decode if present (legacy did this)
	        if (regno != null) {
	            try {
	                regno = URLDecoder.decode(regno, "UTF-8");
	                app_date = URLDecoder.decode(app_date, "UTF-8");
	            } catch (Exception e) {
	                // ignore decode failure, continue with values
	            }
	        }

	        // legacy reorders date if it came hyphen-separated dd-MM-yyyy -> convert to dd/MM/yyyy
	        if (app_date != null && app_date.split("-").length > 2) {
	            app_date = app_date.split("-")[2] + "/" + app_date.split("-")[1] + "/" + app_date.split("-")[0];
	        }

	        String confirmAppDate = app_date;

	        // normalize to yyyy-MM-dd for DB
	        String formattedAppDate;
	        try {
	            java.util.Date parsed = INPUT_DATE_FORMAT.parse(app_date);
	            formattedAppDate = OUTPUT_DATE_FORMAT.format(parsed);
	        } catch (Exception e) {
	            // fallback keep original
	            formattedAppDate = app_date;
	        }

	        // prepare legacy defaults
	        String tmp_app_id = "0";
	        String app_time_str = "8 AM";
	        String is_auto_doc = app_type == 1 ? "N" : "Y";
	        String is_with_uhid = "Y";
	        int app_cat = 0;
	        int entry_source = 7;

	        // sql - use same function signature as legacy: returns a result row with many columns
	        String sql = "select * from appointment.app_save_appointment_ors_followup(?,?,?,?,?,?,?::date,?,?,?,?,?,?,?,?,?,?)";

	        // Use JdbcTemplate.query with ResultSetExtractor to map result set exactly like legacy
	        Map<String, Object> out = jdbcTemplate.query(sql, new ResultSetExtractor<Map<String, Object>>() {
	            @Override
	            public Map<String, Object> extractData(ResultSet rs) throws SQLException {
	                Map<String, Object> map = new HashMap<>();
	                if (rs.next()) {
	                    int idx = 1;
	                    map.put("out_error_int", rs.getInt(idx++));                    // 1
	                    map.put("out_appointment_id", rs.getBigDecimal(idx++));        // 2
	                    map.put("out_queue_no", rs.getInt(idx++));                    // 3
	                    map.put("out_dept_name", rs.getString(idx++));                // 4
	                    map.put("out_clinic_name", rs.getString(idx++));              // 5
	                    map.put("out_doctor_name", rs.getString(idx++));              // 6
	                    map.put("out_error_str", rs.getString(idx++));                // 7 (error string)
	                    map.put("out_room_name", rs.getString(idx++));                // 8
	                    map.put("out_hid", rs.getString(idx++));                      // 9
	                    map.put("out_app_time_str", rs.getString(idx++));             // 10
	                    map.put("out_unit_name", rs.getString(idx++));                // 11
	                    map.put("out_patient_name", rs.getString(idx++));             // 12
	                    map.put("out_sex_id", rs.getString(idx++));                   // 13
	                    map.put("out_p_dob", rs.getString(idx++));                    // 14
	                    map.put("out_patient_current_age", rs.getString(idx++));      // 15
	                    map.put("out_p_address", rs.getString(idx++));                // 16
	                    map.put("out_scode", rs.getString(idx++));                    // 17
	                    map.put("out_p_sub_cat_id", rs.getString(idx++));             // 18
	                    map.put("out_race_id", rs.getString(idx++));                  // 19
	                    map.put("out_email_addr", rs.getString(idx++));               // 20
	                    map.put("out_p_mobile_no", rs.getString(idx++));              // 21
	                    map.put("out_fathers_name", rs.getString(idx++));             // 22
	                    map.put("out_mothers_name", rs.getString(idx++));             // 23
	                    map.put("out_guardian_rel", rs.getString(idx++));             // 24
	                    // If your function returns more fields after these, extract them similarly
	                } else {
	                    // no row returned — indicate error
	                    map.put("out_error_int", 1);
	                    map.put("out_error_str", "No result returned from stored function");
	                }
	                return map;
	            }
	        },
	        // positional params (must match function parameter order)
	        hos_id, dept_id, unit_id, clinic_id, room_id, doc_id,
	        formattedAppDate,       // -> ?::date
	        regno, tmp_app_id, uid, ent_system, app_type, app_cat, app_time_str, is_auto_doc, is_with_uhid, entry_source);

	        // Build DTO from map
	        int out_error_int = out.get("out_error_int") == null ? 1 : (Integer) out.get("out_error_int");
	        BigDecimal out_appointment_id = out.get("out_appointment_id") == null ? BigDecimal.ZERO : (BigDecimal) out.get("out_appointment_id");
	        int out_queue_no = out.get("out_queue_no") == null ? 0 : (Integer) out.get("out_queue_no");
	        String out_dept_name = (String) out.getOrDefault("out_dept_name", "NA");
	        String out_clinic_name = (String) out.getOrDefault("out_clinic_name", "NA");
	        String out_doctor_name = (String) out.getOrDefault("out_doctor_name", "NA");
	        String out_error_str = (String) out.getOrDefault("out_error_str", "NA");
	        String out_room_name = (String) out.getOrDefault("out_room_name", "NA");
	        String out_hid = (String) out.getOrDefault("out_hid", "NA");
	        String out_app_time_str = (String) out.getOrDefault("out_app_time_str", "NA");
	        String out_unit_name = (String) out.getOrDefault("out_unit_name", "NA");
	        String out_patient_name = (String) out.getOrDefault("out_patient_name", "NA");
	        String out_sex_id = (String) out.getOrDefault("out_sex_id", "NA");
	        String out_p_dob = (String) out.getOrDefault("out_p_dob", "NA");
	        String out_patient_current_age = (String) out.getOrDefault("out_patient_current_age", "NA");
	        String out_p_address = (String) out.getOrDefault("out_p_address", "NA");
	        String out_scode = (String) out.getOrDefault("out_scode", "NA");
	        String out_p_sub_cat_id = (String) out.getOrDefault("out_p_sub_cat_id", "NA");
	        String out_race_id = (String) out.getOrDefault("out_race_id", "NA");
	        String out_email_addr = (String) out.getOrDefault("out_email_addr", "NA");
	        String out_p_mobile_no = (String) out.getOrDefault("out_p_mobile_no", "NA");
	        String out_fathers_name = (String) out.getOrDefault("out_fathers_name", "NA");
	        String out_mothers_name = (String) out.getOrDefault("out_mothers_name", "NA");
	        String out_guardian_rel = (String) out.getOrDefault("out_guardian_rel", "NA");

	        // create response DTO (reuse FixAppointmentResponseFinalDTO structure)
	        if (out_error_int == 0) {
	            // success
	        	return new FixAppointmentFollowUpResponseFinalDTO(
	        	        out_error_int,
	        	        out_appointment_id,
	        	        out_queue_no,
	        	        out_dept_name,
	        	        out_clinic_name,
	        	        out_doctor_name,
	        	        out_error_str,
	        	        out_room_name,
	        	        confirmAppDate,
	        	        out_app_time_str,
	        	        out_hid,
	        	        out_unit_name,
	        	        out_patient_name,
	        	        out_sex_id,
	        	        out_p_dob,
	        	        out_patient_current_age,
	        	        out_p_address,
	        	        out_scode,
	        	        out_p_sub_cat_id,
	        	        out_race_id,
	        	        out_email_addr,
	        	        out_p_mobile_no,
	        	        out_fathers_name,
	        	        out_mothers_name,
	        	        out_guardian_rel
	        	);

	        } else {
	            // error case - return error DTO like in your other method
	            return createErrorResponse(out_error_int, out_error_str);
	        }

	    } catch (Exception ex) {
	        ex.printStackTrace();
	        return createErrorResponse(5, "Please try again - " + ex.getMessage());
	    }
	}


	private FixAppointmentFollowUpResponseFinalDTO createErrorResponse(int errorCode, String errorString) {
	    return new FixAppointmentFollowUpResponseFinalDTO(
	            errorCode,                 // errorCode
	            BigDecimal.ZERO,           // appointmentId
	            0,                         // queueNo
	            "NA",                      // deptName
	            "NA",                      // clinicName
	            "NA",                      // doctorName
	            errorString,               // errorString
	            "NA",                      // roomName
	            "NA",                      // appDate
	            "NA",                      // appTime
	            "NA",                      // hid
	            "NA",                      // unitName
	            "NA",                      // patientName
	            "NA",                      // sexId
	            "NA",                      // pDob
	            "NA",                      // patientCurrentAge
	            "NA",                      // pAddress
	            "NA",                      // scode
	            "NA",                      // pSubCatId
	            "NA",                      // raceId
	            "NA",                      // emailAddr
	            "NA",                      // pMobileNo
	            "NA",                      // fathersName
	            "NA",                      // mothersName
	            "NA"                       // guardianRel
	    );
	}


	
	

}
