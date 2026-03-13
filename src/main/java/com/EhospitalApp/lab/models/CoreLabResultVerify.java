package com.EhospitalApp.lab.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "core_lab_result_verify", schema = "laboratory")
public class CoreLabResultVerify {

	@Id
	@Column(name = "lab_result_id", nullable = false)
	private Long labResultId;

	@Column(name = "uhid", length = 45, nullable = false)
	private String uhid;

	@Column(name = "sample_no", length = 145, nullable = false)
	private String sampleNo;

	@Column(name = "sample_quality_slno", precision = 19, scale = 0, nullable = false)
	private BigDecimal sampleQualitySlno;

	@Column(name = "sample_quality_sl_year", nullable = false)
	private Integer sampleQualitySlYear;

	

	@Column(name = "lab_result_id_year", nullable = false)
	private Integer labResultIdYear;

	@Column(name = "patient_name", length = 645, nullable = false)
	private String patientName;

	@Column(name = "p_sex", length = 45, nullable = false)
	private String pSex;

	@Column(name = "orderno", length = 145, nullable = false)
	private String orderNo;

	@Column(name = "status", nullable = false)
	private Integer status;

	@Column(name = "msg_id", length = 245)
	private String msgId;

	@Column(name = "verified_by", length = 445)
	private String verifiedBy;

	@Column(name = "verified_time", nullable = false)
	private OffsetDateTime verifiedTime;

	@Column(name = "tech_verified", length = 445)
	private String techVerified;

	@Column(name = "tech_ver_time")
	private OffsetDateTime techVerTime;

	@Column(name = "print_st", nullable = false)
	private Integer printSt;

	@Column(name = "hospital_id", nullable = false)
	private Integer hospitalId;

	@Column(name = "lab_centre_id")
	private Integer labCentreId;

	@Column(name = "ward_name")
	private String wardName;

	@Column(name = "lab_reference_no", length = 50)
	private String labReferenceNo;

	@Column(name = "lab_id", nullable = false)
	private Integer labId;

	@Column(name = "overall_comment")
	private String overallComment;

	@Column(name = "ward_id")
	private Integer wardId;

	@Column(name = "collection_date_time")
	private OffsetDateTime collectionDateTime;

	@Column(name = "p_age")
	private String pAge;

	@Column(name = "ipd_admission_id", precision = 18, scale = 0)
	private BigDecimal ipdAdmissionId;

	@Column(name = "dept_id")
	private Integer deptId;

	@Column(name = "unit_id")
	private Integer unitId;

	public String getUhid() {
		return uhid;
	}

	public void setUhid(String uhid) {
		this.uhid = uhid;
	}

	public String getSampleNo() {
		return sampleNo;
	}

	public void setSampleNo(String sampleNo) {
		this.sampleNo = sampleNo;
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

	public Long getLabResultId() {
		return labResultId;
	}

	public void setLabResultId(Long labResultId) {
		this.labResultId = labResultId;
	}

	public Integer getLabResultIdYear() {
		return labResultIdYear;
	}

	public void setLabResultIdYear(Integer labResultIdYear) {
		this.labResultIdYear = labResultIdYear;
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

	public String getOrderNo() {
		return orderNo;
	}

	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getMsgId() {
		return msgId;
	}

	public void setMsgId(String msgId) {
		this.msgId = msgId;
	}

	public String getVerifiedBy() {
		return verifiedBy;
	}

	public void setVerifiedBy(String verifiedBy) {
		this.verifiedBy = verifiedBy;
	}

	public OffsetDateTime getVerifiedTime() {
		return verifiedTime;
	}

	public void setVerifiedTime(OffsetDateTime verifiedTime) {
		this.verifiedTime = verifiedTime;
	}

	public String getTechVerified() {
		return techVerified;
	}

	public void setTechVerified(String techVerified) {
		this.techVerified = techVerified;
	}

	public OffsetDateTime getTechVerTime() {
		return techVerTime;
	}

	public void setTechVerTime(OffsetDateTime techVerTime) {
		this.techVerTime = techVerTime;
	}

	public Integer getPrintSt() {
		return printSt;
	}

	public void setPrintSt(Integer printSt) {
		this.printSt = printSt;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public Integer getLabCentreId() {
		return labCentreId;
	}

	public void setLabCentreId(Integer labCentreId) {
		this.labCentreId = labCentreId;
	}

	public String getWardName() {
		return wardName;
	}

	public void setWardName(String wardName) {
		this.wardName = wardName;
	}

	public String getLabReferenceNo() {
		return labReferenceNo;
	}

	public void setLabReferenceNo(String labReferenceNo) {
		this.labReferenceNo = labReferenceNo;
	}

	public Integer getLabId() {
		return labId;
	}

	public void setLabId(Integer labId) {
		this.labId = labId;
	}

	public String getOverallComment() {
		return overallComment;
	}

	public void setOverallComment(String overallComment) {
		this.overallComment = overallComment;
	}

	public Integer getWardId() {
		return wardId;
	}

	public void setWardId(Integer wardId) {
		this.wardId = wardId;
	}

	public OffsetDateTime getCollectionDateTime() {
		return collectionDateTime;
	}

	public void setCollectionDateTime(OffsetDateTime collectionDateTime) {
		this.collectionDateTime = collectionDateTime;
	}

	public String getpAge() {
		return pAge;
	}

	public void setpAge(String pAge) {
		this.pAge = pAge;
	}

	public BigDecimal getIpdAdmissionId() {
		return ipdAdmissionId;
	}

	public void setIpdAdmissionId(BigDecimal ipdAdmissionId) {
		this.ipdAdmissionId = ipdAdmissionId;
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

}
