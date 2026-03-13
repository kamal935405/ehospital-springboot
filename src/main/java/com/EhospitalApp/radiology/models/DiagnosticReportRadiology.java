package com.EhospitalApp.radiology.models;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.ZonedDateTime;


@Entity
@Table(name = "diagnostic_report_radiology", schema = "clinical_data_repo")
public class DiagnosticReportRadiology {
	
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "_id")
    private Long id;

    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "reg_no", length = 20)
    private String regNo;

    @Column(name = "national_health_id", length = 200)
    private String nationalHealthId;

    @Column(name = "national_health_id_no", length = 100)
    private String nationalHealthIdNo;

    @Column(name = "abha_pat_name", length = 200)
    private String abhaPatName;

    @Column(name = "gender", length = 2)
    private String gender;

    @Column(name = "abha_yob")
    private Integer abhaYob;

    @Column(name = "mobile_no", length = 12)
    private String mobileNo;

    @Column(name = "pat_f_name", length = 100)
    private String patFName;

    @Column(name = "pat_m_name", length = 100)
    private String patMName;

    @Column(name = "pat_l_name", length = 100)
    private String patLName;

    @Column(name = "created_by")
    private String createdBy;

    @Column(name = "created_by_id")
    private Integer createdById;

    
    @Column(name = "created_on")
    private LocalDate createdOn;

    @Column(name = "report_str", columnDefinition = "text")
    private String reportStr;

    @Column(name = "report_id")
    private Integer reportId;

    @Column(name = "report_year")
    private Integer reportYear;

    @Column(name = "entry_time")
    private ZonedDateTime entryTime;

    @Column(name = "test_details", columnDefinition = "text")
    private String testDetails;

    @Column(name = "procedure_name", columnDefinition = "text")
    private String procedureName;

    @Column(name = "acc_no")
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

	public String getReportStr() {
		return reportStr;
	}

	public void setReportStr(String reportStr) {
		this.reportStr = reportStr;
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
