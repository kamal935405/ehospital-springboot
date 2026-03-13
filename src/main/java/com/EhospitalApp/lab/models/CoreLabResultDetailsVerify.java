package com.EhospitalApp.lab.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "core_lab_result_details_verify", schema = "laboratory")
public class CoreLabResultDetailsVerify {
	
	@EmbeddedId
	private CoreLabResultDetailsVerifyId id;

	@Column(name = "lab_result_details_id", nullable = false)
    private Long labResultDetailsId;

    @Column(name = "lab_result_details_id_year", nullable = false)
    private Integer labResultDetailsIdYear;

    @Column(name = "patient_name", length = 245, nullable = false)
    private String patientName;

    @Column(name = "p_sex", length = 45, nullable = false)
    private String pSex;

    @Column(name = "slno", nullable = false)
    private Integer slno;

    @Column(name = "orderno", length = 145)
    private String orderno;

    @Column(name = "service_id_name", length = 445)
    private String serviceIdName;

    @Column(name = "result_val", length = 445)
    private String resultVal;

    @Column(name = "result_unit", length = 445)
    private String resultUnit;

    @Column(name = "result_method", length = 445)
    private String resultMethod;

    @Column(name = "normal_range", length = 460)
    private String normalRange;

    @Column(name = "ab_flag", length = 445)
    private String abFlag;

    @Column(name = "observation_name", length = 545)
    private String observationName;

    @Column(name = "tech_ver_time")
    private LocalDateTime techVerTime;

    @Column(name = "comment", length = 500)
    private String comment;

    @Column(name = "comment_by", length = 900)
    private String commentBy;

    @Column(name = "status", nullable = false)
    private Integer status;

    @Column(name = "hospital_id", nullable = false)
    private Integer hospitalId;

    @Column(name = "verified_by")
    private Integer verifiedBy;

    @Column(name = "verified_by_name", length = 20)
    private String verifiedByName;

    @Column(name = "is_edit", nullable = false)
    private Integer isEdit;

    @Column(name = "last_edited_by", nullable = false)
    private Integer lastEditedBy;

    @Column(name = "last_edited_by_name", length = 100)
    private String lastEditedByName;

    @Column(name = "is_final_verified", nullable = false)
    private Integer isFinalVerified;

    @Column(name = "final_verified_by", nullable = false)
    private Integer finalVerifiedBy;

    @Column(name = "final_verified_by_name", length = 100)
    private String finalVerifiedByName;

    @Column(name = "package_test_id", nullable = false)
    private Integer packageTestId;

    @Column(name = "package_sub_test_id", nullable = false)
    private Integer packageSubTestId;

    @Column(name = "package_test_name", length = 150)
    private String packageTestName;

    @Column(name = "tech_verify_yn", length = 1)
    private String techVerifyYn;

    @Column(name = "tech_verify_id")
    private Integer techVerifyId;

    @Column(name = "tech_verify_name", length = 100)
    private String techVerifyName;

    @Column(name = "tech_veri_emp_id")
    private Integer techVeriEmpId;

    @Column(name = "tech_veri_emp_name")
    private String techVeriEmpName;

    @Column(name = "veri_emp_id")
    private Integer veriEmpId;

    @Column(name = "veri_emp_name")
    private String veriEmpName;

    @Column(name = "requi_id")
    private BigDecimal requiId;

    @Column(name = "requi_year")
    private Integer requiYear;

    @Column(name = "sample_type_name", length = 500)
    private String sampleTypeName;

    @Column(name = "verified_time")
    private LocalDateTime verifiedTime;

	public CoreLabResultDetailsVerifyId getId() {
		return id;
	}

	public void setId(CoreLabResultDetailsVerifyId id) {
		this.id = id;
	}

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

	public CoreLabResultDetailsVerify(CoreLabResultDetailsVerifyId id, Long labResultDetailsId,
			Integer labResultDetailsIdYear, String patientName, String pSex, Integer slno, String orderno,
			String serviceIdName, String resultVal, String resultUnit, String resultMethod, String normalRange,
			String abFlag, String observationName, LocalDateTime techVerTime, String comment, String commentBy,
			Integer status, Integer hospitalId, Integer verifiedBy, String verifiedByName, Integer isEdit,
			Integer lastEditedBy, String lastEditedByName, Integer isFinalVerified, Integer finalVerifiedBy,
			String finalVerifiedByName, Integer packageTestId, Integer packageSubTestId, String packageTestName,
			String techVerifyYn, Integer techVerifyId, String techVerifyName, Integer techVeriEmpId,
			String techVeriEmpName, Integer veriEmpId, String veriEmpName, BigDecimal requiId, Integer requiYear,
			String sampleTypeName, LocalDateTime verifiedTime) {
		super();
		this.id = id;
		this.labResultDetailsId = labResultDetailsId;
		this.labResultDetailsIdYear = labResultDetailsIdYear;
		this.patientName = patientName;
		this.pSex = pSex;
		this.slno = slno;
		this.orderno = orderno;
		this.serviceIdName = serviceIdName;
		this.resultVal = resultVal;
		this.resultUnit = resultUnit;
		this.resultMethod = resultMethod;
		this.normalRange = normalRange;
		this.abFlag = abFlag;
		this.observationName = observationName;
		this.techVerTime = techVerTime;
		this.comment = comment;
		this.commentBy = commentBy;
		this.status = status;
		this.hospitalId = hospitalId;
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

	public CoreLabResultDetailsVerify() {
		super();
		
	}
    
    
	
	
}
