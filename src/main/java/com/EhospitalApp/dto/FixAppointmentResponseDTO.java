package com.EhospitalApp.dto;

public class FixAppointmentResponseDTO {

	private int error_code;
	private String error_string;
	private String appointment_id;
	private String output_text;
	
	

	public int getError_code() {
		return error_code;
	}

	public void setError_code(int error_code) {
		this.error_code = error_code;
	}

	public String getError_string() {
		return error_string;
	}

	public void setError_string(String error_string) {
		this.error_string = error_string;
	}

	public String getAppointment_id() {
		return appointment_id;
	}

	public void setAppointment_id(String appointment_id) {
		this.appointment_id = appointment_id;
	}

	public String getOutput_text() {
		return output_text;
	}

	public void setOutput_text(String output_text) {
		this.output_text = output_text;
	}

	public FixAppointmentResponseDTO() {
	}

	public FixAppointmentResponseDTO(int error_code, String error_string) {
		this.error_code = error_code;
		this.error_string = error_string;
	}

}
