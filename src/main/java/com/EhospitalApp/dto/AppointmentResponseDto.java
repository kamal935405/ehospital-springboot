package com.EhospitalApp.dto;

import java.math.BigDecimal;

public class AppointmentResponseDto {
	
	private BigDecimal appointmentId;
    private String message;

    public AppointmentResponseDto(BigDecimal appointmentId, String message) {
        this.appointmentId = appointmentId;
        this.message = message;
    }

	public BigDecimal getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(BigDecimal appointmentId) {
		this.appointmentId = appointmentId;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public AppointmentResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	


}
