package com.EhospitalApp.corelab.models;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "core_lab_results", schema = "laboratory")
public class CoreLabResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_year")
    private Integer idYear;

    @Column(name = "uhid", nullable = false, length = 45)
    private String uhid;

    @Column(name = "sample_no", nullable = false, length = 100)
    private String sampleNo;

    @Column(name = "pdf_recived_date", nullable = false)
    private OffsetDateTime pdfReceivedDate;

    @Column(name = "filename", length = 200)
    private String filename;

    @Column(name = "pdf_file", columnDefinition = "text")
    private String pdfFile;

    @Column(name = "status", nullable = false)
    private Integer status;

    @Column(name = "patient_name", length = 645)
    private String patientName;

    @Column(name = "p_sex", length = 645)
    private String pSex;

    @Column(name = "orderno", length = 645)
    private String orderno;

    @Column(name = "hospital_id", nullable = false)
    private Integer hospitalId;

    @Column(name = "verified_by")
    private Integer verifiedBy;

    @Column(name = "lab_centre_id")
    private Integer labCentreId;

    @Column(name = "ward_name", columnDefinition = "text")
    private String wardName;

    @Column(name = "lab_reference_no", length = 100)
    private String labReferenceNo;

    @Column(name = "lab_id", nullable = false)
    private Integer labId;

    @Column(name = "sample_quality_slno", precision = 19, scale = 0, nullable = false)
    private java.math.BigDecimal sampleQualitySlno;

    @Column(name = "sample_quality_sl_year", nullable = false)
    private Integer sampleQualitySlYear;

    @Column(name = "sample_collection_date")
    private OffsetDateTime sampleCollectionDate;

    @Column(name = "lab_name", length = 145)
    private String labName;

    @Column(name = "caption", length = 300)
    private String caption;

    @Column(name = "daiagnosis", length = 500)
    private String daiagnosis;

    @Column(name = "remarks", length = 500)
    private String remarks;

    @Column(name = "report_date")
    private LocalDate reportDate;

    @Column(name = "report_type")
    private Integer reportType;

    @Column(name = "report_type_desc", length = 100)
    private String reportTypeDesc;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getIdYear() {
		return idYear;
	}

	public void setIdYear(Integer idYear) {
		this.idYear = idYear;
	}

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

	public OffsetDateTime getPdfReceivedDate() {
		return pdfReceivedDate;
	}

	public void setPdfReceivedDate(OffsetDateTime pdfReceivedDate) {
		this.pdfReceivedDate = pdfReceivedDate;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getPdfFile() {
		return pdfFile;
	}

	public void setPdfFile(String pdfFile) {
		this.pdfFile = pdfFile;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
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

	public String getOrderno() {
		return orderno;
	}

	public void setOrderno(String orderno) {
		this.orderno = orderno;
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

	public java.math.BigDecimal getSampleQualitySlno() {
		return sampleQualitySlno;
	}

	public void setSampleQualitySlno(java.math.BigDecimal sampleQualitySlno) {
		this.sampleQualitySlno = sampleQualitySlno;
	}

	public Integer getSampleQualitySlYear() {
		return sampleQualitySlYear;
	}

	public void setSampleQualitySlYear(Integer sampleQualitySlYear) {
		this.sampleQualitySlYear = sampleQualitySlYear;
	}

	public OffsetDateTime getSampleCollectionDate() {
		return sampleCollectionDate;
	}

	public void setSampleCollectionDate(OffsetDateTime sampleCollectionDate) {
		this.sampleCollectionDate = sampleCollectionDate;
	}

	public String getLabName() {
		return labName;
	}

	public void setLabName(String labName) {
		this.labName = labName;
	}

	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}

	public String getDaiagnosis() {
		return daiagnosis;
	}

	public void setDaiagnosis(String daiagnosis) {
		this.daiagnosis = daiagnosis;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public LocalDate getReportDate() {
		return reportDate;
	}

	public void setReportDate(LocalDate reportDate) {
		this.reportDate = reportDate;
	}

	public Integer getReportType() {
		return reportType;
	}

	public void setReportType(Integer reportType) {
		this.reportType = reportType;
	}

	public String getReportTypeDesc() {
		return reportTypeDesc;
	}

	public void setReportTypeDesc(String reportTypeDesc) {
		this.reportTypeDesc = reportTypeDesc;
	}

	public CoreLabResult(Long id, Integer idYear, String uhid, String sampleNo, OffsetDateTime pdfReceivedDate,
			String filename, String pdfFile, Integer status, String patientName, String pSex, String orderno,
			Integer hospitalId, Integer verifiedBy, Integer labCentreId, String wardName, String labReferenceNo,
			Integer labId, BigDecimal sampleQualitySlno, Integer sampleQualitySlYear,
			OffsetDateTime sampleCollectionDate, String labName, String caption, String daiagnosis, String remarks,
			LocalDate reportDate, Integer reportType, String reportTypeDesc) {
		super();
		this.id = id;
		this.idYear = idYear;
		this.uhid = uhid;
		this.sampleNo = sampleNo;
		this.pdfReceivedDate = pdfReceivedDate;
		this.filename = filename;
		this.pdfFile = pdfFile;
		this.status = status;
		this.patientName = patientName;
		this.pSex = pSex;
		this.orderno = orderno;
		this.hospitalId = hospitalId;
		this.verifiedBy = verifiedBy;
		this.labCentreId = labCentreId;
		this.wardName = wardName;
		this.labReferenceNo = labReferenceNo;
		this.labId = labId;
		this.sampleQualitySlno = sampleQualitySlno;
		this.sampleQualitySlYear = sampleQualitySlYear;
		this.sampleCollectionDate = sampleCollectionDate;
		this.labName = labName;
		this.caption = caption;
		this.daiagnosis = daiagnosis;
		this.remarks = remarks;
		this.reportDate = reportDate;
		this.reportType = reportType;
		this.reportTypeDesc = reportTypeDesc;
	}
    
    
    
}
