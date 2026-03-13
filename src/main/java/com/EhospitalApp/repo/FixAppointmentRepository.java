package com.EhospitalApp.repo;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import com.EhospitalApp.models.FixAppointmentEntity;


@Repository
public interface FixAppointmentRepository extends JpaRepository<FixAppointmentEntity, Long> {
	

	@Procedure(name = "FixAppointment.saveTempData")
    BigDecimal saveTempData(
        @Param("in_patient_name") String patientName,
        @Param("in_gender") Integer gender,
        @Param("in_p_address") String address,
        @Param("in_dob") String dob,
        @Param("in_state_code") Integer stateCode,
        @Param("in_country_code") Integer countryCode,
        @Param("in_mobile_no") String mobileNo,
        @Param("in_email") String email,
        @Param("in_billing_type") Integer billingType,
        @Param("in_religion") Integer religion,
        @Param("in_hospital_id") Integer hospitalId,
        @Param("in_ent_from") String entFrom,
        @Param("in_fathername") String fatherName,
        @Param("in_mothername") String motherName,
        @Param("in_pat_rel_str") String patientRelation,
        @Param("in_bpl_verified_by") String bplVerifiedBy,
        @Param("in_others_details") String othersDetails,
        @Param("in_jail_details") String jailDetails,
        @Param("in_cghscardno") String cghsCardNo,
        @Param("in_age") String age,
        @Param("int_new_followup") Integer newFollowup,
        @Param("birth_order") Integer birthOrder,
        @Param("parity") Integer parity,
        @Param("gravida") Integer gravida,
        @Param("pragnancy_indicator") Integer pregnancyIndicator,
        @Param("duration_of_pragnancy") Integer durationOfPregnancy,
        @Param("prv_reg_no") String previousRegNo,
        @Param("in_irch_no") String irchNo,
        @Param("in_irch_clinic_no") String irchClinicNo,
        @Param("in_clinic_reg_no") String clinicRegNo,
        @Param("health_id") String healthId,
        @Param("health_no") String healthNo
    );
}

	


