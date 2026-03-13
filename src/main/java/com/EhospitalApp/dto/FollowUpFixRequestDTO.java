package com.EhospitalApp.dto;

public class FollowUpFixRequestDTO {
	
    private String appDate;     
    private String regNo;
    private String entSystem;
    private Integer deptId;
    private Integer unitId;
    private Integer clinicId;
    private Integer roomId;
    private Integer docId;
    private Integer uid;
    private Integer appType;
    private Integer hospitalId;
	public String getAppDate() {
		return appDate;
	}
	public void setAppDate(String appDate) {
		this.appDate = appDate;
	}
	public String getRegNo() {
		return regNo;
	}
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}
	public String getEntSystem() {
		return entSystem;
	}
	public void setEntSystem(String entSystem) {
		this.entSystem = entSystem;
	}
	public Integer getDeptId() {
		return deptId;
	}
	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}
	public Integer getUnitId() {
		return unitId;
	}
	public void setUnitId(Integer unitId) {
		this.unitId = unitId;
	}
	public Integer getClinicId() {
		return clinicId;
	}
	public void setClinicId(Integer clinicId) {
		this.clinicId = clinicId;
	}
	public Integer getRoomId() {
		return roomId;
	}
	public void setRoomId(Integer roomId) {
		this.roomId = roomId;
	}
	public Integer getDocId() {
		return docId;
	}
	public void setDocId(Integer docId) {
		this.docId = docId;
	}
	public Integer getUid() {
		return uid;
	}
	public void setUid(Integer uid) {
		this.uid = uid;
	}
	public Integer getAppType() {
		return appType;
	}
	public void setAppType(Integer appType) {
		this.appType = appType;
	}
	public Integer getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}
	public FollowUpFixRequestDTO(String appDate, String regNo, String entSystem, Integer deptId, Integer unitId,
			Integer clinicId, Integer roomId, Integer docId, Integer uid, Integer appType, Integer hospitalId) {
		super();
		this.appDate = appDate;
		this.regNo = regNo;
		this.entSystem = entSystem;
		this.deptId = deptId;
		this.unitId = unitId;
		this.clinicId = clinicId;
		this.roomId = roomId;
		this.docId = docId;
		this.uid = uid;
		this.appType = appType;
		this.hospitalId = hospitalId;
	}
	public FollowUpFixRequestDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

    
    
    
}
