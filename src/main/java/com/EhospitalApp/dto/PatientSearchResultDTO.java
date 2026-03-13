package com.EhospitalApp.dto;

public class PatientSearchResultDTO {
	
	
	private String href;

    private String registration;
    private String patient;
    private String department;
    private String clinic;
    private String visitDate;
    private String mobileNo;
    private String guardianDetails;

    private Long deptid;
    private Long clinic_id;
    private Long unit_id;
    private Long shift_id;
    private Long room_id;
    
    
    public PatientSearchResultDTO(
    	    String href,
    	    String registration,
    	    String patient,
    	    String department,
    	    String clinic,
    	    String visitDate,
    	    String mobileNo,
    	    String guardianDetails,
    	    Long deptid,
    	    Long clinic_id,
    	    Long unit_id,
    	    Long shift_id,
    	    Long room_id
    	) {
    	    this.href = href;
    	    this.registration = registration;
    	    this.patient = patient;
    	    this.department = department;
    	    this.clinic = clinic;
    	    this.visitDate = visitDate;
    	    this.mobileNo = mobileNo;
    	    this.guardianDetails = guardianDetails;
    	    this.deptid = deptid;
    	    this.clinic_id = clinic_id;
    	    this.unit_id = unit_id;
    	    this.shift_id = shift_id;
    	    this.room_id = room_id;
    	}

    
	public String getHref() {
		return href;
	}
	public void setHref(String href) {
		this.href = href;
	}
	public String getRegistration() {
		return registration;
	}
	public void setRegistration(String registration) {
		this.registration = registration;
	}
	public String getPatient() {
		return patient;
	}
	public void setPatient(String patient) {
		this.patient = patient;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getClinic() {
		return clinic;
	}
	public void setClinic(String clinic) {
		this.clinic = clinic;
	}
	public String getVisitDate() {
		return visitDate;
	}
	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getGuardianDetails() {
		return guardianDetails;
	}
	public void setGuardianDetails(String guardianDetails) {
		this.guardianDetails = guardianDetails;
	}
	public Long getDeptid() {
		return deptid;
	}
	public void setDeptid(Long deptid) {
		this.deptid = deptid;
	}
	public Long getClinic_id() {
		return clinic_id;
	}
	public void setClinic_id(Long clinic_id) {
		this.clinic_id = clinic_id;
	}
	public Long getUnit_id() {
		return unit_id;
	}
	public void setUnit_id(Long unit_id) {
		this.unit_id = unit_id;
	}
	public Long getShift_id() {
		return shift_id;
	}
	public void setShift_id(Long shift_id) {
		this.shift_id = shift_id;
	}
	public Long getRoom_id() {
		return room_id;
	}
	public void setRoom_id(Long room_id) {
		this.room_id = room_id;
	}
	
    
}
