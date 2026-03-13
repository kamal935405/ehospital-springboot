package com.EhospitalApp.dto;

import java.math.BigDecimal;

public interface FixAppointmentResult {

	Integer getErrorCode();

	BigDecimal getAppointmentId();

	Integer getQueueNo();

	String getDeptName();

	String getClinicName();

	String getDoctorName();

	String getErrorString();

	String getRoomName();

	String getHid();

	String getAppTimeStr();

}
