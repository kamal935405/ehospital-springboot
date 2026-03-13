package com.EhospitalApp.dto;

public class VisitedDeptResponse {

	private String noOfVisit;
	private String deptId;
	private String unitId;
	private String clinicId;
	private String doctorId;
	private String hospitalId;
	private String deptName;
	private String unitName;
	private String clinicName;
	private String docName;
	public String getNoOfVisit() {
		return noOfVisit;
	}
	public void setNoOfVisit(String noOfVisit) {
		this.noOfVisit = noOfVisit;
	}
	public String getDeptId() {
		return deptId;
	}
	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}
	public String getUnitId() {
		return unitId;
	}
	public void setUnitId(String unitId) {
		this.unitId = unitId;
	}
	public String getClinicId() {
		return clinicId;
	}
	public void setClinicId(String clinicId) {
		this.clinicId = clinicId;
	}
	public String getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}
	public String getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	public String getUnitName() {
		return unitName;
	}
	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}
	public String getClinicName() {
		return clinicName;
	}
	public void setClinicName(String clinicName) {
		this.clinicName = clinicName;
	}
	public String getDocName() {
		return docName;
	}
	public void setDocName(String docName) {
		this.docName = docName;
	}
	public VisitedDeptResponse(String noOfVisit, String deptId, String unitId, String clinicId, String doctorId,
			String hospitalId, String deptName, String unitName, String clinicName, String docName) {
		super();
		this.noOfVisit = noOfVisit;
		this.deptId = deptId;
		this.unitId = unitId;
		this.clinicId = clinicId;
		this.doctorId = doctorId;
		this.hospitalId = hospitalId;
		this.deptName = deptName;
		this.unitName = unitName;
		this.clinicName = clinicName;
		this.docName = docName;
	}
	public VisitedDeptResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	

}
