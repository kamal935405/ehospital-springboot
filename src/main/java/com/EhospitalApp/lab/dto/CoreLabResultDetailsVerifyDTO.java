package com.EhospitalApp.lab.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CoreLabResultDetailsVerifyDTO {
	
	private Long labResultDetailsId;
    private Integer labResultDetailsIdYear;
    private String uhid;
    private String patientName;
    private String pSex;
    private Integer slno;
    private String orderno;
    private String serviceIdName;
    private String resultVal;
    private String resultUnit;
    private String resultMethod;
    private String sampleNo;
    private String normalRange;
    private String abFlag;
    private String observationName;
    private LocalDateTime techVerTime;
    private String comment;
    private String commentBy;
    private Integer status;
    private Integer hospitalId;
    private BigDecimal sampleQualitySlno;
    private Integer sampleQualitySlYear;
    private Integer testId;
    private Integer subTestId;
    private Integer verifiedBy;
    private String verifiedByName;
    private Integer isEdit;
    private Integer lastEditedBy;
    private String lastEditedByName;
    private Integer isFinalVerified;
    private Integer finalVerifiedBy;
    private String finalVerifiedByName;
    private Integer packageTestId;
    private Integer packageSubTestId;
    private String packageTestName;
    private String techVerifyYn;
    private Integer techVerifyId;
    private String techVerifyName;
    private Integer techVeriEmpId;
    private String techVeriEmpName;
    private Integer veriEmpId;
    private String veriEmpName;
    private BigDecimal requiId;
    private Integer requiYear;
    private String sampleTypeName;
    private LocalDateTime verifiedTime;
	public Long getLabResultDetailsId() {
		return labResultDetailsId;
	}
	public void setLabResultDetailsId(Long labResultDetailsId) {
		this.labResultDetailsId = labResultDetailsId;
	}
	public Integer getLabResultDetailsIdYear() {
		return labResultDetailsIdYear;
	}
	public void setLabResultDetailsIdYear(Integer labResultDetailsIdYear) {
		this.labResultDetailsIdYear = labResultDetailsIdYear;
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
	public String getpSex() {
		return pSex;
	}
	public void setpSex(String pSex) {
		this.pSex = pSex;
	}
	public Integer getSlno() {
		return slno;
	}
	public void setSlno(Integer slno) {
		this.slno = slno;
	}
	public String getOrderno() {
		return orderno;
	}
	public void setOrderno(String orderno) {
		this.orderno = orderno;
	}
	public String getServiceIdName() {
		return serviceIdName;
	}
	public void setServiceIdName(String serviceIdName) {
		this.serviceIdName = serviceIdName;
	}
	public String getResultVal() {
		return resultVal;
	}
	public void setResultVal(String resultVal) {
		this.resultVal = resultVal;
	}
	public String getResultUnit() {
		return resultUnit;
	}
	public void setResultUnit(String resultUnit) {
		this.resultUnit = resultUnit;
	}
	public String getResultMethod() {
		return resultMethod;
	}
	public void setResultMethod(String resultMethod) {
		this.resultMethod = resultMethod;
	}
	public String getSampleNo() {
		return sampleNo;
	}
	public void setSampleNo(String sampleNo) {
		this.sampleNo = sampleNo;
	}
	public String getNormalRange() {
		return normalRange;
	}
	public void setNormalRange(String normalRange) {
		this.normalRange = normalRange;
	}
	public String getAbFlag() {
		return abFlag;
	}
	public void setAbFlag(String abFlag) {
		this.abFlag = abFlag;
	}
	public String getObservationName() {
		return observationName;
	}
	public void setObservationName(String observationName) {
		this.observationName = observationName;
	}
	public LocalDateTime getTechVerTime() {
		return techVerTime;
	}
	public void setTechVerTime(LocalDateTime techVerTime) {
		this.techVerTime = techVerTime;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public String getCommentBy() {
		return commentBy;
	}
	public void setCommentBy(String commentBy) {
		this.commentBy = commentBy;
	}
	public Integer getStatus() {
		return status;
	}
	public void setStatus(Integer status) {
		this.status = status;
	}
	public Integer getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}
	public BigDecimal getSampleQualitySlno() {
		return sampleQualitySlno;
	}
	public void setSampleQualitySlno(BigDecimal sampleQualitySlno) {
		this.sampleQualitySlno = sampleQualitySlno;
	}
	public Integer getSampleQualitySlYear() {
		return sampleQualitySlYear;
	}
	public void setSampleQualitySlYear(Integer sampleQualitySlYear) {
		this.sampleQualitySlYear = sampleQualitySlYear;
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
	public Integer getVerifiedBy() {
		return verifiedBy;
	}
	public void setVerifiedBy(Integer verifiedBy) {
		this.verifiedBy = verifiedBy;
	}
	public String getVerifiedByName() {
		return verifiedByName;
	}
	public void setVerifiedByName(String verifiedByName) {
		this.verifiedByName = verifiedByName;
	}
	public Integer getIsEdit() {
		return isEdit;
	}
	public void setIsEdit(Integer isEdit) {
		this.isEdit = isEdit;
	}
	public Integer getLastEditedBy() {
		return lastEditedBy;
	}
	public void setLastEditedBy(Integer lastEditedBy) {
		this.lastEditedBy = lastEditedBy;
	}
	public String getLastEditedByName() {
		return lastEditedByName;
	}
	public void setLastEditedByName(String lastEditedByName) {
		this.lastEditedByName = lastEditedByName;
	}
	public Integer getIsFinalVerified() {
		return isFinalVerified;
	}
	public void setIsFinalVerified(Integer isFinalVerified) {
		this.isFinalVerified = isFinalVerified;
	}
	public Integer getFinalVerifiedBy() {
		return finalVerifiedBy;
	}
	public void setFinalVerifiedBy(Integer finalVerifiedBy) {
		this.finalVerifiedBy = finalVerifiedBy;
	}
	public String getFinalVerifiedByName() {
		return finalVerifiedByName;
	}
	public void setFinalVerifiedByName(String finalVerifiedByName) {
		this.finalVerifiedByName = finalVerifiedByName;
	}
	public Integer getPackageTestId() {
		return packageTestId;
	}
	public void setPackageTestId(Integer packageTestId) {
		this.packageTestId = packageTestId;
	}
	public Integer getPackageSubTestId() {
		return packageSubTestId;
	}
	public void setPackageSubTestId(Integer packageSubTestId) {
		this.packageSubTestId = packageSubTestId;
	}
	public String getPackageTestName() {
		return packageTestName;
	}
	public void setPackageTestName(String packageTestName) {
		this.packageTestName = packageTestName;
	}
	public String getTechVerifyYn() {
		return techVerifyYn;
	}
	public void setTechVerifyYn(String techVerifyYn) {
		this.techVerifyYn = techVerifyYn;
	}
	public Integer getTechVerifyId() {
		return techVerifyId;
	}
	public void setTechVerifyId(Integer techVerifyId) {
		this.techVerifyId = techVerifyId;
	}
	public String getTechVerifyName() {
		return techVerifyName;
	}
	public void setTechVerifyName(String techVerifyName) {
		this.techVerifyName = techVerifyName;
	}
	public Integer getTechVeriEmpId() {
		return techVeriEmpId;
	}
	public void setTechVeriEmpId(Integer techVeriEmpId) {
		this.techVeriEmpId = techVeriEmpId;
	}
	public String getTechVeriEmpName() {
		return techVeriEmpName;
	}
	public void setTechVeriEmpName(String techVeriEmpName) {
		this.techVeriEmpName = techVeriEmpName;
	}
	public Integer getVeriEmpId() {
		return veriEmpId;
	}
	public void setVeriEmpId(Integer veriEmpId) {
		this.veriEmpId = veriEmpId;
	}
	public String getVeriEmpName() {
		return veriEmpName;
	}
	public void setVeriEmpName(String veriEmpName) {
		this.veriEmpName = veriEmpName;
	}
	public BigDecimal getRequiId() {
		return requiId;
	}
	public void setRequiId(BigDecimal requiId) {
		this.requiId = requiId;
	}
	public Integer getRequiYear() {
		return requiYear;
	}
	public void setRequiYear(Integer requiYear) {
		this.requiYear = requiYear;
	}
	public String getSampleTypeName() {
		return sampleTypeName;
	}
	public void setSampleTypeName(String sampleTypeName) {
		this.sampleTypeName = sampleTypeName;
	}
	public LocalDateTime getVerifiedTime() {
		return verifiedTime;
	}
	public void setVerifiedTime(LocalDateTime verifiedTime) {
		this.verifiedTime = verifiedTime;
	}
	public CoreLabResultDetailsVerifyDTO(Long labResultDetailsId, Integer labResultDetailsIdYear, String uhid,
			String patientName, String pSex, Integer slno, String orderno, String serviceIdName, String resultVal,
			String resultUnit, String resultMethod, String sampleNo, String normalRange, String abFlag,
			String observationName, LocalDateTime techVerTime, String comment, String commentBy, Integer status,
			Integer hospitalId, BigDecimal sampleQualitySlno, Integer sampleQualitySlYear, Integer testId,
			Integer subTestId, Integer verifiedBy, String verifiedByName, Integer isEdit, Integer lastEditedBy,
			String lastEditedByName, Integer isFinalVerified, Integer finalVerifiedBy, String finalVerifiedByName,
			Integer packageTestId, Integer packageSubTestId, String packageTestName, String techVerifyYn,
			Integer techVerifyId, String techVerifyName, Integer techVeriEmpId, String techVeriEmpName,
			Integer veriEmpId, String veriEmpName, BigDecimal requiId, Integer requiYear, String sampleTypeName,
			LocalDateTime verifiedTime) {
		super();
		this.labResultDetailsId = labResultDetailsId;
		this.labResultDetailsIdYear = labResultDetailsIdYear;
		this.uhid = uhid;
		this.patientName = patientName;
		this.pSex = pSex;
		this.slno = slno;
		this.orderno = orderno;
		this.serviceIdName = serviceIdName;
		this.resultVal = resultVal;
		this.resultUnit = resultUnit;
		this.resultMethod = resultMethod;
		this.sampleNo = sampleNo;
		this.normalRange = normalRange;
		this.abFlag = abFlag;
		this.observationName = observationName;
		this.techVerTime = techVerTime;
		this.comment = comment;
		this.commentBy = commentBy;
		this.status = status;
		this.hospitalId = hospitalId;
		this.sampleQualitySlno = sampleQualitySlno;
		this.sampleQualitySlYear = sampleQualitySlYear;
		this.testId = testId;
		this.subTestId = subTestId;
		this.verifiedBy = verifiedBy;
		this.verifiedByName = verifiedByName;
		this.isEdit = isEdit;
		this.lastEditedBy = lastEditedBy;
		this.lastEditedByName = lastEditedByName;
		this.isFinalVerified = isFinalVerified;
		this.finalVerifiedBy = finalVerifiedBy;
		this.finalVerifiedByName = finalVerifiedByName;
		this.packageTestId = packageTestId;
		this.packageSubTestId = packageSubTestId;
		this.packageTestName = packageTestName;
		this.techVerifyYn = techVerifyYn;
		this.techVerifyId = techVerifyId;
		this.techVerifyName = techVerifyName;
		this.techVeriEmpId = techVeriEmpId;
		this.techVeriEmpName = techVeriEmpName;
		this.veriEmpId = veriEmpId;
		this.veriEmpName = veriEmpName;
		this.requiId = requiId;
		this.requiYear = requiYear;
		this.sampleTypeName = sampleTypeName;
		this.verifiedTime = verifiedTime;
	}
    
    
    

}
