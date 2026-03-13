package com.EhospitalApp.dto;


public class LabSampleHeaderDTO {

    // Sample details
    private String dailySampleNo;
    private Integer sampleYear;
    private String status;

    // Lab centre
    private Integer labCentreId;
    private String labCentreName;
    private String labName;
    private Integer labId;
    private String labReferenceNo;

    // Dates
    private String receiveTime;   // formatted
    private String orderDate;     // formatted

    // Patient details
    private String regNo;
    private String patientName;
    private String patientAddress;
    private String sex;
    private String mobileNo;
    private String mrdNo;
    private String filePosition;
    private String dob;

    // Department / ward / unit
    private Integer deptId;
    private String deptName;
    private Integer wardId;
    private String wardName;
    private Integer unitId;
    private String unitName;
    private String unitInCharge;

    // Order details
    private String orderByName;

    // Misc
    private Integer isShared;
    private String srfId;
	public String getDailySampleNo() {
		return dailySampleNo;
	}
	public void setDailySampleNo(String dailySampleNo) {
		this.dailySampleNo = dailySampleNo;
	}
	public Integer getSampleYear() {
		return sampleYear;
	}
	public void setSampleYear(Integer sampleYear) {
		this.sampleYear = sampleYear;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Integer getLabCentreId() {
		return labCentreId;
	}
	public void setLabCentreId(Integer labCentreId) {
		this.labCentreId = labCentreId;
	}
	public String getLabCentreName() {
		return labCentreName;
	}
	public void setLabCentreName(String labCentreName) {
		this.labCentreName = labCentreName;
	}
	public String getLabName() {
		return labName;
	}
	public void setLabName(String labName) {
		this.labName = labName;
	}
	public Integer getLabId() {
		return labId;
	}
	public void setLabId(Integer labId) {
		this.labId = labId;
	}
	public String getLabReferenceNo() {
		return labReferenceNo;
	}
	public void setLabReferenceNo(String labReferenceNo) {
		this.labReferenceNo = labReferenceNo;
	}
	public String getReceiveTime() {
		return receiveTime;
	}
	public void setReceiveTime(String receiveTime) {
		this.receiveTime = receiveTime;
	}
	public String getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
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
	public String getPatientAddress() {
		return patientAddress;
	}
	public void setPatientAddress(String patientAddress) {
		this.patientAddress = patientAddress;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getMrdNo() {
		return mrdNo;
	}
	public void setMrdNo(String mrdNo) {
		this.mrdNo = mrdNo;
	}
	public String getFilePosition() {
		return filePosition;
	}
	public void setFilePosition(String filePosition) {
		this.filePosition = filePosition;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public Integer getDeptId() {
		return deptId;
	}
	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}
	public String getDeptName() {
		return deptName;
	}
	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}
	public Integer getWardId() {
		return wardId;
	}
	public void setWardId(Integer wardId) {
		this.wardId = wardId;
	}
	public String getWardName() {
		return wardName;
	}
	public void setWardName(String wardName) {
		this.wardName = wardName;
	}
	public Integer getUnitId() {
		return unitId;
	}
	public void setUnitId(Integer unitId) {
		this.unitId = unitId;
	}
	public String getUnitName() {
		return unitName;
	}
	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}
	public String getUnitInCharge() {
		return unitInCharge;
	}
	public void setUnitInCharge(String unitInCharge) {
		this.unitInCharge = unitInCharge;
	}
	public String getOrderByName() {
	    return orderByName;
	}

	public void setOrderByName(String orderByName) {
	    if (orderByName != null && orderByName.contains("~")) {
	        orderByName = orderByName.split("~")[1];
	    }
	    this.orderByName = orderByName;
	}
	public Integer getIsShared() {
		return isShared;
	}
	public void setIsShared(Integer isShared) {
		this.isShared = isShared;
	}
	public String getSrfId() {
		return srfId;
	}
	public void setSrfId(String srfId) {
		this.srfId = srfId;
	}
	public LabSampleHeaderDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LabSampleHeaderDTO(String dailySampleNo, Integer sampleYear, String status, Integer labCentreId,
			String labCentreName, String labName, Integer labId, String labReferenceNo, String receiveTime,
			String orderDate, String regNo, String patientName, String patientAddress, String sex, String mobileNo,
			String mrdNo, String filePosition, String dob, Integer deptId, String deptName, Integer wardId,
			String wardName, Integer unitId, String unitName, String unitInCharge, String orderByName, Integer isShared,
			String srfId) {
		super();
		this.dailySampleNo = dailySampleNo;
		this.sampleYear = sampleYear;
		this.status = status;
		this.labCentreId = labCentreId;
		this.labCentreName = labCentreName;
		this.labName = labName;
		this.labId = labId;
		this.labReferenceNo = labReferenceNo;
		this.receiveTime = receiveTime;
		this.orderDate = orderDate;
		this.regNo = regNo;
		this.patientName = patientName;
		this.patientAddress = patientAddress;
		this.sex = sex;
		this.mobileNo = mobileNo;
		this.mrdNo = mrdNo;
		this.filePosition = filePosition;
		this.dob = dob;
		this.deptId = deptId;
		this.deptName = deptName;
		this.wardId = wardId;
		this.wardName = wardName;
		this.unitId = unitId;
		this.unitName = unitName;
		this.unitInCharge = unitInCharge;
		this.orderByName = orderByName;
		this.isShared = isShared;
		this.srfId = srfId;
	}
	
	
    
    
    
}

