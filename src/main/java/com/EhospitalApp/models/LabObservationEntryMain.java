package com.EhospitalApp.models;


import java.math.BigDecimal;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "lab_observation_entry_main")
public class LabObservationEntryMain {

	@EmbeddedId
    private LabObservationEntryMainId id;

    @Column(name = "report_id")
    private BigDecimal reportId;

    @Column(name = "report_year")
    private Integer reportYear;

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

    @Column(name = "template_used")
    private String templateUsed;

    @Column(name = "template_caption")
    private String templateCaption;

    @Column(name = "template_sl_no")
    private Long templateSlNo;

    @Column(name = "subtest_result")
    private String subtestResult;

    @Column(name = "subtest_result_unit")
    private String subtestResultUnit;

    @Column(name = "normal_lower_range")
    private BigDecimal normalLowerRange;

    @Column(name = "normal_upper_range")
    private BigDecimal normalUpperRange;

    @Column(name = "verifyby")
    private String verifyBy;

    @Column(name = "verify_yn")
    private String verifyYn;

    @Column(name = "ent_user")
    private String entUser;

    @Column(name = "ent_date")
    private OffsetDateTime entDate;

    @Column(name = "rep_gen")
    private Integer repGen;

    @Column(name = "reportdate")
    private OffsetDateTime reportDate;

    @Column(name = "entry_machine")
    private String entryMachine;

    @Column(name = "verify_machine")
    private String verifyMachine;

    @Column(name = "pname")
    private String pname;

    @Column(name = "age")
    private String age;

    @Column(name = "psex")
    private String psex;

    @Column(name = "patient_id")
    private BigDecimal patientId;

    @Column(name = "requi_id")
    private BigDecimal requiId;

    @Column(name = "requi_year")
    private Integer requiYear;

    @Column(name = "sample_collection_datetime")
    private OffsetDateTime sampleCollectionDatetime;

    @Column(name = "unit_name")
    private String unitName;

    @Column(name = "unit_incharge")
    private String unitIncharge;

    @Column(name = "department")
    private String department;

    @Column(name = "reg_date")
    private OffsetDateTime regDate;

    @Column(name = "p_address")
    private String pAddress;

    @Column(name = "lab_name")
    private String labName;

    @Column(name = "verification_comment")
    private String verificationComment;

    @Column(name = "report_print_yn")
    private String reportPrintYn;

    @Column(name = "verify_date")
    private OffsetDateTime verifyDate;

    @Column(name = "is_descriptive_template")
    private String isDescriptiveTemplate;

    @Column(name = "descriptive_contents")
    private String descriptiveContents;

    @Column(name = "psex_id")
    private Integer psexId;

    @Column(name = "daily_sampleno")
    private Integer dailySampleNo;

    @Column(name = "daily_sampleno_str")
    private String dailySampleNoStr;

    @Column(name = "ispackage")
    private Integer isPackage;

    @Column(name = "package_test_id")
    private Integer packageTestId;

    @Column(name = "package_sub_test_id")
    private Integer packageSubTestId;

    @Column(name = "ismicrobiology")
    private String isMicrobiology;

    @Column(name = "collection_centre_id")
    private Short collectionCentreId;

    @Column(name = "lab_centre_id")
    private Integer labCentreId;

    @Column(name = "lab_reference_no")
    private String labReferenceNo;

    @Column(name = "p_file_position")
    private String pFilePosition;

    @Column(name = "micro_bio_temp_type")
    private Integer microBioTempType;

    @Column(name = "sample_received_time")
    private OffsetDateTime sampleReceivedTime;

    @Column(name = "sample_received_by")
    private Integer sampleReceivedBy;

    @Column(name = "sample_received_by_name")
    private String sampleReceivedByName;

    @Column(name = "display_col_name_micro_bio_type2")
    private String displayColNameMicroBioType2;

    @Column(name = "display_antibiotics_name_micro_bio_type2")
    private String displayAntibioticsNameMicroBioType2;

    @Column(name = "level1_doct_comment")
    private String level1DoctComment;

    @Column(name = "level1_doct_id")
    private Integer level1DoctId;

    @Column(name = "level2_doct_comment")
    private String level2DoctComment;

    @Column(name = "level2_doct_id")
    private Integer level2DoctId;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "final_verify_yn")
    private String finalVerifyYn;

    @Column(name = "final_verify_by")
    private String finalVerifyBy;

    @Column(name = "final_verify_machine")
    private String finalVerifyMachine;

    @Column(name = "final_verify_date_time")
    private OffsetDateTime finalVerifyDateTime;

    @Column(name = "ward_id")
    private Integer wardId;

    @Column(name = "ward_name")
    private String wardName;

    @Column(name = "bed_no")
    private String bedNo;

    @Column(name = "ipd_admission_id")
    private BigDecimal ipdAdmissionId;

    @Column(name = "sample_recei_to_lab")
    private OffsetDateTime sampleReceiToLab;

    @Column(name = "sample_recei_to_lab_yn")
    private String sampleReceiToLabYn;

    @Column(name = "process_step_id")
    private Integer processStepId;

    @Column(name = "requi_date")
    private OffsetDateTime requiDate;

    @Column(name = "order_by")
    private Integer orderBy;

    @Column(name = "order_by_name")
    private String orderByName;

    @Column(name = "display_order")
    private Integer displayOrder;

    @Column(name = "analyte_str")
    private String analyteStr;

    @Column(name = "method_str")
    private String methodStr;

    @Column(name = "sample_comment")
    private String sampleComment;

    @Column(name = "requi_comments")
    private String requiComments;

    @Column(name = "priority")
    private String priority;

    @Column(name = "is_edit")
    private Integer isEdit;

    @Column(name = "no_growth_found")
    private Integer noGrowthFound;

    @Column(name = "annalyzer_ip_address")
    private String annalyzerIpAddress;

    @Column(name = "mrd_no")
    private BigDecimal mrdNo;

    @Column(name = "p_contactdetails")
    private String pContactDetails;

    @Column(name = "verify_doctor")
    private String verifyDoctor;

    @Column(name = "verify_doctor_emp_id")
    private Integer verifyDoctorEmpId;

    @Column(name = "receipt_no")
    private BigDecimal receiptNo;

    @Column(name = "receipt_year")
    private Integer receiptYear;

    @Column(name = "dept_id")
    private Integer deptId;

    @Column(name = "obs_indicator")
    private String obsIndicator;

    @Column(name = "is_confidential")
    private String isConfidential;

    @Column(name = "is_display_patient_portal")
    private Integer isDisplayPatientPortal;

    @Column(name = "review_require")
    private Integer reviewRequire;

    @Column(name = "review_done")
    private Integer reviewDone;

    @Column(name = "review_by")
    private Integer reviewBy;

    @Column(name = "review_form")
    private String reviewForm;

    @Column(name = "review_date_time")
    private OffsetDateTime reviewDateTime;

    @Column(name = "p_visit_no")
    private Integer pVisitNo;

    @Column(name = "specimen_site")
    private String specimenSite;

    @Column(name = "srf_id")
    private String srfId;

    @Column(name = "sample_collection_by")
    private String sampleCollectionBy;

    @Column(name = "sample_collection_by_name")
    private String sampleCollectionByName;

    @Column(name = "reference_range_to_display")
    private String referenceRangeToDisplay;

    @Column(name = "national_health_id_no")
    private String nationalHealthIdNo;

    @Column(name = "national_health_id")
    private String nationalHealthId;
	
	

	
    
    

	public LabObservationEntryMainId getId() {
		return id;
	}

	public void setId(LabObservationEntryMainId id) {
		this.id = id;
	}

	public String getTemplateUsed() {
		return templateUsed;
	}

	public void setTemplateUsed(String templateUsed) {
		this.templateUsed = templateUsed;
	}

	public String getTemplateCaption() {
		return templateCaption;
	}

	public void setTemplateCaption(String templateCaption) {
		this.templateCaption = templateCaption;
	}

	public Long getTemplateSlNo() {
		return templateSlNo;
	}

	public void setTemplateSlNo(Long templateSlNo) {
		this.templateSlNo = templateSlNo;
	}

	public String getSubtestResult() {
		return subtestResult;
	}

	public void setSubtestResult(String subtestResult) {
		this.subtestResult = subtestResult;
	}

	public String getSubtestResultUnit() {
		return subtestResultUnit;
	}

	public void setSubtestResultUnit(String subtestResultUnit) {
		this.subtestResultUnit = subtestResultUnit;
	}

	public BigDecimal getNormalLowerRange() {
		return normalLowerRange;
	}

	public void setNormalLowerRange(BigDecimal normalLowerRange) {
		this.normalLowerRange = normalLowerRange;
	}

	public BigDecimal getNormalUpperRange() {
		return normalUpperRange;
	}

	public void setNormalUpperRange(BigDecimal normalUpperRange) {
		this.normalUpperRange = normalUpperRange;
	}

	public String getVerifyBy() {
		return verifyBy;
	}

	public void setVerifyBy(String verifyBy) {
		this.verifyBy = verifyBy;
	}

	public String getVerifyYn() {
		return verifyYn;
	}

	public void setVerifyYn(String verifyYn) {
		this.verifyYn = verifyYn;
	}

	public String getEntUser() {
		return entUser;
	}

	public void setEntUser(String entUser) {
		this.entUser = entUser;
	}

	public OffsetDateTime getEntDate() {
		return entDate;
	}

	public void setEntDate(OffsetDateTime entDate) {
		this.entDate = entDate;
	}

	public Integer getRepGen() {
		return repGen;
	}

	public void setRepGen(Integer repGen) {
		this.repGen = repGen;
	}

	public OffsetDateTime getReportDate() {
		return reportDate;
	}

	public void setReportDate(OffsetDateTime reportDate) {
		this.reportDate = reportDate;
	}

	public String getEntryMachine() {
		return entryMachine;
	}

	public void setEntryMachine(String entryMachine) {
		this.entryMachine = entryMachine;
	}

	public String getVerifyMachine() {
		return verifyMachine;
	}

	public void setVerifyMachine(String verifyMachine) {
		this.verifyMachine = verifyMachine;
	}

	public String getPname() {
		return pname;
	}

	public LabObservationEntryMain(LabObservationEntryMainId id, BigDecimal reportId, Integer reportYear,
			Integer testId, Integer subTestId, String testName, String subTestName, BigDecimal sampleNo,
			Integer sampleYear, Integer sampleTypeId, String sampleTypeDesc, Integer labId,
			OffsetDateTime examinationDate, String regNo, String templateUsed, String templateCaption,
			Long templateSlNo, String subtestResult, String subtestResultUnit, BigDecimal normalLowerRange,
			BigDecimal normalUpperRange, String verifyBy, String verifyYn, String entUser, OffsetDateTime entDate,
			Integer repGen, OffsetDateTime reportDate, String entryMachine, String verifyMachine, String pname,
			String age, String psex, BigDecimal patientId, BigDecimal requiId, Integer requiYear,
			OffsetDateTime sampleCollectionDatetime, String unitName, String unitIncharge, String department,
			OffsetDateTime regDate, String pAddress, String labName, String verificationComment, String reportPrintYn,
			OffsetDateTime verifyDate, String isDescriptiveTemplate, String descriptiveContents, Integer psexId,
			Integer dailySampleNo, String dailySampleNoStr, Integer isPackage, Integer packageTestId,
			Integer packageSubTestId, String isMicrobiology, Short collectionCentreId, Integer labCentreId,
			String labReferenceNo, String pFilePosition, Integer microBioTempType, OffsetDateTime sampleReceivedTime,
			Integer sampleReceivedBy, String sampleReceivedByName, String displayColNameMicroBioType2,
			String displayAntibioticsNameMicroBioType2, String level1DoctComment, Integer level1DoctId,
			String level2DoctComment, Integer level2DoctId, String remarks, String finalVerifyYn, String finalVerifyBy,
			String finalVerifyMachine, OffsetDateTime finalVerifyDateTime, Integer wardId, String wardName,
			String bedNo, BigDecimal ipdAdmissionId, OffsetDateTime sampleReceiToLab, String sampleReceiToLabYn,
			Integer processStepId, OffsetDateTime requiDate, Integer orderBy, String orderByName, Integer displayOrder,
			String analyteStr, String methodStr, String sampleComment, String requiComments, String priority,
			Integer isEdit, Integer noGrowthFound, String annalyzerIpAddress, BigDecimal mrdNo, String pContactDetails,
			String verifyDoctor, Integer verifyDoctorEmpId, BigDecimal receiptNo, Integer receiptYear, Integer deptId,
			String obsIndicator, String isConfidential, Integer isDisplayPatientPortal, Integer reviewRequire,
			Integer reviewDone, Integer reviewBy, String reviewForm, OffsetDateTime reviewDateTime, Integer pVisitNo,
			String specimenSite, String srfId, String sampleCollectionBy, String sampleCollectionByName,
			String referenceRangeToDisplay, String nationalHealthIdNo, String nationalHealthId) {
		super();
		this.id = id;
		this.reportId = reportId;
		this.reportYear = reportYear;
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
		this.templateUsed = templateUsed;
		this.templateCaption = templateCaption;
		this.templateSlNo = templateSlNo;
		this.subtestResult = subtestResult;
		this.subtestResultUnit = subtestResultUnit;
		this.normalLowerRange = normalLowerRange;
		this.normalUpperRange = normalUpperRange;
		this.verifyBy = verifyBy;
		this.verifyYn = verifyYn;
		this.entUser = entUser;
		this.entDate = entDate;
		this.repGen = repGen;
		this.reportDate = reportDate;
		this.entryMachine = entryMachine;
		this.verifyMachine = verifyMachine;
		this.pname = pname;
		this.age = age;
		this.psex = psex;
		this.patientId = patientId;
		this.requiId = requiId;
		this.requiYear = requiYear;
		this.sampleCollectionDatetime = sampleCollectionDatetime;
		this.unitName = unitName;
		this.unitIncharge = unitIncharge;
		this.department = department;
		this.regDate = regDate;
		this.pAddress = pAddress;
		this.labName = labName;
		this.verificationComment = verificationComment;
		this.reportPrintYn = reportPrintYn;
		this.verifyDate = verifyDate;
		this.isDescriptiveTemplate = isDescriptiveTemplate;
		this.descriptiveContents = descriptiveContents;
		this.psexId = psexId;
		this.dailySampleNo = dailySampleNo;
		this.dailySampleNoStr = dailySampleNoStr;
		this.isPackage = isPackage;
		this.packageTestId = packageTestId;
		this.packageSubTestId = packageSubTestId;
		this.isMicrobiology = isMicrobiology;
		this.collectionCentreId = collectionCentreId;
		this.labCentreId = labCentreId;
		this.labReferenceNo = labReferenceNo;
		this.pFilePosition = pFilePosition;
		this.microBioTempType = microBioTempType;
		this.sampleReceivedTime = sampleReceivedTime;
		this.sampleReceivedBy = sampleReceivedBy;
		this.sampleReceivedByName = sampleReceivedByName;
		this.displayColNameMicroBioType2 = displayColNameMicroBioType2;
		this.displayAntibioticsNameMicroBioType2 = displayAntibioticsNameMicroBioType2;
		this.level1DoctComment = level1DoctComment;
		this.level1DoctId = level1DoctId;
		this.level2DoctComment = level2DoctComment;
		this.level2DoctId = level2DoctId;
		this.remarks = remarks;
		this.finalVerifyYn = finalVerifyYn;
		this.finalVerifyBy = finalVerifyBy;
		this.finalVerifyMachine = finalVerifyMachine;
		this.finalVerifyDateTime = finalVerifyDateTime;
		this.wardId = wardId;
		this.wardName = wardName;
		this.bedNo = bedNo;
		this.ipdAdmissionId = ipdAdmissionId;
		this.sampleReceiToLab = sampleReceiToLab;
		this.sampleReceiToLabYn = sampleReceiToLabYn;
		this.processStepId = processStepId;
		this.requiDate = requiDate;
		this.orderBy = orderBy;
		this.orderByName = orderByName;
		this.displayOrder = displayOrder;
		this.analyteStr = analyteStr;
		this.methodStr = methodStr;
		this.sampleComment = sampleComment;
		this.requiComments = requiComments;
		this.priority = priority;
		this.isEdit = isEdit;
		this.noGrowthFound = noGrowthFound;
		this.annalyzerIpAddress = annalyzerIpAddress;
		this.mrdNo = mrdNo;
		this.pContactDetails = pContactDetails;
		this.verifyDoctor = verifyDoctor;
		this.verifyDoctorEmpId = verifyDoctorEmpId;
		this.receiptNo = receiptNo;
		this.receiptYear = receiptYear;
		this.deptId = deptId;
		this.obsIndicator = obsIndicator;
		this.isConfidential = isConfidential;
		this.isDisplayPatientPortal = isDisplayPatientPortal;
		this.reviewRequire = reviewRequire;
		this.reviewDone = reviewDone;
		this.reviewBy = reviewBy;
		this.reviewForm = reviewForm;
		this.reviewDateTime = reviewDateTime;
		this.pVisitNo = pVisitNo;
		this.specimenSite = specimenSite;
		this.srfId = srfId;
		this.sampleCollectionBy = sampleCollectionBy;
		this.sampleCollectionByName = sampleCollectionByName;
		this.referenceRangeToDisplay = referenceRangeToDisplay;
		this.nationalHealthIdNo = nationalHealthIdNo;
		this.nationalHealthId = nationalHealthId;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public String getPsex() {
		return psex;
	}

	public void setPsex(String psex) {
		this.psex = psex;
	}

	public BigDecimal getPatientId() {
		return patientId;
	}

	public void setPatientId(BigDecimal patientId) {
		this.patientId = patientId;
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

	public OffsetDateTime getSampleCollectionDatetime() {
		return sampleCollectionDatetime;
	}

	public void setSampleCollectionDatetime(OffsetDateTime sampleCollectionDatetime) {
		this.sampleCollectionDatetime = sampleCollectionDatetime;
	}

	public String getUnitName() {
		return unitName;
	}

	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}

	public String getUnitIncharge() {
		return unitIncharge;
	}

	public void setUnitIncharge(String unitIncharge) {
		this.unitIncharge = unitIncharge;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public OffsetDateTime getRegDate() {
		return regDate;
	}

	public void setRegDate(OffsetDateTime regDate) {
		this.regDate = regDate;
	}

	public String getpAddress() {
		return pAddress;
	}

	public void setpAddress(String pAddress) {
		this.pAddress = pAddress;
	}

	public String getLabName() {
		return labName;
	}

	public void setLabName(String labName) {
		this.labName = labName;
	}

	public String getVerificationComment() {
		return verificationComment;
	}

	public void setVerificationComment(String verificationComment) {
		this.verificationComment = verificationComment;
	}

	public String getReportPrintYn() {
		return reportPrintYn;
	}

	public void setReportPrintYn(String reportPrintYn) {
		this.reportPrintYn = reportPrintYn;
	}

	public OffsetDateTime getVerifyDate() {
		return verifyDate;
	}

	public void setVerifyDate(OffsetDateTime verifyDate) {
		this.verifyDate = verifyDate;
	}

	public String getIsDescriptiveTemplate() {
		return isDescriptiveTemplate;
	}

	public void setIsDescriptiveTemplate(String isDescriptiveTemplate) {
		this.isDescriptiveTemplate = isDescriptiveTemplate;
	}

	public String getDescriptiveContents() {
		return descriptiveContents;
	}

	public void setDescriptiveContents(String descriptiveContents) {
		this.descriptiveContents = descriptiveContents;
	}

	public Integer getPsexId() {
		return psexId;
	}

	public void setPsexId(Integer psexId) {
		this.psexId = psexId;
	}

	public Integer getDailySampleNo() {
		return dailySampleNo;
	}

	public void setDailySampleNo(Integer dailySampleNo) {
		this.dailySampleNo = dailySampleNo;
	}

	public String getDailySampleNoStr() {
		return dailySampleNoStr;
	}

	public void setDailySampleNoStr(String dailySampleNoStr) {
		this.dailySampleNoStr = dailySampleNoStr;
	}

	public Integer getIsPackage() {
		return isPackage;
	}

	public void setIsPackage(Integer isPackage) {
		this.isPackage = isPackage;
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

	public String getIsMicrobiology() {
		return isMicrobiology;
	}

	public void setIsMicrobiology(String isMicrobiology) {
		this.isMicrobiology = isMicrobiology;
	}

	public Short getCollectionCentreId() {
		return collectionCentreId;
	}

	public void setCollectionCentreId(Short collectionCentreId) {
		this.collectionCentreId = collectionCentreId;
	}

	public Integer getLabCentreId() {
		return labCentreId;
	}

	public void setLabCentreId(Integer labCentreId) {
		this.labCentreId = labCentreId;
	}

	public String getLabReferenceNo() {
		return labReferenceNo;
	}

	public void setLabReferenceNo(String labReferenceNo) {
		this.labReferenceNo = labReferenceNo;
	}

	public String getpFilePosition() {
		return pFilePosition;
	}

	public void setpFilePosition(String pFilePosition) {
		this.pFilePosition = pFilePosition;
	}

	public Integer getMicroBioTempType() {
		return microBioTempType;
	}

	public void setMicroBioTempType(Integer microBioTempType) {
		this.microBioTempType = microBioTempType;
	}

	public OffsetDateTime getSampleReceivedTime() {
		return sampleReceivedTime;
	}

	public void setSampleReceivedTime(OffsetDateTime sampleReceivedTime) {
		this.sampleReceivedTime = sampleReceivedTime;
	}

	public Integer getSampleReceivedBy() {
		return sampleReceivedBy;
	}

	public void setSampleReceivedBy(Integer sampleReceivedBy) {
		this.sampleReceivedBy = sampleReceivedBy;
	}

	public String getSampleReceivedByName() {
		return sampleReceivedByName;
	}

	public void setSampleReceivedByName(String sampleReceivedByName) {
		this.sampleReceivedByName = sampleReceivedByName;
	}

	public String getDisplayColNameMicroBioType2() {
		return displayColNameMicroBioType2;
	}

	public void setDisplayColNameMicroBioType2(String displayColNameMicroBioType2) {
		this.displayColNameMicroBioType2 = displayColNameMicroBioType2;
	}

	public String getDisplayAntibioticsNameMicroBioType2() {
		return displayAntibioticsNameMicroBioType2;
	}

	public void setDisplayAntibioticsNameMicroBioType2(String displayAntibioticsNameMicroBioType2) {
		this.displayAntibioticsNameMicroBioType2 = displayAntibioticsNameMicroBioType2;
	}

	public String getLevel1DoctComment() {
		return level1DoctComment;
	}

	public void setLevel1DoctComment(String level1DoctComment) {
		this.level1DoctComment = level1DoctComment;
	}

	public Integer getLevel1DoctId() {
		return level1DoctId;
	}

	public void setLevel1DoctId(Integer level1DoctId) {
		this.level1DoctId = level1DoctId;
	}

	public String getLevel2DoctComment() {
		return level2DoctComment;
	}

	public void setLevel2DoctComment(String level2DoctComment) {
		this.level2DoctComment = level2DoctComment;
	}

	public Integer getLevel2DoctId() {
		return level2DoctId;
	}

	public void setLevel2DoctId(Integer level2DoctId) {
		this.level2DoctId = level2DoctId;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getFinalVerifyYn() {
		return finalVerifyYn;
	}

	public void setFinalVerifyYn(String finalVerifyYn) {
		this.finalVerifyYn = finalVerifyYn;
	}

	public String getFinalVerifyBy() {
		return finalVerifyBy;
	}

	public void setFinalVerifyBy(String finalVerifyBy) {
		this.finalVerifyBy = finalVerifyBy;
	}

	public String getFinalVerifyMachine() {
		return finalVerifyMachine;
	}

	public void setFinalVerifyMachine(String finalVerifyMachine) {
		this.finalVerifyMachine = finalVerifyMachine;
	}

	public OffsetDateTime getFinalVerifyDateTime() {
		return finalVerifyDateTime;
	}

	public void setFinalVerifyDateTime(OffsetDateTime finalVerifyDateTime) {
		this.finalVerifyDateTime = finalVerifyDateTime;
	}

	public Integer getWardId() {
		return wardId;
	}

	public void setWardId(Integer wardId) {
		this.wardId = wardId;
	}

	public String getWardName() {
		return wardName;
	}

	public void setWardName(String wardName) {
		this.wardName = wardName;
	}

	public String getBedNo() {
		return bedNo;
	}

	public void setBedNo(String bedNo) {
		this.bedNo = bedNo;
	}

	public BigDecimal getIpdAdmissionId() {
		return ipdAdmissionId;
	}

	public void setIpdAdmissionId(BigDecimal ipdAdmissionId) {
		this.ipdAdmissionId = ipdAdmissionId;
	}

	public OffsetDateTime getSampleReceiToLab() {
		return sampleReceiToLab;
	}

	public void setSampleReceiToLab(OffsetDateTime sampleReceiToLab) {
		this.sampleReceiToLab = sampleReceiToLab;
	}

	public String getSampleReceiToLabYn() {
		return sampleReceiToLabYn;
	}

	public void setSampleReceiToLabYn(String sampleReceiToLabYn) {
		this.sampleReceiToLabYn = sampleReceiToLabYn;
	}

	public Integer getProcessStepId() {
		return processStepId;
	}

	public void setProcessStepId(Integer processStepId) {
		this.processStepId = processStepId;
	}

	public OffsetDateTime getRequiDate() {
		return requiDate;
	}

	public void setRequiDate(OffsetDateTime requiDate) {
		this.requiDate = requiDate;
	}

	public Integer getOrderBy() {
		return orderBy;
	}

	public void setOrderBy(Integer orderBy) {
		this.orderBy = orderBy;
	}

	public String getOrderByName() {
		return orderByName;
	}

	public void setOrderByName(String orderByName) {
		this.orderByName = orderByName;
	}

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	public String getAnalyteStr() {
		return analyteStr;
	}

	public void setAnalyteStr(String analyteStr) {
		this.analyteStr = analyteStr;
	}

	public String getMethodStr() {
		return methodStr;
	}

	public void setMethodStr(String methodStr) {
		this.methodStr = methodStr;
	}

	public String getSampleComment() {
		return sampleComment;
	}

	public void setSampleComment(String sampleComment) {
		this.sampleComment = sampleComment;
	}

	public String getRequiComments() {
		return requiComments;
	}

	public void setRequiComments(String requiComments) {
		this.requiComments = requiComments;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public Integer getIsEdit() {
		return isEdit;
	}

	public void setIsEdit(Integer isEdit) {
		this.isEdit = isEdit;
	}

	public Integer getNoGrowthFound() {
		return noGrowthFound;
	}

	public void setNoGrowthFound(Integer noGrowthFound) {
		this.noGrowthFound = noGrowthFound;
	}

	public String getAnnalyzerIpAddress() {
		return annalyzerIpAddress;
	}

	public void setAnnalyzerIpAddress(String annalyzerIpAddress) {
		this.annalyzerIpAddress = annalyzerIpAddress;
	}

	public BigDecimal getMrdNo() {
		return mrdNo;
	}

	public void setMrdNo(BigDecimal mrdNo) {
		this.mrdNo = mrdNo;
	}

	public String getpContactDetails() {
		return pContactDetails;
	}

	public void setpContactDetails(String pContactDetails) {
		this.pContactDetails = pContactDetails;
	}

	public String getVerifyDoctor() {
		return verifyDoctor;
	}

	public void setVerifyDoctor(String verifyDoctor) {
		this.verifyDoctor = verifyDoctor;
	}

	public Integer getVerifyDoctorEmpId() {
		return verifyDoctorEmpId;
	}

	public void setVerifyDoctorEmpId(Integer verifyDoctorEmpId) {
		this.verifyDoctorEmpId = verifyDoctorEmpId;
	}

	public BigDecimal getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(BigDecimal receiptNo) {
		this.receiptNo = receiptNo;
	}

	public Integer getReceiptYear() {
		return receiptYear;
	}

	public void setReceiptYear(Integer receiptYear) {
		this.receiptYear = receiptYear;
	}

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public String getObsIndicator() {
		return obsIndicator;
	}

	public void setObsIndicator(String obsIndicator) {
		this.obsIndicator = obsIndicator;
	}

	public String getIsConfidential() {
		return isConfidential;
	}

	public void setIsConfidential(String isConfidential) {
		this.isConfidential = isConfidential;
	}

	public Integer getIsDisplayPatientPortal() {
		return isDisplayPatientPortal;
	}

	public void setIsDisplayPatientPortal(Integer isDisplayPatientPortal) {
		this.isDisplayPatientPortal = isDisplayPatientPortal;
	}

	public Integer getReviewRequire() {
		return reviewRequire;
	}

	public void setReviewRequire(Integer reviewRequire) {
		this.reviewRequire = reviewRequire;
	}

	public Integer getReviewDone() {
		return reviewDone;
	}

	public void setReviewDone(Integer reviewDone) {
		this.reviewDone = reviewDone;
	}

	public Integer getReviewBy() {
		return reviewBy;
	}

	public void setReviewBy(Integer reviewBy) {
		this.reviewBy = reviewBy;
	}

	public String getReviewForm() {
		return reviewForm;
	}

	public void setReviewForm(String reviewForm) {
		this.reviewForm = reviewForm;
	}

	public OffsetDateTime getReviewDateTime() {
		return reviewDateTime;
	}

	public void setReviewDateTime(OffsetDateTime reviewDateTime) {
		this.reviewDateTime = reviewDateTime;
	}

	public Integer getpVisitNo() {
		return pVisitNo;
	}

	public void setpVisitNo(Integer pVisitNo) {
		this.pVisitNo = pVisitNo;
	}

	public String getSpecimenSite() {
		return specimenSite;
	}

	public void setSpecimenSite(String specimenSite) {
		this.specimenSite = specimenSite;
	}

	public String getSrfId() {
		return srfId;
	}

	public void setSrfId(String srfId) {
		this.srfId = srfId;
	}

	public String getSampleCollectionBy() {
		return sampleCollectionBy;
	}

	public void setSampleCollectionBy(String sampleCollectionBy) {
		this.sampleCollectionBy = sampleCollectionBy;
	}

	public String getSampleCollectionByName() {
		return sampleCollectionByName;
	}

	public void setSampleCollectionByName(String sampleCollectionByName) {
		this.sampleCollectionByName = sampleCollectionByName;
	}

	public String getReferenceRangeToDisplay() {
		return referenceRangeToDisplay;
	}

	public void setReferenceRangeToDisplay(String referenceRangeToDisplay) {
		this.referenceRangeToDisplay = referenceRangeToDisplay;
	}

	public String getNationalHealthIdNo() {
		return nationalHealthIdNo;
	}

	public void setNationalHealthIdNo(String nationalHealthIdNo) {
		this.nationalHealthIdNo = nationalHealthIdNo;
	}

	public String getNationalHealthId() {
		return nationalHealthId;
	}

	public void setNationalHealthId(String nationalHealthId) {
		this.nationalHealthId = nationalHealthId;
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

	

	public LabObservationEntryMain() {
		super();
		
	}
	
	
}
