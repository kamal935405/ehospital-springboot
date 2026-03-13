package com.EhospitalApp.models;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;

@Entity
@NamedStoredProcedureQuery(
        name = "FollowUpAppointment.saveAppointment",
        procedureName = "appointment.app_save_appointment_ors_followup",
        parameters = {
                // INPUT parameters
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_hospital_id", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_dept_id", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_unit_id", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_clinic_id", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_room_id", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_doc_id", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_app_date", type = Date.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_reg_no", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_tmp_appid", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_uid", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_ent_system", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_app_type", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_app_cat", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_app_time_str", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_is_auto_doc", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_is_with_uhid", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "in_entry_source", type = Integer.class),

                // OUTPUT parameters (VERY IMPORTANT)
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_error_int", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_appointment_id", type = Long.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_queue_no", type = Integer.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_dept_name", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_clinic_name", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_doctor_name", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_error_remarks", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_room_no", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_uhid", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_app_time_str", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_unit_name", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_patient_name", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_sex_id", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_p_dob", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_patient_current_age", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_p_address", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_scode", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_p_sub_cat_id", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_race_id", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_email_addr", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_p_mobile_no", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_fathers_name", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_mothers_name", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.OUT, name = "out_guardian_rel", type = String.class)
        }
)
public class FollowUpAppointmentSP {

    @Id
    private Long id;
}

