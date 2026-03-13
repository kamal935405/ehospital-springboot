package com.EhospitalApp.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;


public class LabReportMainDTO {
	
	
    private String uhid;
    private String dailySampleNoStr;
    private BigDecimal sampleNo;
    private Integer sampleYear;
    private BigDecimal reportId;
    private Integer reportYear;
    private Integer labId;
    private Integer subCentreId;
    private String reportStr;
    private Integer isAnnalizer;
    private Integer hospitalId;
    private String sampleCollectionDate;
    private String labName;
    private String labReportData;
    private String phrDetail;
    private Integer isHl7MsgDone;
    private Integer reportStatus;
    private Integer pdfReportDone;
    private String  verifyTime;
    private String mobileNo;
    private String  entryTime;
    private BigDecimal labReportSlno;
	public String getUhid() {
		return uhid;
	}
	public void setUhid(String uhid) {
		this.uhid = uhid;
	}
	public String getDailySampleNoStr() {
		return dailySampleNoStr;
	}
	public void setDailySampleNoStr(String dailySampleNoStr) {
		this.dailySampleNoStr = dailySampleNoStr;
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
	public Integer getLabId() {
		return labId;
	}
	public void setLabId(Integer labId) {
		this.labId = labId;
	}
	public Integer getSubCentreId() {
		return subCentreId;
	}
	public void setSubCentreId(Integer subCentreId) {
		this.subCentreId = subCentreId;
	}
	public String getReportStr() {
		return reportStr;
	}
	public void setReportStr(String reportStr) {
		this.reportStr = reportStr;
	}
	public Integer getIsAnnalizer() {
		return isAnnalizer;
	}
	public void setIsAnnalizer(Integer isAnnalizer) {
		this.isAnnalizer = isAnnalizer;
	}
	public Integer getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}
	public String getSampleCollectionDate() {
		return sampleCollectionDate;
	}
	public void setSampleCollectionDate(String sampleCollectionDate) {
		this.sampleCollectionDate = sampleCollectionDate;
	}
	public String getLabName() {
		return labName;
	}
	public void setLabName(String labName) {
		this.labName = labName;
	}
	public String getLabReportData() {
		return labReportData;
	}
	public void setLabReportData(String labReportData) {
		this.labReportData = labReportData;
	}
	public String getPhrDetail() {
		return phrDetail;
	}
	public void setPhrDetail(String phrDetail) {
		this.phrDetail = phrDetail;
	}
	public Integer getIsHl7MsgDone() {
		return isHl7MsgDone;
	}
	public void setIsHl7MsgDone(Integer isHl7MsgDone) {
		this.isHl7MsgDone = isHl7MsgDone;
	}
	public Integer getReportStatus() {
		return reportStatus;
	}
	public void setReportStatus(Integer reportStatus) {
		this.reportStatus = reportStatus;
	}
	public Integer getPdfReportDone() {
		return pdfReportDone;
	}
	public void setPdfReportDone(Integer pdfReportDone) {
		this.pdfReportDone = pdfReportDone;
	}
	
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public BigDecimal getLabReportSlno() {
		return labReportSlno;
	}
	public void setLabReportSlno(BigDecimal labReportSlno) {
		this.labReportSlno = labReportSlno;
	}
	
	
	
	public String getVerifyTime() {
		return verifyTime;
	}
	public void setVerifyTime(String verifyTime) {
		this.verifyTime = verifyTime;
	}
	public String getEntryTime() {
		return entryTime;
	}
	public void setEntryTime(String entryTime) {
		this.entryTime = entryTime;
	}
	
	
	
	public LabReportMainDTO(String uhid, String dailySampleNoStr, BigDecimal sampleNo, Integer sampleYear,
			BigDecimal reportId, Integer reportYear, Integer labId, Integer subCentreId, String reportStr,
			Integer isAnnalizer, Integer hospitalId, String sampleCollectionDate, String labName, String labReportData,
			String phrDetail, Integer isHl7MsgDone, Integer reportStatus, Integer pdfReportDone, String verifyTime,
			String mobileNo, String entryTime, BigDecimal labReportSlno) {
		super();
		this.uhid = uhid;
		this.dailySampleNoStr = dailySampleNoStr;
		this.sampleNo = sampleNo;
		this.sampleYear = sampleYear;
		this.reportId = reportId;
		this.reportYear = reportYear;
		this.labId = labId;
		this.subCentreId = subCentreId;
		this.reportStr = reportStr;
		this.isAnnalizer = isAnnalizer;
		this.hospitalId = hospitalId;
		this.sampleCollectionDate = sampleCollectionDate;
		this.labName = labName;
		this.labReportData = labReportData;
		this.phrDetail = phrDetail;
		this.isHl7MsgDone = isHl7MsgDone;
		this.reportStatus = reportStatus;
		this.pdfReportDone = pdfReportDone;
		this.verifyTime = verifyTime;
		this.mobileNo = mobileNo;
		this.entryTime = entryTime;
		this.labReportSlno = labReportSlno;
	}
	public LabReportMainDTO() {
		super();
		// TODO Auto-generated constructor stub
	}


	
    

	    
	    
    
    

}
