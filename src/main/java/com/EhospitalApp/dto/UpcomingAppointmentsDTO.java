package com.EhospitalApp.dto;

public class UpcomingAppointmentsDTO {

	private Long appointmentId;
	private String regNo;
	private String patientName;
	private String mobileNo;
	private String departmentName;
	private String clinicName;
	private String doctorName;
	private String reqDate;
	private String reqTime;
	private String appDate;
	private int appStatus;

	public UpcomingAppointmentsDTO() {
	}

	

	

	
	


	public UpcomingAppointmentsDTO(Long appointmentId, String regNo, String patientName, String mobileNo,
			String departmentName, String clinicName, String doctorName, String reqDate, String reqTime, String appDate,
			int appStatus) {
		super();
		this.appointmentId = appointmentId;
		this.regNo = regNo;
		this.patientName = patientName;
		this.mobileNo = mobileNo;
		this.departmentName = departmentName;
		this.clinicName = clinicName;
		this.doctorName = doctorName;
		this.reqDate = reqDate;
		this.reqTime = reqTime;
		this.appDate = appDate;
		this.appStatus = appStatus;
	}









	public int getAppStatus() {
		return appStatus;
	}



	public void setAppStatus(int appStatus) {
		this.appStatus = appStatus;
	}



	public String getAppDate() {
		return appDate;
	}

	public void setAppDate(String appDate) {
		this.appDate = appDate;
	}

	public Long getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(Long appointmentId) {
		this.appointmentId = appointmentId;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getClinicName() {
		return clinicName;
	}

	public void setClinicName(String clinicName) {
		this.clinicName = clinicName;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getReqDate() {
		return reqDate;
	}

	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}

	public String getReqTime() {
		return reqTime;
	}

	public void setReqTime(String reqTime) {
		this.reqTime = reqTime;
	}
	
	

}
