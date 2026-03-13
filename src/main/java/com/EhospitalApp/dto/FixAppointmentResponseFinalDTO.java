package com.EhospitalApp.dto;

import java.math.BigDecimal;

public class FixAppointmentResponseFinalDTO {
    private int error_code;
    private BigDecimal appointment_id;
    private int que_no;
    private String dept_name;
    private String clinic_name;
    private String doc_name;
    private String error_string;
    private String room_name;
    private String app_date;
    private String app_time;
    private String hid;
    private String aadhaarId;
    private String status;
    
    // Success constructor
    public static FixAppointmentResponseFinalDTO success(int error_code, BigDecimal appointment_id, int que_no,
                                                   String dept_name, String clinic_name, String doc_name,
                                                   String error_string, String room_name, String app_date,
                                                   String app_time, String hid, String aadhaarId, String status) {
        return new FixAppointmentResponseFinalDTO(error_code, appointment_id, que_no, dept_name, clinic_name, 
                                           doc_name, error_string, room_name, app_date, app_time, 
                                           hid, aadhaarId, status);
    }
    
    // Error constructor
    public static FixAppointmentResponseFinalDTO error(int error_code, String error_string) {
        return new FixAppointmentResponseFinalDTO(error_code, BigDecimal.ZERO, 0, "NA", "NA", "NA", 
                                           error_string, "NA", "NA", "NA", "NA", "NA", error_string);
    }

	public int getError_code() {
		return error_code;
	}

	public void setError_code(int error_code) {
		this.error_code = error_code;
	}

	public BigDecimal getAppointment_id() {
		return appointment_id;
	}

	public void setAppointment_id(BigDecimal appointment_id) {
		this.appointment_id = appointment_id;
	}

	public int getQue_no() {
		return que_no;
	}

	public void setQue_no(int que_no) {
		this.que_no = que_no;
	}

	public String getDept_name() {
		return dept_name;
	}

	public void setDept_name(String dept_name) {
		this.dept_name = dept_name;
	}

	public String getClinic_name() {
		return clinic_name;
	}

	public void setClinic_name(String clinic_name) {
		this.clinic_name = clinic_name;
	}

	public String getDoc_name() {
		return doc_name;
	}

	public void setDoc_name(String doc_name) {
		this.doc_name = doc_name;
	}

	public String getError_string() {
		return error_string;
	}

	public void setError_string(String error_string) {
		this.error_string = error_string;
	}

	public String getRoom_name() {
		return room_name;
	}

	public void setRoom_name(String room_name) {
		this.room_name = room_name;
	}

	public String getApp_date() {
		return app_date;
	}

	public void setApp_date(String app_date) {
		this.app_date = app_date;
	}

	public String getApp_time() {
		return app_time;
	}

	public void setApp_time(String app_time) {
		this.app_time = app_time;
	}

	public String getHid() {
		return hid;
	}

	public void setHid(String hid) {
		this.hid = hid;
	}

	public String getAadhaarId() {
		return aadhaarId;
	}

	public void setAadhaarId(String aadhaarId) {
		this.aadhaarId = aadhaarId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public FixAppointmentResponseFinalDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FixAppointmentResponseFinalDTO(int error_code, BigDecimal appointment_id, int que_no, String dept_name,
			String clinic_name, String doc_name, String error_string, String room_name, String app_date,
			String app_time, String hid, String aadhaarId, String status) {
		super();
		this.error_code = error_code;
		this.appointment_id = appointment_id;
		this.que_no = que_no;
		this.dept_name = dept_name;
		this.clinic_name = clinic_name;
		this.doc_name = doc_name;
		this.error_string = error_string;
		this.room_name = room_name;
		this.app_date = app_date;
		this.app_time = app_time;
		this.hid = hid;
		this.aadhaarId = aadhaarId;
		this.status = status;
	}

    
    
    
}
