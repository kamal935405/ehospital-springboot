package com.EhospitalApp.dto;


import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import com.EhospitalApp.lab.models.CoreLabResultDetailsVerify;
import com.EhospitalApp.lab.models.CoreLabResultVerify;
import com.EhospitalApp.models.LabObservationEntryMain;
import com.EhospitalApp.lab.models.LabQualifiedSample;

public class LabReportDTO {
	
	
	private String subTestName;
    private String dailySampleNoStr;
    private BigDecimal sampleNo;
    private int sampleYear;
    private String collectedDate;
    private String regNo;
    private String patientName;
    private String pAge;
    private String sex;
    private BigDecimal patientId;
    private BigDecimal reportId;
    private int reportYear;
    private String labReferenceNo;
    private int isLIS;
    private int coreLab;
    private int labCenterId;
    private String labName;
    
    
    public static LabReportDTO fromMainEntry(LabObservationEntryMain e) {
        LabReportDTO dto = new LabReportDTO();
        dto.setSubTestName(e.getSubTestName());
        dto.setDailySampleNoStr(e.getDailySampleNoStr());
        dto.setSampleNo(e.getSampleNo());
        dto.setSampleYear(e.getSampleYear());
        dto.setCollectedDate(formatDate(e.getExaminationDate()));
        dto.setRegNo(e.getRegNo());
        dto.setPatientName(e.getPname()); 
        dto.setpAge(e.getAge()); 
        dto.setSex(e.getPsex()); 
        dto.setPatientId(e.getPatientId());
        dto.setReportId(e.getReportId());
        dto.setReportYear(e.getReportYear());
        dto.setLabReferenceNo(e.getLabReferenceNo()); 
        dto.setIsLIS(0);
        dto.setCoreLab(0);
        dto.setLabCenterId(e.getLabCentreId());
        dto.setLabName("Microbiology");
        return dto;
    }

    // Helper method for date formatting
    private static String formatDate(OffsetDateTime dateTime) {
        if (dateTime == null) return "";
        // Format as dd/MM/yyyy
        return dateTime.getDayOfMonth() + "/" + dateTime.getMonthValue() + "/" + dateTime.getYear();
    }

    public static LabReportDTO fromQualifiedSample(LabQualifiedSample e) {
        LabReportDTO dto = new LabReportDTO();
        dto.setSubTestName(e.getTestSubtestDetails());
        dto.setDailySampleNoStr(e.getDailySamplenoStr());
        dto.setSampleNo(e.getSampleNo());
        dto.setSampleYear(e.getSampleYear());
        dto.setCollectedDate(formatDate(e.getCollectionDateTime()));
        dto.setRegNo(e.getRegNo());
        dto.setPatientName(e.getPatientName());
        dto.setpAge(e.getpAge()); 
        dto.setSex(e.getSex());
        dto.setPatientId(e.getPatientId());
        dto.setReportId(e.getSampleQualitySlno());
        dto.setReportYear(e.getSampleQualitySlYear());
        dto.setLabReferenceNo(e.getLabReferenceNo());
        dto.setIsLIS(1);
        dto.setCoreLab(0);
        dto.setLabCenterId(e.getLabCentreId());
        dto.setLabName(e.getLabName());
        return dto;
    }

    public static LabReportDTO fromCoreLab(CoreLabResultVerify e,List<CoreLabResultDetailsVerify> coreLabResutlDetail) {
       
    	//core lab observation test name
    	String observationNames = coreLabResutlDetail.stream()
    		    .map(CoreLabResultDetailsVerify::getObservationName)
    		    .filter(Objects::nonNull)
    		    .collect(Collectors.joining(","));
    	
    	
    	
    	LabReportDTO dto = new LabReportDTO();
        dto.setSubTestName(observationNames);
        dto.setDailySampleNoStr(e.getSampleNo());
        dto.setSampleNo(BigDecimal.ZERO);
        dto.setSampleYear(e.getSampleQualitySlYear());
        dto.setCollectedDate(formatDate(e.getCollectionDateTime()));
        dto.setRegNo(e.getUhid());
        String cleanedName = e.getPatientName().replace('^', ' ').replaceAll("\\s+", " ").trim();
        dto.setPatientName(cleanedName);
        dto.setpAge(e.getpAge()); 
        dto.setSex(e.getpSex());  
        dto.setPatientId(BigDecimal.ZERO);
        dto.setReportId(e.getSampleQualitySlno());
        dto.setReportYear(e.getSampleQualitySlYear());
        dto.setLabReferenceNo(e.getLabReferenceNo());
        dto.setIsLIS(1);
        dto.setCoreLab(1);
        dto.setLabCenterId(e.getLabCentreId());
        dto.setLabName("Smart New OPD Lab");
        return dto;
    }

 
    
	public String getLabName() {
		return labName;
	}

	public void setLabName(String labName) {
		this.labName = labName;
	}

	public String getSubTestName() {
		return subTestName;
	}
	public void setSubTestName(String subTestName) {
		this.subTestName = subTestName;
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
	public int getSampleYear() {
		return sampleYear;
	}
	public void setSampleYear(int sampleYear) {
		this.sampleYear = sampleYear;
	}
	public String getCollectedDate() {
		return collectedDate;
	}
	public void setCollectedDate(String collectedDate) {
		this.collectedDate = collectedDate;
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
	public String getpAge() {
		return pAge;
	}
	public void setpAge(String pAge) {
		this.pAge = pAge;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public BigDecimal getPatientId() {
		return patientId;
	}
	public void setPatientId(BigDecimal patientId) {
		this.patientId = patientId;
	}
	public BigDecimal getReportId() {
		return reportId;
	}
	public void setReportId(BigDecimal reportId) {
		this.reportId = reportId;
	}
	public int getReportYear() {
		return reportYear;
	}
	public void setReportYear(int reportYear) {
		this.reportYear = reportYear;
	}
	public String getLabReferenceNo() {
		return labReferenceNo;
	}
	public void setLabReferenceNo(String labReferenceNo) {
		this.labReferenceNo = labReferenceNo;
	}
	public int getIsLIS() {
		return isLIS;
	}
	public void setIsLIS(int isLIS) {
		this.isLIS = isLIS;
	}
	public int getCoreLab() {
		return coreLab;
	}
	public void setCoreLab(int coreLab) {
		this.coreLab = coreLab;
	}

	public int getLabCenterId() {
		return labCenterId;
	}

	public void setLabCenterId(int labCenterId) {
		this.labCenterId = labCenterId;
	}
    
    
    
    

}
