package com.EhospitalApp.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import jakarta.persistence.*;

@Entity
@Table(name = "ipd_patient_admission_detail", schema = "public")
@IdClass(IpdPatientAdmissionDetailPK.class)
public class IpdPatientAdmissionDetail implements Serializable{
	
	

    @Id
    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Id
    @Column(name = "ipd_admission_id")
    private BigDecimal ipdAdmissionId;

    @Id
    @Column(name = "reg_no", length = 50)
    private String regNo;

    @Column(name = "referring_dept_id")
    private Integer referringDeptId;

    @Column(name = "disease", length = 200)
    private String disease;

    @Column(name = "admission_date")
    private LocalDateTime admissionDate;

    @Column(name = "admission_time")
    private LocalTime admissionTime;

    @Column(name = "release_date")
    private LocalDateTime releaseDate;

    @Column(name = "release_cause", length = 1)
    private String releaseCause;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "entrytime")
    private LocalDateTime entryTime;

    @Column(name = "policecase", length = 1)
    private String policeCase;

    @Column(name = "unknown_patient", length = 1)
    private String unknownPatient;

    @Column(name = "mrd")
    private BigDecimal mrd;

    @Column(name = "admission_year")
    private Integer admissionYear;

    @Column(name = "tentative_releasedate")
    private LocalDateTime tentativeReleaseDate;

    @Column(name = "case_sent_to_mrd", length = 1)
    private String caseSentToMrd;

    @Column(name = "adm_dept_id")
    private Integer admDeptId;

    @Column(name = "adm_unit_id")
    private Integer admUnitId;

    @Column(name = "adm_ward_id")
    private Integer admWardId;

    @Column(name = "bill_receipt_no", length = 50)
    private String billReceiptNo;

    @Column(name = "bill_receipt_amount", precision = 10, scale = 0)
    private BigDecimal billReceiptAmount;

    @Column(name = "duration_of_stay", length = 100)
    private String durationOfStay;

    @Column(name = "is_mlc", length = 2)
    private String isMlc;

    @Column(name = "counter_id")
    private Integer counterId;

    @Column(name = "admission_type")
    private Integer admissionType;

    @Column(name = "protocol_stat")
    private Integer protocolStat;

    @Column(name = "ipd_admission_id_by_group", length = 20)
    private String ipdAdmissionIdByGroup;

    @Column(name = "is_ivf", length = 1)
    private String isIvf;

    @Column(name = "ivf_det", length = 100)
    private String ivfDet;

    @Column(name = "brought_by")
    private String broughtBy;

    @Column(name = "recommended_by", length = 150)
    private String recommendedBy;

    @Column(name = "isnewbornbaby", length = 1)
    private String isNewbornBaby;

    @Column(name = "mother_cr_no", length = 20)
    private String motherCrNo;

    @Column(name = "no_of_infants")
    private Integer noOfInfants;

    @Column(name = "dob_of_baby")
    private LocalDate dobOfBaby;

    @Column(name = "dob_time_baby", length = 20)
    private String dobTimeBaby;

    @Column(name = "is_deferred", length = 1)
    private String isDeferred;

    @Column(name = "deferred_by", length = 150)
    private String deferredBy;

    @Column(name = "exempted_type", length = 30)
    private String exemptedType;

    @Column(name = "exempted_by", length = 150)
    private String exemptedBy;

    @Column(name = "spcl_bed_no", length = 20)
    private String spclBedNo;

    @Column(name = "diet_type_id")
    private Integer dietTypeId;

    @Column(name = "mtp_no", length = 100)
    private String mtpNo;

    @Column(name = "last_diet_date")
    private LocalDate lastDietDate;

    @Column(name = "diet_det", length = 500)
    private String dietDet;

    @Column(name = "org_admission_date_for_uncheck")
    private LocalDateTime orgAdmissionDateForUncheck;

    @Column(name = "org_release_date_for_uncheck")
    private LocalDateTime orgReleaseDateForUncheck;

    @Column(name = "is_unchecked")
    private Integer isUnchecked;

    @Column(name = "is_cancelled")
    private Integer isCancelled;

    @Column(name = "unchecked_date")
    private LocalDateTime uncheckedDate;

    @Column(name = "unchecked_by")
    private Integer uncheckedBy;

    @Column(name = "unchecked_remark")
    private String uncheckedRemark;

    @Column(name = "unchecked_from")
    private String uncheckedFrom;

    @Column(name = "cancelled_date")
    private LocalDateTime cancelledDate;

    @Column(name = "cancelled_by")
    private Integer cancelledBy;

    @Column(name = "cancelled_from", length = 200)
    private String cancelledFrom;

    @Column(name = "both_address_y_n", length = 2)
    private String bothAddressYN;

    @Column(name = "diet_sub_type_ids")
    private String dietSubTypeIds;

    @Column(name = "diet_sub_type_value")
    private String dietSubTypeValue;

    @Column(name = "diet_category_id")
    private Integer dietCategoryId;

    @Column(name = "diet_category_descr", length = 500)
    private String dietCategoryDescr;

    @Column(name = "hl7_update")
    private Integer hl7Update;

    @Column(name = "discharge_status", length = 2)
    private String dischargeStatus;

    @Column(name = "discharge_certificate", length = 1)
    private String dischargeCertificate;

    @Column(name = "diet_remarks")
    private String dietRemarks;

    @Column(name = "diet_time_stamp")
    private LocalDateTime dietTimeStamp;

    @Column(name = "foreign_patient_id", length = 100)
    private String foreignPatientId;

    @Column(name = "ipd_admission_id_by_group_old", length = 20)
    private String ipdAdmissionIdByGroupOld;

    @Column(name = "hbs_flag")
    private Integer hbsFlag;

    @Column(name = "dept_clinic_no", length = 100)
    private String deptClinicNo;

    @Column(name = "recomended_by_id")
    private Integer recomendedById;

    @Column(name = "advance_recipt_no", length = 100)
    private String advanceReciptNo;

    @Column(name = "advance_amount")
    private BigDecimal advanceAmount;

    @Column(name = "concept_id")
    private String conceptId;

    @Column(name = "exempted_by_msso", length = 2)
    private String exemptedByMsso;

    @Column(name = "is_send_to_ehr")
    private Integer isSendToEhr;

    @Column(name = "ipd_treating_doctor_id")
    private Integer ipdTreatingDoctorId;

    @Column(name = "pm_jay_y_n", length = 4)
    private String pmJayYN;

    @Column(name = "pm_jay_no", length = 100)
    private String pmJayNo;

    @Column(name = "scheme_id")
    private Integer schemeId;

    @Column(name = "scheme_name", length = 100)
    private String schemeName;

    @Column(name = "scheme_code", length = 23)
    private String schemeCode;

    @Column(name = "authorization_no", length = 23)
    private String authorizationNo;

    @Column(name = "authorization_days")
    private Integer authorizationDays;

    @Column(name = "authorization_cat")
    private Integer authorizationCat;

    @Column(name = "authorized_amount")
    private Double authorizedAmount;

    @Column(name = "golden_card_no", length = 9)
    private String goldenCardNo;
    
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
        @JoinColumn(name = "hospital_id", referencedColumnName = "hospital_id", insertable = false, updatable = false),
        @JoinColumn(name = "reg_no", referencedColumnName = "reg_no", insertable = false, updatable = false)
    })
    private PatientDetails patientDetail;
    
    
    

	public PatientDetails getPatientDetail() {
		return patientDetail;
	}

	public void setPatientDetail(PatientDetails patientDetail) {
		this.patientDetail = patientDetail;
	}



	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public BigDecimal getIpdAdmissionId() {
		return ipdAdmissionId;
	}

	public void setIpdAdmissionId(BigDecimal ipdAdmissionId) {
		this.ipdAdmissionId = ipdAdmissionId;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public Integer getReferringDeptId() {
		return referringDeptId;
	}

	public void setReferringDeptId(Integer referringDeptId) {
		this.referringDeptId = referringDeptId;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public LocalDateTime getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(LocalDateTime admissionDate) {
		this.admissionDate = admissionDate;
	}

	public LocalTime getAdmissionTime() {
		return admissionTime;
	}

	public void setAdmissionTime(LocalTime admissionTime) {
		this.admissionTime = admissionTime;
	}

	public LocalDateTime getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(LocalDateTime releaseDate) {
		this.releaseDate = releaseDate;
	}

	public String getReleaseCause() {
		return releaseCause;
	}

	public void setReleaseCause(String releaseCause) {
		this.releaseCause = releaseCause;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public LocalDateTime getEntryTime() {
		return entryTime;
	}

	public void setEntryTime(LocalDateTime entryTime) {
		this.entryTime = entryTime;
	}

	public String getPoliceCase() {
		return policeCase;
	}

	public void setPoliceCase(String policeCase) {
		this.policeCase = policeCase;
	}

	public String getUnknownPatient() {
		return unknownPatient;
	}

	public void setUnknownPatient(String unknownPatient) {
		this.unknownPatient = unknownPatient;
	}

	public BigDecimal getMrd() {
		return mrd;
	}

	public void setMrd(BigDecimal mrd) {
		this.mrd = mrd;
	}

	public Integer getAdmissionYear() {
		return admissionYear;
	}

	public void setAdmissionYear(Integer admissionYear) {
		this.admissionYear = admissionYear;
	}

	public LocalDateTime getTentativeReleaseDate() {
		return tentativeReleaseDate;
	}

	public void setTentativeReleaseDate(LocalDateTime tentativeReleaseDate) {
		this.tentativeReleaseDate = tentativeReleaseDate;
	}

	public String getCaseSentToMrd() {
		return caseSentToMrd;
	}

	public void setCaseSentToMrd(String caseSentToMrd) {
		this.caseSentToMrd = caseSentToMrd;
	}

	public Integer getAdmDeptId() {
		return admDeptId;
	}

	public void setAdmDeptId(Integer admDeptId) {
		this.admDeptId = admDeptId;
	}

	public Integer getAdmUnitId() {
		return admUnitId;
	}

	public void setAdmUnitId(Integer admUnitId) {
		this.admUnitId = admUnitId;
	}

	public Integer getAdmWardId() {
		return admWardId;
	}

	public void setAdmWardId(Integer admWardId) {
		this.admWardId = admWardId;
	}

	public String getBillReceiptNo() {
		return billReceiptNo;
	}

	public void setBillReceiptNo(String billReceiptNo) {
		this.billReceiptNo = billReceiptNo;
	}

	public BigDecimal getBillReceiptAmount() {
		return billReceiptAmount;
	}

	public void setBillReceiptAmount(BigDecimal billReceiptAmount) {
		this.billReceiptAmount = billReceiptAmount;
	}

	public String getDurationOfStay() {
		return durationOfStay;
	}

	public void setDurationOfStay(String durationOfStay) {
		this.durationOfStay = durationOfStay;
	}

	public String getIsMlc() {
		return isMlc;
	}

	public void setIsMlc(String isMlc) {
		this.isMlc = isMlc;
	}

	public Integer getCounterId() {
		return counterId;
	}

	public void setCounterId(Integer counterId) {
		this.counterId = counterId;
	}

	public Integer getAdmissionType() {
		return admissionType;
	}

	public void setAdmissionType(Integer admissionType) {
		this.admissionType = admissionType;
	}

	public Integer getProtocolStat() {
		return protocolStat;
	}

	public void setProtocolStat(Integer protocolStat) {
		this.protocolStat = protocolStat;
	}

	public String getIpdAdmissionIdByGroup() {
		return ipdAdmissionIdByGroup;
	}

	public void setIpdAdmissionIdByGroup(String ipdAdmissionIdByGroup) {
		this.ipdAdmissionIdByGroup = ipdAdmissionIdByGroup;
	}

	public String getIsIvf() {
		return isIvf;
	}

	public void setIsIvf(String isIvf) {
		this.isIvf = isIvf;
	}

	public String getIvfDet() {
		return ivfDet;
	}

	public void setIvfDet(String ivfDet) {
		this.ivfDet = ivfDet;
	}

	public String getBroughtBy() {
		return broughtBy;
	}

	public void setBroughtBy(String broughtBy) {
		this.broughtBy = broughtBy;
	}

	public String getRecommendedBy() {
		return recommendedBy;
	}

	public void setRecommendedBy(String recommendedBy) {
		this.recommendedBy = recommendedBy;
	}

	public String getIsNewbornBaby() {
		return isNewbornBaby;
	}

	public void setIsNewbornBaby(String isNewbornBaby) {
		this.isNewbornBaby = isNewbornBaby;
	}

	public String getMotherCrNo() {
		return motherCrNo;
	}

	public void setMotherCrNo(String motherCrNo) {
		this.motherCrNo = motherCrNo;
	}

	public Integer getNoOfInfants() {
		return noOfInfants;
	}

	public void setNoOfInfants(Integer noOfInfants) {
		this.noOfInfants = noOfInfants;
	}

	public LocalDate getDobOfBaby() {
		return dobOfBaby;
	}

	public void setDobOfBaby(LocalDate dobOfBaby) {
		this.dobOfBaby = dobOfBaby;
	}

	public String getDobTimeBaby() {
		return dobTimeBaby;
	}

	public void setDobTimeBaby(String dobTimeBaby) {
		this.dobTimeBaby = dobTimeBaby;
	}

	public String getIsDeferred() {
		return isDeferred;
	}

	public void setIsDeferred(String isDeferred) {
		this.isDeferred = isDeferred;
	}

	public String getDeferredBy() {
		return deferredBy;
	}

	public void setDeferredBy(String deferredBy) {
		this.deferredBy = deferredBy;
	}

	public String getExemptedType() {
		return exemptedType;
	}

	public void setExemptedType(String exemptedType) {
		this.exemptedType = exemptedType;
	}

	public String getExemptedBy() {
		return exemptedBy;
	}

	public void setExemptedBy(String exemptedBy) {
		this.exemptedBy = exemptedBy;
	}

	public String getSpclBedNo() {
		return spclBedNo;
	}

	public void setSpclBedNo(String spclBedNo) {
		this.spclBedNo = spclBedNo;
	}

	public Integer getDietTypeId() {
		return dietTypeId;
	}

	public void setDietTypeId(Integer dietTypeId) {
		this.dietTypeId = dietTypeId;
	}

	public String getMtpNo() {
		return mtpNo;
	}

	public void setMtpNo(String mtpNo) {
		this.mtpNo = mtpNo;
	}

	public LocalDate getLastDietDate() {
		return lastDietDate;
	}

	public void setLastDietDate(LocalDate lastDietDate) {
		this.lastDietDate = lastDietDate;
	}

	public String getDietDet() {
		return dietDet;
	}

	public void setDietDet(String dietDet) {
		this.dietDet = dietDet;
	}

	public LocalDateTime getOrgAdmissionDateForUncheck() {
		return orgAdmissionDateForUncheck;
	}

	public void setOrgAdmissionDateForUncheck(LocalDateTime orgAdmissionDateForUncheck) {
		this.orgAdmissionDateForUncheck = orgAdmissionDateForUncheck;
	}

	public LocalDateTime getOrgReleaseDateForUncheck() {
		return orgReleaseDateForUncheck;
	}

	public void setOrgReleaseDateForUncheck(LocalDateTime orgReleaseDateForUncheck) {
		this.orgReleaseDateForUncheck = orgReleaseDateForUncheck;
	}

	public Integer getIsUnchecked() {
		return isUnchecked;
	}

	public void setIsUnchecked(Integer isUnchecked) {
		this.isUnchecked = isUnchecked;
	}

	public Integer getIsCancelled() {
		return isCancelled;
	}

	public void setIsCancelled(Integer isCancelled) {
		this.isCancelled = isCancelled;
	}

	public LocalDateTime getUncheckedDate() {
		return uncheckedDate;
	}

	public void setUncheckedDate(LocalDateTime uncheckedDate) {
		this.uncheckedDate = uncheckedDate;
	}

	public Integer getUncheckedBy() {
		return uncheckedBy;
	}

	public void setUncheckedBy(Integer uncheckedBy) {
		this.uncheckedBy = uncheckedBy;
	}

	public String getUncheckedRemark() {
		return uncheckedRemark;
	}

	public void setUncheckedRemark(String uncheckedRemark) {
		this.uncheckedRemark = uncheckedRemark;
	}

	public String getUncheckedFrom() {
		return uncheckedFrom;
	}

	public void setUncheckedFrom(String uncheckedFrom) {
		this.uncheckedFrom = uncheckedFrom;
	}

	public LocalDateTime getCancelledDate() {
		return cancelledDate;
	}

	public void setCancelledDate(LocalDateTime cancelledDate) {
		this.cancelledDate = cancelledDate;
	}

	public Integer getCancelledBy() {
		return cancelledBy;
	}

	public void setCancelledBy(Integer cancelledBy) {
		this.cancelledBy = cancelledBy;
	}

	public String getCancelledFrom() {
		return cancelledFrom;
	}

	public void setCancelledFrom(String cancelledFrom) {
		this.cancelledFrom = cancelledFrom;
	}

	public String getBothAddressYN() {
		return bothAddressYN;
	}

	public void setBothAddressYN(String bothAddressYN) {
		this.bothAddressYN = bothAddressYN;
	}

	public String getDietSubTypeIds() {
		return dietSubTypeIds;
	}

	public void setDietSubTypeIds(String dietSubTypeIds) {
		this.dietSubTypeIds = dietSubTypeIds;
	}

	public String getDietSubTypeValue() {
		return dietSubTypeValue;
	}

	public void setDietSubTypeValue(String dietSubTypeValue) {
		this.dietSubTypeValue = dietSubTypeValue;
	}

	public Integer getDietCategoryId() {
		return dietCategoryId;
	}

	public void setDietCategoryId(Integer dietCategoryId) {
		this.dietCategoryId = dietCategoryId;
	}

	public String getDietCategoryDescr() {
		return dietCategoryDescr;
	}

	public void setDietCategoryDescr(String dietCategoryDescr) {
		this.dietCategoryDescr = dietCategoryDescr;
	}

	public Integer getHl7Update() {
		return hl7Update;
	}

	public void setHl7Update(Integer hl7Update) {
		this.hl7Update = hl7Update;
	}

	public String getDischargeStatus() {
		return dischargeStatus;
	}

	public void setDischargeStatus(String dischargeStatus) {
		this.dischargeStatus = dischargeStatus;
	}

	public String getDischargeCertificate() {
		return dischargeCertificate;
	}

	public void setDischargeCertificate(String dischargeCertificate) {
		this.dischargeCertificate = dischargeCertificate;
	}

	public String getDietRemarks() {
		return dietRemarks;
	}

	public void setDietRemarks(String dietRemarks) {
		this.dietRemarks = dietRemarks;
	}

	public LocalDateTime getDietTimeStamp() {
		return dietTimeStamp;
	}

	public void setDietTimeStamp(LocalDateTime dietTimeStamp) {
		this.dietTimeStamp = dietTimeStamp;
	}

	public String getForeignPatientId() {
		return foreignPatientId;
	}

	public void setForeignPatientId(String foreignPatientId) {
		this.foreignPatientId = foreignPatientId;
	}

	public String getIpdAdmissionIdByGroupOld() {
		return ipdAdmissionIdByGroupOld;
	}

	public void setIpdAdmissionIdByGroupOld(String ipdAdmissionIdByGroupOld) {
		this.ipdAdmissionIdByGroupOld = ipdAdmissionIdByGroupOld;
	}

	public Integer getHbsFlag() {
		return hbsFlag;
	}

	public void setHbsFlag(Integer hbsFlag) {
		this.hbsFlag = hbsFlag;
	}

	public String getDeptClinicNo() {
		return deptClinicNo;
	}

	public void setDeptClinicNo(String deptClinicNo) {
		this.deptClinicNo = deptClinicNo;
	}

	public Integer getRecomendedById() {
		return recomendedById;
	}

	public void setRecomendedById(Integer recomendedById) {
		this.recomendedById = recomendedById;
	}

	public String getAdvanceReciptNo() {
		return advanceReciptNo;
	}

	public void setAdvanceReciptNo(String advanceReciptNo) {
		this.advanceReciptNo = advanceReciptNo;
	}

	public BigDecimal getAdvanceAmount() {
		return advanceAmount;
	}

	public void setAdvanceAmount(BigDecimal advanceAmount) {
		this.advanceAmount = advanceAmount;
	}

	public String getConceptId() {
		return conceptId;
	}

	public void setConceptId(String conceptId) {
		this.conceptId = conceptId;
	}

	public String getExemptedByMsso() {
		return exemptedByMsso;
	}

	public void setExemptedByMsso(String exemptedByMsso) {
		this.exemptedByMsso = exemptedByMsso;
	}

	public Integer getIsSendToEhr() {
		return isSendToEhr;
	}

	public void setIsSendToEhr(Integer isSendToEhr) {
		this.isSendToEhr = isSendToEhr;
	}

	public Integer getIpdTreatingDoctorId() {
		return ipdTreatingDoctorId;
	}

	public void setIpdTreatingDoctorId(Integer ipdTreatingDoctorId) {
		this.ipdTreatingDoctorId = ipdTreatingDoctorId;
	}

	public String getPmJayYN() {
		return pmJayYN;
	}

	public void setPmJayYN(String pmJayYN) {
		this.pmJayYN = pmJayYN;
	}

	public String getPmJayNo() {
		return pmJayNo;
	}

	public void setPmJayNo(String pmJayNo) {
		this.pmJayNo = pmJayNo;
	}

	public Integer getSchemeId() {
		return schemeId;
	}

	public void setSchemeId(Integer schemeId) {
		this.schemeId = schemeId;
	}

	public String getSchemeName() {
		return schemeName;
	}

	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
	}

	public String getSchemeCode() {
		return schemeCode;
	}

	public void setSchemeCode(String schemeCode) {
		this.schemeCode = schemeCode;
	}

	public String getAuthorizationNo() {
		return authorizationNo;
	}

	public void setAuthorizationNo(String authorizationNo) {
		this.authorizationNo = authorizationNo;
	}

	public Integer getAuthorizationDays() {
		return authorizationDays;
	}

	public void setAuthorizationDays(Integer authorizationDays) {
		this.authorizationDays = authorizationDays;
	}

	public Integer getAuthorizationCat() {
		return authorizationCat;
	}

	public void setAuthorizationCat(Integer authorizationCat) {
		this.authorizationCat = authorizationCat;
	}

	public Double getAuthorizedAmount() {
		return authorizedAmount;
	}

	public void setAuthorizedAmount(Double authorizedAmount) {
		this.authorizedAmount = authorizedAmount;
	}

	public String getGoldenCardNo() {
		return goldenCardNo;
	}

	public void setGoldenCardNo(String goldenCardNo) {
		this.goldenCardNo = goldenCardNo;
	}
    
    

}
