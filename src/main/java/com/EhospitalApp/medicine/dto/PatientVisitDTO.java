package com.EhospitalApp.medicine.dto;

import java.time.LocalDate;

public class PatientVisitDTO {

	private String uhid;
	private String patientName;
	private String age;
	private String gender;
	private String departmentName;
	private String departmentNo;
	private String fatherName;
	private String address;
	private String mobile;
	private String doctor;
	private String roomNo;
	private String queueNo;
	private String unit;
	private String prescriptionId;
	

	public PatientVisitDTO(String uhid, String patientName, String age, String gender, String departmentName,
			String departmentNo, String fatherName, String address, String mobile, String doctor, String roomNo,
			String queueNo, String unit, String prescriptionId) {
		super();
		this.uhid = uhid;
		this.patientName = patientName;
		this.age = age;
		this.gender = gender;
		this.departmentName = departmentName;
		this.departmentNo = departmentNo;
		this.fatherName = fatherName;
		this.address = address;
		this.mobile = mobile;
		this.doctor = doctor;
		this.roomNo = roomNo;
		this.queueNo = queueNo;
		this.unit = unit;
		this.prescriptionId = prescriptionId;
	}



	public PatientVisitDTO() {
		super();
		// TODO Auto-generated constructor stub
	}



	public String getPrescriptionId() {
		return prescriptionId;
	}



	public void setPrescriptionId(String prescriptionId) {
		this.prescriptionId = prescriptionId;
	}



	public String getUhid() {
		return uhid;
	}

	public void setUhid(String uhid) {
		this.uhid = uhid;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDepartmentName() {
		return departmentName;
	}

	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}

	public String getDepartmentNo() {
		return departmentNo;
	}

	public void setDepartmentNo(String departmentNo) {
		this.departmentNo = departmentNo;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getDoctor() {
		return doctor;
	}

	public void setDoctor(String doctor) {
		this.doctor = doctor;
	}

	public String getRoomNo() {
		return roomNo;
	}

	public void setRoomNo(String roomNo) {
		this.roomNo = roomNo;
	}

	public String getQueueNo() {
		return queueNo;
	}

	public void setQueueNo(String queueNo) {
		this.queueNo = queueNo;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}



	
	
	

}
