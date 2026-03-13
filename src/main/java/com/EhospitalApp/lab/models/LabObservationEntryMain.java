package com.EhospitalApp.lab.models;


import java.math.BigDecimal;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "lab_observation_entry_main")
public class LabObservationEntryMain {

	@Id
	@Column(name = "slno")
	private BigDecimal slno;

	@Column(name = "sl_year")
	private Integer slYear;

	@Column(name = "report_id")
	private BigDecimal reportId;

	@Column(name = "report_year")
	private Integer reportYear;

	@Column(name = "hospital_id")
	private Integer hospitalId;

	@Column(name = "test_id")
	private Integer testId;

	@Column(name = "sub_test_id")
	private Integer subTestId;

	@Column(name = "test_name")
	private String testName;

	@Column(name = "sub_test_name")
	private String subTestName;

	@Column(name = "sample_no")
	private BigDecimal sampleNo;

	@Column(name = "sample_year")
	private Integer sampleYear;

	@Column(name = "sample_type_id")
	private Integer sampleTypeId;

	@Column(name = "sample_type_desc")
	private String sampleTypeDesc;

	@Column(name = "lab_id")
	private Integer labId;

	@Column(name = "examinationdate")
	private OffsetDateTime examinationDate;

	@Column(name = "reg_no")
	private String regNo;
	
	

	public BigDecimal getSlno() {
		return slno;
	}

	public void setSlno(BigDecimal slno) {
		this.slno = slno;
	}

	public Integer getSlYear() {
		return slYear;
	}

	public void setSlYear(Integer slYear) {
		this.slYear = slYear;
	}

	public BigDecimal getReportId() {
		return reportId;
	}

	public void setReportId(BigDecimal reportId) {
		this.reportId = reportId;
	}

	public Integer getReportYear() {
		return reportYear;
	}

	public void setReportYear(Integer reportYear) {
		this.reportYear = reportYear;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public Integer getTestId() {
		return testId;
	}

	public void setTestId(Integer testId) {
		this.testId = testId;
	}

	public Integer getSubTestId() {
		return subTestId;
	}

	public void setSubTestId(Integer subTestId) {
		this.subTestId = subTestId;
	}

	public String getTestName() {
		return testName;
	}

	public void setTestName(String testName) {
		this.testName = testName;
	}

	public String getSubTestName() {
		return subTestName;
	}

	public void setSubTestName(String subTestName) {
		this.subTestName = subTestName;
	}

	public BigDecimal getSampleNo() {
		return sampleNo;
	}

	public void setSampleNo(BigDecimal sampleNo) {
		this.sampleNo = sampleNo;
	}

	public Integer getSampleYear() {
		return sampleYear;
	}

	public void setSampleYear(Integer sampleYear) {
		this.sampleYear = sampleYear;
	}

	public Integer getSampleTypeId() {
		return sampleTypeId;
	}

	public void setSampleTypeId(Integer sampleTypeId) {
		this.sampleTypeId = sampleTypeId;
	}

	public String getSampleTypeDesc() {
		return sampleTypeDesc;
	}

	public void setSampleTypeDesc(String sampleTypeDesc) {
		this.sampleTypeDesc = sampleTypeDesc;
	}

	public Integer getLabId() {
		return labId;
	}

	public void setLabId(Integer labId) {
		this.labId = labId;
	}

	public OffsetDateTime getExaminationDate() {
		return examinationDate;
	}

	public void setExaminationDate(OffsetDateTime examinationDate) {
		this.examinationDate = examinationDate;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public LabObservationEntryMain(BigDecimal slno, Integer slYear, BigDecimal reportId, Integer reportYear,
			Integer hospitalId, Integer testId, Integer subTestId, String testName, String subTestName,
			BigDecimal sampleNo, Integer sampleYear, Integer sampleTypeId, String sampleTypeDesc, Integer labId,
			OffsetDateTime examinationDate, String regNo) {
		super();
		this.slno = slno;
		this.slYear = slYear;
		this.reportId = reportId;
		this.reportYear = reportYear;
		this.hospitalId = hospitalId;
		this.testId = testId;
		this.subTestId = subTestId;
		this.testName = testName;
		this.subTestName = subTestName;
		this.sampleNo = sampleNo;
		this.sampleYear = sampleYear;
		this.sampleTypeId = sampleTypeId;
		this.sampleTypeDesc = sampleTypeDesc;
		this.labId = labId;
		this.examinationDate = examinationDate;
		this.regNo = regNo;
	}

	public LabObservationEntryMain() {
		super();
		
	}
	
	
}
