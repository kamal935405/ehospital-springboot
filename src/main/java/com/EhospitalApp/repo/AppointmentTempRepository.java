package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.EhospitalApp.dto.AppointmentResponseDto;
import com.EhospitalApp.dto.FixAppointmentRequestDTO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.transaction.Transactional;

@Repository
public class AppointmentTempRepository {

	@PersistenceContext
	private EntityManager em;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Transactional
	public AppointmentResponseDto saveTempAppointment(FixAppointmentRequestDTO req) {

		String sql = "SELECT * FROM appointment.app_save_without_uhid_demographic_det_(" + "?,?,?,?,?,?," + // 1-6
				"?,?,?,?," + // 7-11
				"?,?,?,?,?," + // 12-16
				"?,?,?,?,?," + // 17-21
				"?,?,?,?,?," + // 22-26
				"?,?,?,?,?," + // 27-31
				"?,?," + // 32-33
				"?" + // 34-35 (OUT params placeholder)
				")";

		Query query = em.createNativeQuery(sql);

		int i = 1;

		query.setParameter(i++, req.getIn_patient_name());
		query.setParameter(i++, req.getIn_gender());
		query.setParameter(i++, req.getIn_p_address());
		query.setParameter(i++, req.getIn_dob());

		query.setParameter(i++, req.getIn_state_code());
		query.setParameter(i++, req.getIn_country_code());

		query.setParameter(i++, req.getIn_mobile_no());
		query.setParameter(i++, req.getIn_email());
		query.setParameter(i++, req.getIn_billing_type());
		query.setParameter(i++, req.getIn_religion());
		query.setParameter(i++, req.getIn_hospital_id());

		query.setParameter(i++, req.getIn_ent_from());
		query.setParameter(i++, req.getIn_fathername());
		query.setParameter(i++, req.getIn_mothername());
		query.setParameter(i++, req.getIn_pat_rel_str());
		query.setParameter(i++, req.getIn_bpl_verified_by());

		query.setParameter(i++, req.getIn_others_details());
		query.setParameter(i++, req.getIn_jail_details());
		query.setParameter(i++, req.getIn_cghscardno());
		query.setParameter(i++, req.getIn_age());
		query.setParameter(i++, req.getNew_followup());

		query.setParameter(i++, req.getBirth_order());
		query.setParameter(i++, req.getParity());
		query.setParameter(i++, req.getGravida());
		query.setParameter(i++, req.getPragnancy_indicator());
		query.setParameter(i++, req.getDuration_of_pragnancy());

		query.setParameter(i++, req.getPrv_reg_no());
		query.setParameter(i++, req.getIrch_no());
		query.setParameter(i++, req.getIrch_clinic_no());
		query.setParameter(i++, req.getClinic_reg_no());
		query.setParameter(i++, req.getHealth_id());

		query.setParameter(i++, req.getHealth_no());

		// OUT parameters placeholders
		query.setParameter(i++, null); // out_appointment_id
		query.setParameter(i++, null); // out_txt
		query.setParameter(i++, null); // dummy for returning record

		Object[] result = (Object[]) query.getSingleResult();

		AppointmentResponseDto resp = new AppointmentResponseDto();
		resp.setAppointmentId((BigDecimal) result[0]);
		resp.setMessage(result[1].toString());
		return resp;
	}

	public AppointmentResponseDto callProcedure(FixAppointmentRequestDTO req) {

		String sql = "SELECT * FROM appointment.app_save_without_uhid_demographic_det_("
				+ "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " + "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " + "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, "
				+ "?, ?" + ")";

		int newFollowup = (!req.getNew_followup().equalsIgnoreCase("New")
				&& !req.getNew_followup().equalsIgnoreCase("0")) ? 1 : 0;

		return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
			AppointmentResponseDto dto = new AppointmentResponseDto();
			dto.setAppointmentId(rs.getBigDecimal(1));
			dto.setMessage(rs.getString(2));
			return dto;
		}, req.getIn_patient_name(), // 1
				req.getIn_gender(), // 2
				req.getIn_p_address(), // 3
				req.getIn_dob(), // 4
				req.getIn_state_code(), // 5
				req.getIn_country_code(), // 6
				req.getIn_mobile_no(), // 7
				req.getIn_email(), // 8
				req.getIn_billing_type(), // 9
				req.getIn_religion(), // 10

				req.getIn_hospital_id(), // 11
				req.getIn_ent_from(), // 12
				req.getIn_fathername(), // 13
				req.getIn_mothername(), // 14
				req.getIn_pat_rel_str(), // 15
				req.getIn_bpl_verified_by(), // 16
				req.getIn_others_details(), // 17
				req.getIn_jail_details(), // 18
				req.getIn_cghscardno(), // 19
				req.getIn_age(), // 20

				newFollowup, // 21
				req.getBirth_order(), // 22
				req.getParity(), // 23
				req.getGravida(), // 24
				req.getPragnancy_indicator(), // 25
				req.getDuration_of_pragnancy(), // 26
				req.getPrv_reg_no(), // 27
				"", // 28
				"", // 29
				"", // 30

				req.getHealth_id(), // 31
				req.getHealth_no() // 32
		);
	}

	public Map<String, Object> saveTempData(String inPatientName, Integer inGender, String inPAddress, String inDob,
	        Integer inStateCode, Integer inCountryCode, String inMobileNo, String inEmail, Integer inBillingType,
	        Integer inReligion, Integer inHospitalId, String inEntFrom, String inFathername, String inMothername,
	        String inPatRelStr, String inBplVerifiedBy, String inOthersDetails, String inJailDetails,
	        String inCghscardno, String inAge, Integer intNewFollowup, Integer birthOrder, Integer parity,
	        Integer gravida, Integer pragnancyIndicator, Integer durationOfPragnancy, String prvRegNo, String healthId,
	        String healthNo) {

	    Map<String, Object> result = new HashMap<>();

	    try {
	        // 1. Get Appointment ID using native query
	        String getAppointmentIdSql = "SELECT config.get_appointment_daily_appointment_id_tmp(?)";
	        BigDecimal tmpAppointmentId = jdbcTemplate.queryForObject(getAppointmentIdSql, BigDecimal.class,
	                inHospitalId);

	        // Handle null appointment ID
	        if (tmpAppointmentId == null || tmpAppointmentId.compareTo(BigDecimal.ZERO) <= 0) {
	            result.put("out_appointment_id", BigDecimal.ZERO);
	            result.put("out_txt", "Failed to generate appointment ID");
	            return result;
	        }

	        // 2. Process DOB and calculate age if provided
	        Date tmpDob = null;
	        String calculatedAge = inAge;

	        if (inDob != null && !inDob.trim().isEmpty()) {
	            try {
	                // Parse date string to Date object
	                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	                java.util.Date utilDate = sdf.parse(inDob);
	                tmpDob = new Date(utilDate.getTime());

	                // Calculate age using native query
	                String ageSql = "SELECT age(current_date, ?::date)::text";
	                calculatedAge = jdbcTemplate.queryForObject(ageSql, String.class, inDob);
	            } catch (Exception e) {
	                // If date parsing fails, keep original age
	                tmpDob = null;
	            }
	        }

	        // 3. CORRECTED INSERT STATEMENT - Fixed parameter count
	        String insertSql = "INSERT INTO appointment.appointment_request_tmp("
	                + "appointment_id, patient_name, gender, p_address, dob, p_age, state_code, "
	                + "country_code, mobile_no, email, billing_type, religion, hospital_id, req_date, "
	                + "ent_from, fathers_name, mothers_name, guardian_rel, cghscardno, bpl_verified_by, "
	                + "jail_details, others_details, is_new_patient, birth_order, parity, gravida, "
	                + "pregnancy_indicator, duration_of_pregnancy, prv_reg_no, irch_no, irch_clinic_no, "
	                + "clinic_reg_no, national_health_id, national_health_id_no) "
	                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CURRENT_DATE, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)"; // 34 placeholders

	        // CORRECTED - Now passing 34 parameters
	        int rowsAffected = jdbcTemplate.update(insertSql, 
	            tmpAppointmentId,                    // 1. appointment_id
	            inPatientName,                       // 2. patient_name
	            inGender,                            // 3. gender
	            inPAddress,                          // 4. p_address
	            tmpDob,                              // 5. dob
	            calculatedAge,                       // 6. p_age
	            inStateCode,                         // 7. state_code
	            inCountryCode,                       // 8. country_code
	            inMobileNo,                          // 9. mobile_no
	            inEmail,                             // 10. email
	            inBillingType,                       // 11. billing_type
	            inReligion,                          // 12. religion
	            inHospitalId,                        // 13. hospital_id
	            // 14. req_date (CURRENT_DATE) - no parameter needed
	            inEntFrom,                           // 15. ent_from
	            inFathername,                        // 16. fathers_name
	            inMothername,                        // 17. mothers_name
	            inPatRelStr,                         // 18. guardian_rel
	            inCghscardno,                        // 19. cghscardno
	            inBplVerifiedBy,                     // 20. bpl_verified_by
	            inJailDetails,                       // 21. jail_details
	            inOthersDetails,                     // 22. others_details
	            intNewFollowup,                      // 23. is_new_patient
	            birthOrder,                          // 24. birth_order
	            parity,                              // 25. parity
	            gravida,                             // 26. gravida
	            pragnancyIndicator,                  // 27. pregnancy_indicator
	            durationOfPragnancy,                 // 28. duration_of_pregnancy
	            prvRegNo,                            // 29. prv_reg_no
	            "",                                  // 30. irch_no
	            "",                                  // 31. irch_clinic_no
	            "",                                  // 32. clinic_reg_no
	            healthId,                            // 33. national_health_id
	            healthNo                             // 34. national_health_id_no
	        );

	        if (rowsAffected > 0) {
	            result.put("out_appointment_id", tmpAppointmentId);
	            result.put("out_txt", "Success");
	        } else {
	            result.put("out_appointment_id", BigDecimal.ZERO);
	            result.put("out_txt", "Insert failed");
	        }

	    } catch (Exception e) {
	        result.put("out_appointment_id", BigDecimal.ZERO);
	        result.put("out_txt", "Error: " + e.getMessage());
	        e.printStackTrace(); // Add this for debugging
	    }

	    return result;
	}

}
