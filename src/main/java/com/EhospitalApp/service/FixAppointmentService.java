package com.EhospitalApp.service;

import java.math.BigDecimal;
import java.net.URLDecoder;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.FixAppointmentResponseFinalDTO;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class FixAppointmentService {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;
    
    private static final SimpleDateFormat INPUT_DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");
    private static final SimpleDateFormat OUTPUT_DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    
    public FixAppointmentResponseFinalDTO save_fix_appointmnet_with_aadhar(int flag_tp, String hid, String hid_available, 
            String in_aadhaarId, String in_aadhaarImg, String in_token, int hos_id, int dept_id, 
            int unit_id, int clinic_id, int room_id, int doc_id, String app_date, String regno, 
            String tmp_app_id, int uid, String ent_system, int app_type, int app_cat, 
            String app_time_str, String is_auto_doc, String is_with_uhid, String contextPath, 
            String mblno, String email, boolean is_payonline, int entry_source, String pre_reg_no) {
        
        try {
            // Decode URL parameters
            if (regno != null) {
                try {
                    regno = URLDecoder.decode(regno, "UTF-8");
                    app_date = URLDecoder.decode(app_date, "UTF-8");
                } catch (Exception e) {
                    System.err.println("Error decoding URL parameters: " + e.getMessage());
                }
            }
            
            String confirmAppDate = app_date;
            
            // Convert date format from dd/MM/yyyy to yyyy-MM-dd
            String formattedAppDate;
            try {
                java.util.Date parsedDate = INPUT_DATE_FORMAT.parse(app_date);
                formattedAppDate = OUTPUT_DATE_FORMAT.format(parsedDate);
            } catch (Exception e) {
                formattedAppDate = app_date; // fallback to original
            }
            
            // Determine web_ent_source
            int web_ent_source = calculateWebEntSource(flag_tp, in_aadhaarImg, in_aadhaarId);
            
            // Call the stored procedure
            Map<String, Object> result = callStoredProcedure(
                hos_id, dept_id, unit_id, clinic_id, room_id, doc_id, formattedAppDate,
                regno, tmp_app_id, uid, ent_system, app_type, app_cat, app_time_str,
                is_auto_doc, is_with_uhid, entry_source, in_aadhaarId, hid, web_ent_source, pre_reg_no
            );
            
            // Build and return response DTO
            return buildResponseDTO(result, confirmAppDate, in_aadhaarId);
            
        } catch (Exception e) {
            e.printStackTrace();
            return createErrorResponse(5, "Please try again-");
        }
    }
    
    private int calculateWebEntSource(int flag_tp, String in_aadhaarImg, String in_aadhaarId) {
        int web_ent_source;
        if (flag_tp == 0) {
            web_ent_source = 0;
            if (in_aadhaarImg == null || in_aadhaarImg.trim().equalsIgnoreCase("")) {
                web_ent_source = 1;
            }
        } else if (flag_tp == 1) {
            web_ent_source = 2;
        } else {
            web_ent_source = 2; // default
        }
        return web_ent_source;
    }
    
    private Map<String, Object> callStoredProcedure(int hos_id, int dept_id, int unit_id, int clinic_id,
            int room_id, int doc_id, String formattedAppDate, String regno, String tmp_app_id, int uid,
            String ent_system, int app_type, int app_cat, String app_time_str, String is_auto_doc,
            String is_with_uhid, int entry_source, String in_aadhaarId, String hid, int web_ent_source,
            String pre_reg_no) {
        
        String sql = "SELECT * FROM appointment.app_save_appointmentorf(?, ?, ?, ?, ?, ?, ?::date, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        // Use query() method instead of queryForObject()
        return jdbcTemplate.query(sql, new ResultSetExtractor<Map<String, Object>>() {
            @Override
            public Map<String, Object> extractData(ResultSet rs) throws SQLException {
                Map<String, Object> resultMap = new HashMap<>();
                if (rs.next()) {
                    resultMap.put("out_error_int", rs.getInt(1));
                    resultMap.put("out_appointment_id", rs.getBigDecimal(2));
                    resultMap.put("out_queue_no", rs.getInt(3));
                    resultMap.put("out_dept_name", rs.getString(4));
                    resultMap.put("out_clinic_name", rs.getString(5));
                    resultMap.put("out_doctor_name", rs.getString(6));
                    resultMap.put("out_error_remarks", rs.getString(7));
                    resultMap.put("out_room_no", rs.getString(8));
                    resultMap.put("out_uhid", rs.getString(9));
                    resultMap.put("out_app_time_str", rs.getString(10));
                } else {
                    // Handle case when no results returned
                    resultMap.put("out_error_int", 1);
                    resultMap.put("out_error_remarks", "No data returned from procedure");
                }
                return resultMap;
            }
        }, 
        hos_id, dept_id, unit_id, clinic_id, room_id, doc_id, formattedAppDate,
        regno, tmp_app_id, uid, ent_system, app_type, app_cat, app_time_str,
        is_auto_doc, is_with_uhid, entry_source, 
        new BigDecimal(in_aadhaarId == null ? "0" : in_aadhaarId),
        "", // blankText
        hid, web_ent_source, pre_reg_no);
    }
    
    private FixAppointmentResponseFinalDTO buildResponseDTO(Map<String, Object> result, String confirmAppDate, String in_aadhaarId) {
        int out_error_int = (Integer) result.get("out_error_int");
        BigDecimal out_appointment_id = (BigDecimal) result.get("out_appointment_id");
        int out_queue_no = (Integer) result.get("out_queue_no");
        String out_dept_name = (String) result.get("out_dept_name");
        String out_clinic_name = (String) result.get("out_clinic_name");
        String out_doctor_name = (String) result.get("out_doctor_name");
        String out_error_str = (String) result.get("out_error_remarks");
        String out_room_name = (String) result.get("out_room_no");
        String out_hid = (String) result.get("out_uhid");
        String out_app_time_str = (String) result.get("out_app_time_str");
        
        if (out_error_int == 0) {
            // Success case
            if (out_hid == null || out_hid.trim().isEmpty()) {
                out_hid = "NA";
            }
            
            return new FixAppointmentResponseFinalDTO(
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
                in_aadhaarId,
                out_error_str
            );
        } else {
            // Error case from stored procedure
            return createErrorResponse(out_error_int, out_error_str);
        }
    }
    
    private FixAppointmentResponseFinalDTO createErrorResponse(int errorCode, String errorMessage) {
        return new FixAppointmentResponseFinalDTO(
            errorCode,
            BigDecimal.ZERO,
            0,
            "NA",
            "NA",
            "NA",
            errorMessage,
            "NA",
            "NA",
            "NA",
            "NA",
            "NA",
            errorMessage
        );
    }
}

