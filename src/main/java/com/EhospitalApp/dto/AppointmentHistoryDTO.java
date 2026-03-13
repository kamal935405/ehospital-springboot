package com.EhospitalApp.dto;

import java.math.BigDecimal;
import java.sql.Date;

public class AppointmentHistoryDTO {

	private String patientName;
	private String departmentName;
	private Short  isAttended;
	private Date reqDate;
	private String doctorName;
	private String regNo;
	private BigDecimal  appointmentId;
	private Date appDate;
	private String clinicName;
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	public Short getIsAttended() {
		return isAttended;
	}
	public void setIsAttended(Short isAttended) {
		this.isAttended = isAttended;
	}
	public Date getReqDate() {
		return reqDate;
	}
	public void setReqDate(Date reqDate) {
		this.reqDate = reqDate;
	}
	public String getDoctorName() {
		return doctorName;
	}
	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}
	public String getRegNo() {
		return regNo;
	}
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}
	public BigDecimal getAppointmentId() {
		return appointmentId;
	}
	public void setAppointmentId(BigDecimal appointmentId) {
		this.appointmentId = appointmentId;
	}
	public Date getAppDate() {
		return appDate;
	}
	public void setAppDate(Date appDate) {
		this.appDate = appDate;
	}
	public String getClinicName() {
		return clinicName;
	}
	public void setClinicName(String clinicName) {
		this.clinicName = clinicName;
	}
	public AppointmentHistoryDTO(String patientName, String departmentName, Short isAttended, Date reqDate,
			String doctorName, String regNo, BigDecimal appointmentId, Date appDate, String clinicName) {
		super();
		this.patientName = patientName;
		this.departmentName = departmentName;
		this.isAttended = isAttended;
		this.reqDate = reqDate;
		this.doctorName = doctorName;
		this.regNo = regNo;
		this.appointmentId = appointmentId;
		this.appDate = appDate;
		this.clinicName = clinicName;
	}
	public AppointmentHistoryDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

	
	
	
	
	

}
