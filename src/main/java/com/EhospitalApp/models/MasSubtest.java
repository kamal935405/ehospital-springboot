package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.math.BigDecimal;


@Entity
@Table(name = "mas_subtest", schema = "public")
public class MasSubtest {

    @EmbeddedId
    private MasSubtestId id;

    @Column(name = "sub_test_name")
    private String subTestName;

    @Column(name = "extrainfo_yn")
    private String extrainfoYn;

    @Column(name = "sample_yn")
    private String sampleYn;

    @Column(name = "sample_abr")
    private String sampleAbr;

    @Column(name = "paid_yn")
    private Integer paidYn;

    @Column(name = "pac_disp")
    private Integer pacDisp;

    @Column(name = "pac_order")
    private Integer pacOrder;

    @Column(name = "subtest_normal_lower_range")
    private BigDecimal subtestNormalLowerRange;

    @Column(name = "subtest_normal_upper_range")
    private BigDecimal subtestNormalUpperRange;

    @Column(name = "unit")
    private String unit;

    @Column(name = "specimen_id")
    private Integer specimenId;

    @Column(name = "sample_unit_id")
    private Integer sampleUnitId;

    @Column(name = "lab_yn")
    private String labYn;

    @Column(name = "radio_yn")
    private String radioYn;

    @Column(name = "cash_yn")
    private String cashYn;

    @Column(name = "default_hospital_id")
    private Integer defaultHospitalId;

    @Column(name = "surgery_yn")
    private String surgeryYn;

    @Column(name = "icd9_cm")
    private String icd9Cm;

    @Column(name = "is_special_subtest")
    private Integer isSpecialSubtest;

    @Column(name = "ispackage")
    private Integer isPackage;

    @Column(name = "package_test_id")
    private Integer packageTestId;

    @Column(name = "package_sub_test_id")
    private Integer packageSubTestId;

    @Column(name = "is_bloodbank")
    private Integer isBloodbank;

    @Column(name = "abbr")
    private String abbr;

    @Column(name = "default_comment")
    private String defaultComment;

    @Column(name = "is_test_available")
    private String isTestAvailable;

    @Column(name = "is_bloodgroup")
    private Integer isBloodgroup;

    @Column(name = "sample_proc_abbr")
    private String sampleProcAbbr;

    @Column(name = "display_order")
    private Integer displayOrder;

    @Column(name = "grp_id")
    private Integer grpId;

    @Column(name = "suffix")
    private String suffix;

    @Column(name = "basic_rate")
    private Double basicRate;

    @Column(name = "show_qnty")
    private Integer showQnty;

    @Column(name = "show_blood_qty")
    private Integer showBloodQty;

    @Column(name = "comment_type")
    private String commentType;

    @Column(name = "is_bed")
    private String isBed;

    @Column(name = "modality_code")
    private String modalityCode;

    @Column(name = "is_confidential")
    private String isConfidential;

    @Column(name = "snomed_ct_code")
    private String snomedCtCode;

    @Column(name = "snomed_ct_expression")
    private String snomedCtExpression;

    @Column(name = "snomed_ct_description")
    private String snomedCtDescription;

    @Column(name = "is_billing")
    private String isBilling;

    @Column(name = "disclaimer_id")
    private Long disclaimerId;

    @Column(name = "snometct_code")
    private String snometctCode;

    @Column(name = "loinc_code")
    private String loincCode;

    @Column(name = "gst_applicable_amount")
    private Double gstApplicableAmount;

    @Column(name = "service_code")
    private String serviceCode;

    @Column(name = "is_doctor_y_n")
    private Integer isDoctorYN;

    @Column(name = "slots")
    private Integer slots;

	public MasSubtestId getId() {
		return id;
	}

	public void setId(MasSubtestId id) {
		this.id = id;
	}

	public String getSubTestName() {
		return subTestName;
	}

	public void setSubTestName(String subTestName) {
		this.subTestName = subTestName;
	}

	public String getExtrainfoYn() {
		return extrainfoYn;
	}

	public void setExtrainfoYn(String extrainfoYn) {
		this.extrainfoYn = extrainfoYn;
	}

	public String getSampleYn() {
		return sampleYn;
	}

	public void setSampleYn(String sampleYn) {
		this.sampleYn = sampleYn;
	}

	public String getSampleAbr() {
		return sampleAbr;
	}

	public void setSampleAbr(String sampleAbr) {
		this.sampleAbr = sampleAbr;
	}

	public Integer getPaidYn() {
		return paidYn;
	}

	public void setPaidYn(Integer paidYn) {
		this.paidYn = paidYn;
	}

	public Integer getPacDisp() {
		return pacDisp;
	}

	public void setPacDisp(Integer pacDisp) {
		this.pacDisp = pacDisp;
	}

	public Integer getPacOrder() {
		return pacOrder;
	}

	public void setPacOrder(Integer pacOrder) {
		this.pacOrder = pacOrder;
	}

	public BigDecimal getSubtestNormalLowerRange() {
		return subtestNormalLowerRange;
	}

	public void setSubtestNormalLowerRange(BigDecimal subtestNormalLowerRange) {
		this.subtestNormalLowerRange = subtestNormalLowerRange;
	}

	public BigDecimal getSubtestNormalUpperRange() {
		return subtestNormalUpperRange;
	}

	public void setSubtestNormalUpperRange(BigDecimal subtestNormalUpperRange) {
		this.subtestNormalUpperRange = subtestNormalUpperRange;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public Integer getSpecimenId() {
		return specimenId;
	}

	public void setSpecimenId(Integer specimenId) {
		this.specimenId = specimenId;
	}

	public Integer getSampleUnitId() {
		return sampleUnitId;
	}

	public void setSampleUnitId(Integer sampleUnitId) {
		this.sampleUnitId = sampleUnitId;
	}

	public String getLabYn() {
		return labYn;
	}

	public void setLabYn(String labYn) {
		this.labYn = labYn;
	}

	public String getRadioYn() {
		return radioYn;
	}

	public void setRadioYn(String radioYn) {
		this.radioYn = radioYn;
	}

	public String getCashYn() {
		return cashYn;
	}

	public void setCashYn(String cashYn) {
		this.cashYn = cashYn;
	}

	public Integer getDefaultHospitalId() {
		return defaultHospitalId;
	}

	public void setDefaultHospitalId(Integer defaultHospitalId) {
		this.defaultHospitalId = defaultHospitalId;
	}

	public String getSurgeryYn() {
		return surgeryYn;
	}

	public void setSurgeryYn(String surgeryYn) {
		this.surgeryYn = surgeryYn;
	}

	public String getIcd9Cm() {
		return icd9Cm;
	}

	public void setIcd9Cm(String icd9Cm) {
		this.icd9Cm = icd9Cm;
	}

	public Integer getIsSpecialSubtest() {
		return isSpecialSubtest;
	}

	public void setIsSpecialSubtest(Integer isSpecialSubtest) {
		this.isSpecialSubtest = isSpecialSubtest;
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

	public Integer getIsBloodbank() {
		return isBloodbank;
	}

	public void setIsBloodbank(Integer isBloodbank) {
		this.isBloodbank = isBloodbank;
	}

	public String getAbbr() {
		return abbr;
	}

	public void setAbbr(String abbr) {
		this.abbr = abbr;
	}

	public String getDefaultComment() {
		return defaultComment;
	}

	public void setDefaultComment(String defaultComment) {
		this.defaultComment = defaultComment;
	}

	public String getIsTestAvailable() {
		return isTestAvailable;
	}

	public void setIsTestAvailable(String isTestAvailable) {
		this.isTestAvailable = isTestAvailable;
	}

	public Integer getIsBloodgroup() {
		return isBloodgroup;
	}

	public void setIsBloodgroup(Integer isBloodgroup) {
		this.isBloodgroup = isBloodgroup;
	}

	public String getSampleProcAbbr() {
		return sampleProcAbbr;
	}

	public void setSampleProcAbbr(String sampleProcAbbr) {
		this.sampleProcAbbr = sampleProcAbbr;
	}

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	public Integer getGrpId() {
		return grpId;
	}

	public void setGrpId(Integer grpId) {
		this.grpId = grpId;
	}

	public String getSuffix() {
		return suffix;
	}

	public void setSuffix(String suffix) {
		this.suffix = suffix;
	}

	public Double getBasicRate() {
		return basicRate;
	}

	public void setBasicRate(Double basicRate) {
		this.basicRate = basicRate;
	}

	public Integer getShowQnty() {
		return showQnty;
	}

	public void setShowQnty(Integer showQnty) {
		this.showQnty = showQnty;
	}

	public Integer getShowBloodQty() {
		return showBloodQty;
	}

	public void setShowBloodQty(Integer showBloodQty) {
		this.showBloodQty = showBloodQty;
	}

	public String getCommentType() {
		return commentType;
	}

	public void setCommentType(String commentType) {
		this.commentType = commentType;
	}

	public String getIsBed() {
		return isBed;
	}

	public void setIsBed(String isBed) {
		this.isBed = isBed;
	}

	public String getModalityCode() {
		return modalityCode;
	}

	public void setModalityCode(String modalityCode) {
		this.modalityCode = modalityCode;
	}

	public String getIsConfidential() {
		return isConfidential;
	}

	public void setIsConfidential(String isConfidential) {
		this.isConfidential = isConfidential;
	}

	public String getSnomedCtCode() {
		return snomedCtCode;
	}

	public void setSnomedCtCode(String snomedCtCode) {
		this.snomedCtCode = snomedCtCode;
	}

	public String getSnomedCtExpression() {
		return snomedCtExpression;
	}

	public void setSnomedCtExpression(String snomedCtExpression) {
		this.snomedCtExpression = snomedCtExpression;
	}

	public String getSnomedCtDescription() {
		return snomedCtDescription;
	}

	public void setSnomedCtDescription(String snomedCtDescription) {
		this.snomedCtDescription = snomedCtDescription;
	}

	public String getIsBilling() {
		return isBilling;
	}

	public void setIsBilling(String isBilling) {
		this.isBilling = isBilling;
	}

	public Long getDisclaimerId() {
		return disclaimerId;
	}

	public void setDisclaimerId(Long disclaimerId) {
		this.disclaimerId = disclaimerId;
	}

	public String getSnometctCode() {
		return snometctCode;
	}

	public void setSnometctCode(String snometctCode) {
		this.snometctCode = snometctCode;
	}

	public String getLoincCode() {
		return loincCode;
	}

	public void setLoincCode(String loincCode) {
		this.loincCode = loincCode;
	}

	public Double getGstApplicableAmount() {
		return gstApplicableAmount;
	}

	public void setGstApplicableAmount(Double gstApplicableAmount) {
		this.gstApplicableAmount = gstApplicableAmount;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public Integer getIsDoctorYN() {
		return isDoctorYN;
	}

	public void setIsDoctorYN(Integer isDoctorYN) {
		this.isDoctorYN = isDoctorYN;
	}

	public Integer getSlots() {
		return slots;
	}

	public void setSlots(Integer slots) {
		this.slots = slots;
	}

	public MasSubtest(MasSubtestId id, String subTestName, String extrainfoYn, String sampleYn, String sampleAbr,
			Integer paidYn, Integer pacDisp, Integer pacOrder, BigDecimal subtestNormalLowerRange,
			BigDecimal subtestNormalUpperRange, String unit, Integer specimenId, Integer sampleUnitId, String labYn,
			String radioYn, String cashYn, Integer defaultHospitalId, String surgeryYn, String icd9Cm,
			Integer isSpecialSubtest, Integer isPackage, Integer packageTestId, Integer packageSubTestId,
			Integer isBloodbank, String abbr, String defaultComment, String isTestAvailable, Integer isBloodgroup,
			String sampleProcAbbr, Integer displayOrder, Integer grpId, String suffix, Double basicRate,
			Integer showQnty, Integer showBloodQty, String commentType, String isBed, String modalityCode,
			String isConfidential, String snomedCtCode, String snomedCtExpression, String snomedCtDescription,
			String isBilling, Long disclaimerId, String snometctCode, String loincCode, Double gstApplicableAmount,
			String serviceCode, Integer isDoctorYN, Integer slots) {
		super();
		this.id = id;
		this.subTestName = subTestName;
		this.extrainfoYn = extrainfoYn;
		this.sampleYn = sampleYn;
		this.sampleAbr = sampleAbr;
		this.paidYn = paidYn;
		this.pacDisp = pacDisp;
		this.pacOrder = pacOrder;
		this.subtestNormalLowerRange = subtestNormalLowerRange;
		this.subtestNormalUpperRange = subtestNormalUpperRange;
		this.unit = unit;
		this.specimenId = specimenId;
		this.sampleUnitId = sampleUnitId;
		this.labYn = labYn;
		this.radioYn = radioYn;
		this.cashYn = cashYn;
		this.defaultHospitalId = defaultHospitalId;
		this.surgeryYn = surgeryYn;
		this.icd9Cm = icd9Cm;
		this.isSpecialSubtest = isSpecialSubtest;
		this.isPackage = isPackage;
		this.packageTestId = packageTestId;
		this.packageSubTestId = packageSubTestId;
		this.isBloodbank = isBloodbank;
		this.abbr = abbr;
		this.defaultComment = defaultComment;
		this.isTestAvailable = isTestAvailable;
		this.isBloodgroup = isBloodgroup;
		this.sampleProcAbbr = sampleProcAbbr;
		this.displayOrder = displayOrder;
		this.grpId = grpId;
		this.suffix = suffix;
		this.basicRate = basicRate;
		this.showQnty = showQnty;
		this.showBloodQty = showBloodQty;
		this.commentType = commentType;
		this.isBed = isBed;
		this.modalityCode = modalityCode;
		this.isConfidential = isConfidential;
		this.snomedCtCode = snomedCtCode;
		this.snomedCtExpression = snomedCtExpression;
		this.snomedCtDescription = snomedCtDescription;
		this.isBilling = isBilling;
		this.disclaimerId = disclaimerId;
		this.snometctCode = snometctCode;
		this.loincCode = loincCode;
		this.gstApplicableAmount = gstApplicableAmount;
		this.serviceCode = serviceCode;
		this.isDoctorYN = isDoctorYN;
		this.slots = slots;
	}

	public MasSubtest() {
		super();
		
	}
    
    
    
}

