package com.EhospitalApp.models;

import java.math.BigDecimal;

import com.EhospitalApp.dto.FixAppointmentResult;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;

@Entity
@NamedStoredProcedureQuery(name = "save_fix_appointment", procedureName = "appointment.app_save_appointmentorf", resultClasses = {
		FixAppointmentResult.class }, parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "hosId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "deptId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "unitId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "clinicId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "roomId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appDate", type = java.sql.Date.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "tmpAppId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uid", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "entSystem", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appType", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appCat", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appTimeStr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "isAutoDoc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "isWithUhid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "entrySource", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaarId", type = BigDecimal.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "blankText", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "hid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "webEntSource", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "preRegNo", type = String.class),
                @StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaarImg", type = String.class )   })
public class AppointmentEntity {
	
	@Id
    private Long id;

}
