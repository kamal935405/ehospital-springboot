package com.EhospitalApp.repo.impl;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.Period;

import javax.sql.DataSource;

import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.AppointmentRequestDTO;
import com.EhospitalApp.repo.AppointmentFunctionRepository;

@Repository
public class AppointmentFunctionRepositoryImpl implements AppointmentFunctionRepository {

	   private final DataSource dataSource;

	    public AppointmentFunctionRepositoryImpl(DataSource dataSource) {
	        this.dataSource = dataSource;
	    }
	    
	    @Override
		public BigDecimal saveAppointment(AppointmentRequestDTO requestDTO) throws SQLException{
	    	  BigDecimal tmpAppointmentId = BigDecimal.ZERO;

	    	    String getAppointmentIdQuery = "SELECT config.get_appointment_daily_appointment_id_tmp(?)";
	    	    String insertAppointmentQuery = "INSERT INTO appointment.appointment_request_tmp (" +
	    	            "appointment_id, patient_name, gender, p_address, dob, p_age, state_code, country_code, mobile_no, email, " +
	    	            "billing_type, religion, hospital_id, req_date, ent_from, fathers_name, mothers_name, guardian_rel, " +
	    	            "cghscardno, bpl_verified_by, jail_details, others_details, is_new_patient, birth_order, parity, gravida, " +
	    	            "pregnancy_indicator, duration_of_pregnancy, prv_reg_no, irch_no, irch_clinic_no, clinic_reg_no) " +
	    	            "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

	    	    try (Connection conn = dataSource.getConnection()) {

	    	        // Step 1: Get tmp_appointment_id
	    	        try (PreparedStatement ps = conn.prepareStatement(getAppointmentIdQuery)) {
	    	            ps.setShort(1, requestDTO.getHospitalId());
	    	            try (ResultSet rs = ps.executeQuery()) {
	    	                if (rs.next()) {
	    	                    tmpAppointmentId = rs.getBigDecimal(1);
	    	                }
	    	            }
	    	        }

	    	        // Step 2: Proceed if tmp_appointment_id is valid
	    	        if (tmpAppointmentId != null && tmpAppointmentId.compareTo(BigDecimal.ZERO) > 0) {
	    	            String dob = requestDTO.getDob();
	    	            java.sql.Date sqlDob = dob != null ? java.sql.Date.valueOf(dob) : null; // Convert to java.sql.Date

	    	            String age = null;
	    	            if (dob != null && !dob.trim().isEmpty()) {
	    	                age = calculateAge(dob); // Implement a helper method to calculate age
	    	            }

	    	            // Step 3: Insert record into appointment_request_tmp table
	    	            try (PreparedStatement ps = conn.prepareStatement(insertAppointmentQuery)) {
	    	                int i = 1;
	    	                ps.setBigDecimal(i++, tmpAppointmentId);
	    	                ps.setString(i++, requestDTO.getPatientName());
	    	                ps.setObject(i++, requestDTO.getGender(), java.sql.Types.SMALLINT);
	    	                ps.setString(i++, requestDTO.getpAddress());
	    	                ps.setDate(i++, sqlDob); // Pass dob as java.sql.Date
	    	                ps.setString(i++, age);
	    	                ps.setObject(i++, requestDTO.getStateCode(), java.sql.Types.SMALLINT);
	    	                ps.setObject(i++, requestDTO.getCountryCode(), java.sql.Types.SMALLINT);
	    	                ps.setString(i++, requestDTO.getMobileNo());
	    	                ps.setString(i++, requestDTO.getEmail());
	    	                ps.setObject(i++, requestDTO.getBillingType(), java.sql.Types.SMALLINT);
	    	                ps.setObject(i++, requestDTO.getReligion(), java.sql.Types.SMALLINT);
	    	                ps.setObject(i++, requestDTO.getHospitalId(), java.sql.Types.SMALLINT);
	    	                ps.setDate(i++, new java.sql.Date(System.currentTimeMillis()));
	    	                ps.setString(i++, requestDTO.getEntFrom());
	    	                ps.setString(i++, requestDTO.getFathersName());
	    	                ps.setString(i++, requestDTO.getMothersName());
	    	                ps.setString(i++, requestDTO.getGuardianRel());
	    	                ps.setString(i++, requestDTO.getCghscardno());
	    	                ps.setString(i++, requestDTO.getBplVerifiedBy());
	    	                ps.setString(i++, requestDTO.getJailDetails());
	    	                ps.setString(i++, requestDTO.getOthersDetails());
	    	                ps.setObject(i++, requestDTO.getIsNewFollowup(), java.sql.Types.INTEGER);
	    	                ps.setObject(i++, requestDTO.getBirthOrder(), java.sql.Types.INTEGER);
	    	                ps.setObject(i++, requestDTO.getParity(), java.sql.Types.INTEGER);
	    	                ps.setObject(i++, requestDTO.getGravida(), java.sql.Types.INTEGER);
	    	                ps.setObject(i++, requestDTO.getPregnancyIndicator(), java.sql.Types.INTEGER);
	    	                ps.setObject(i++, requestDTO.getDurationOfPregnancy(), java.sql.Types.INTEGER);
	    	                ps.setString(i++, requestDTO.getPrvRegNo());
	    	                ps.setString(i++, requestDTO.getIrchNo());
	    	                ps.setString(i++, requestDTO.getIrchClinicNo());
	    	                ps.setString(i++, requestDTO.getClinicRegNo());

	    	                ps.executeUpdate();
	    	            }
	    	        }
	    	    }

	    	    return tmpAppointmentId != null ? tmpAppointmentId : BigDecimal.ZERO;
		}


		private String calculateAge(String dob) {

			LocalDate birthDate = LocalDate.parse(dob);

			LocalDate currentDate = LocalDate.now();

			Period age = Period.between(birthDate, currentDate);

			return age.getYears() + " years, " + age.getMonths() + " months, " + age.getDays() + " days";
		}
	


}
