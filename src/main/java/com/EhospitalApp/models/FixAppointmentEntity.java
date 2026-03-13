package com.EhospitalApp.models;

import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "dummy_fix_appointment")
@NamedStoredProcedureQueries({
    @NamedStoredProcedureQuery(
        name = "FixAppointment.saveTempData",
        procedureName = "appointment.app_save_without_uhid_demographic_det",
        parameters = {
           
            @StoredProcedureParameter(name = "in_patient_name", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_gender", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "in_p_address", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_dob", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_state_code", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "in_country_code", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "in_mobile_no", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_email", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_billing_type", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "in_religion", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "in_hospital_id", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "in_ent_from", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_fathername", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_mothername", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_pat_rel_str", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_bpl_verified_by", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_others_details", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_jail_details", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_cghscardno", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_age", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "int_new_followup", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "birth_order", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "parity", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "gravida", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "pragnancy_indicator", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "duration_of_pragnancy", mode = ParameterMode.IN, type = Integer.class),
            @StoredProcedureParameter(name = "prv_reg_no", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_irch_no", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_irch_clinic_no", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "in_clinic_reg_no", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "health_id", mode = ParameterMode.IN, type = String.class),
            @StoredProcedureParameter(name = "health_no", mode = ParameterMode.IN, type = String.class),

            // OUT Parameters (2 total)
            @StoredProcedureParameter(name = "out_appointment_id", mode = ParameterMode.OUT, type = BigDecimal.class),
            @StoredProcedureParameter(name = "out_txt", mode = ParameterMode.OUT, type = String.class)
        }
    )
})
public class FixAppointmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}

