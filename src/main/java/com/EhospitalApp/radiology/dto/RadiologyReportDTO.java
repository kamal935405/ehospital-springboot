package com.EhospitalApp.radiology.dto;

import java.time.LocalDate;
import java.time.ZonedDateTime;

public class RadiologyReportDTO {
	
    private Long id;
    private Integer hospitalId;
    private String regNo;
    private String nationalHealthId;
    private String nationalHealthIdNo;
    private String abhaPatName;
    private String gender;
    private Integer abhaYob;
    private String mobileNo;
    private String patFName;
    private String patMName;
    private String patLName;
    private String createdBy;
    private Integer createdById;
    private LocalDate createdOn;
    private Integer reportId;
    private Integer reportYear;
    private ZonedDateTime entryTime;
    private String testDetails;
    private String procedureName;
    private Integer accNo;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Integer getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}
	public String getRegNo() {
		return regNo;
	}
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}
	public String getNationalHealthId() {
		return nationalHealthId;
	}
	public void setNationalHealthId(String nationalHealthId) {
		this.nationalHealthId = nationalHealthId;
	}
	public String getNationalHealthIdNo() {
		return nationalHealthIdNo;
	}
	public void setNationalHealthIdNo(String nationalHealthIdNo) {
		this.nationalHealthIdNo = nationalHealthIdNo;
	}
	public String getAbhaPatName() {
		return abhaPatName;
	}
	public void setAbhaPatName(String abhaPatName) {
		this.abhaPatName = abhaPatName;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Integer getAbhaYob() {
		return abhaYob;
	}
	public void setAbhaYob(Integer abhaYob) {
		this.abhaYob = abhaYob;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getPatFName() {
		return patFName;
	}
	public void setPatFName(String patFName) {
		this.patFName = patFName;
	}
	public String getPatMName() {
		return patMName;
	}
	public void setPatMName(String patMName) {
		this.patMName = patMName;
	}
	public String getPatLName() {
		return patLName;
	}
	public void setPatLName(String patLName) {
		this.patLName = patLName;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public Integer getCreatedById() {
		return createdById;
	}
	public void setCreatedById(Integer createdById) {
		this.createdById = createdById;
	}
	public LocalDate getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(LocalDate createdOn) {
		this.createdOn = createdOn;
	}
	public Integer getReportId() {
		return reportId;
	}
	public void setReportId(Integer reportId) {
		this.reportId = reportId;
	}
	public Integer getReportYear() {
		return reportYear;
	}
	public void setReportYear(Integer reportYear) {
		this.reportYear = reportYear;
	}
	public ZonedDateTime getEntryTime() {
		return entryTime;
	}
	public void setEntryTime(ZonedDateTime entryTime) {
		this.entryTime = entryTime;
	}
	public String getTestDetails() {
		return testDetails;
	}
	public void setTestDetails(String testDetails) {
		this.testDetails = testDetails;
	}
	public String getProcedureName() {
		return procedureName;
	}
	public void setProcedureName(String procedureName) {
		this.procedureName = procedureName;
	}
	public Integer getAccNo() {
		return accNo;
	}
	public void setAccNo(Integer accNo) {
		this.accNo = accNo;
	}
	

    
}