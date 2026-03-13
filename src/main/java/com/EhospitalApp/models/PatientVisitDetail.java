package com.EhospitalApp.models;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "patient_visit_detail")
public class PatientVisitDetail {
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "tran_id", nullable = false)
	    private Long tranId;

	    @Column(name = "reg_no", length = 50, nullable = false)
	    private String regNo;

	    @Column(name = "p_visit_no", nullable = false)
	    private Integer visitNo;

	    @Column(name = "visit_date", nullable = false)
	    private LocalDateTime visitDate;

	    @Column(name = "process_step_id")
	    private Integer processStepId;

	    @Column(name = "dept_id", nullable = false)
	    private Integer deptId;

	    @Column(name = "unit_id")
	    private Integer unitId;

	    @Column(name = "p_age", length = 100)
	    private String age;

	    @Column(name = "p_cat_id")
	    private Integer categoryId;

	    @Column(name = "p_sub_cat_id")
	    private Integer subCategoryId;

	    @Column(name = "p_disease", length = 200)
	    private String disease;

	    @Column(name = "user_id")
	    private Integer userId;

	    @Column(name = "room_id")
	    private Integer roomId;

	    @Column(name = "spl_clinic_id")
	    private Integer specialClinicId;

	    @Column(name = "queue_no")
	    private Integer queueNo;

	    @Column(name = "patient_id", nullable = false, precision = 18, scale = 0)
	    private BigDecimal patientId;

	    @Column(name = "cghscardno", length = 100)
	    private String cghsCardNo;

	    @Column(name = "clinic_id")
	    private Integer clinicId;

	    @Column(name = "daily_opdno")
	    private Integer dailyOpdNo;

	    @Column(name = "shift_id")
	    private Integer shiftId;

	    @Column(name = "temp_old_sw_regno", length = 50)
	    private String tempOldSwRegNo;

	    @Column(name = "opdslipate")
	    private LocalDateTime opdSlipDate;

	    @Column(name = "p_contact_no", length = 25)
	    private String contactNo;

	    @Column(name = "p_email", length = 50)
	    private String email;

	    @Column(name = "p_mobile_no", length = 25)
	    private String mobileNo;

	    @Column(name = "hospital_id", nullable = false)
	    private Integer hospitalId;

	    @Column(name = "is_casualty")
	    private Integer isCasualty;

	    @Column(name = "sports_name", length = 50)
	    private String sportsName;

	    @Column(name = "sports_code")
	    private Integer sportsCode;

	    @Column(name = "dep_context_visit_no")
	    private Integer depContextVisitNo;

	    @Column(name = "occupation_id")
	    private Integer occupationId;

	    @Column(name = "income_monthly_yearly", length = 1)
	    private String incomeMonthlyYearly;

	    @Column(name = "income", precision = 12, scale = 2)
	    private BigDecimal income;

	    @Column(name = "dept_reg_no", precision = 15, scale = 0)
	    private BigDecimal deptRegNo;

	    @Column(name = "is_app", columnDefinition = "integer default 0")
	    private Integer isApp;

	    @Column(name = "counter_id")
	    private Integer counterId;

	    @Column(name = "ent_frm", length = 30)
	    private String entFrm;

	    @Column(name = "fee_collected", columnDefinition = "integer default 0")
	    private Integer feeCollected;

	    @Column(name = "fee_amount", precision = 6, scale = 2)
	    private BigDecimal feeAmount;

	    @Column(name = "bpl_verified_by", length = 50)
	    private String bplVerifiedBy;

	    @Column(name = "jail_details", length = 50)
	    private String jailDetails;

	    @Column(name = "others_details", length = 50)
	    private String othersDetails;

	    @Column(name = "doctor_id", columnDefinition = "integer default 0")
	    private Integer doctorId;

	    @Column(name = "unknown_patient", length = 1)
	    private String unknownPatient;

	    @Column(name = "brought_by", columnDefinition = "text")
	    private String broughtBy;

	    @Column(name = "police_station", length = 50)
	    private String policeStation;

	    @Column(name = "is_ref", length = 3)
	    private String isRef;

	    @Column(name = "appointment_id", precision = 19, scale = 0)
	    private BigDecimal appointmentId;

	    @Column(name = "brought_by_category")
	    private Integer broughtByCategory;

	    @Column(name = "cmo_name", length = 100)
	    private String cmoName;

	    @Column(name = "throu_app", columnDefinition = "integer default 0", nullable = false)
	    private Integer throughApp;

	    @Column(name = "delhi_stay_year")
	    private Integer delhiStayYear;

	    @Column(name = "delhi_stay_months")
	    private Integer delhiStayMonths;

	    @Column(name = "file_status")
	    private Integer fileStatus;

	    @Column(name = "marital_status")
	    private Integer maritalStatus;

	    @Column(name = "card_type", length = 20)
	    private String cardType;

	    @Column(name = "sr_doctor_name", length = 150)
	    private String srDoctorName;

	    @Column(name = "clinic_reg_no", length = 60)
	    private String clinicRegNo;

	    @Column(name = "sr_room_no")
	    private Integer srRoomNo;

	    @Column(name = "assigned_day_id", columnDefinition = "integer default 0")
	    private Integer assignedDayId;

	    @Column(name = "pat_mlc_no", length = 25)
	    private String patMlcNo;

	    @Column(name = "billing_sub_cat_detail", length = 100)
	    private String billingSubCatDetail;

	    @Column(name = "billing_sub_categoty", length = 100)
	    private String billingSubCategory;

	    @Column(name = "display_add_info_desc", length = 300)
	    private String displayAdditionalInfoDesc;

	    @Column(name = "display_unit_incharge", length = 300)
	    private String displayUnitIncharge;

	    @Column(name = "clinic_context_visit_no", columnDefinition = "integer default 0")
	    private Integer clinicContextVisitNo;

	    @Column(name = "daily_clinic_queue_no", columnDefinition = "integer default 0", nullable = false)
	    private Integer dailyClinicQueueNo;

	    @Column(name = "provision_diagnosis", columnDefinition = "text")
	    private String provisionDiagnosis;

	    @Column(name = "is_aborted", columnDefinition = "integer default 0")
	    private Integer isAborted;

	    @Column(name = "ehs_ben_id")
	    private Integer ehsBenId;

	    @Column(name = "is_uploaded_irch", columnDefinition = "integer default 0")
	    private Integer isUploadedIrch;

	    @Column(name = "transaction_id", length = 250)
	    private String transactionId;

	    @Column(name = "transaction_date")
	    private LocalDate transactionDate;

	    @Column(name = "transaction_amount", precision = 19, scale = 2)
	    private BigDecimal transactionAmount;

	    @Column(name = "sr_doc_id", columnDefinition = "integer default 0")
	    private Integer srDocId;

	    @Column(name = "is_paid_remark", length = 150)
	    private String isPaidRemark;

	    @Column(name = "pat_is_redistributed", columnDefinition = "boolean default false")
	    private Boolean isRedistributed;

	    @Column(name = "pat_redistributed_doc_id")
	    private Integer redistributedDocId;

	    @Column(name = "is_ecg_paid", columnDefinition = "integer default 0")
	    private Integer isEcgPaid;

	    @Column(name = "ecg_fee_amount", precision = 6, scale = 2, columnDefinition = "numeric default 0.00")
	    private BigDecimal ecgFeeAmount;

	    @Column(name = "pat_redistributed_dept_unit_clinic_room_doc_id", columnDefinition = "text")
	    private String redistributedDeptUnitClinicRoomDocId;

	    @Column(name = "gk_no", columnDefinition = "text")
	    private String gkNo;

	    @Column(name = "is_send_to_ehr", columnDefinition = "integer default 0")
	    private Integer isSendToEhr;

	    @Column(name = "pvd_snomedct_concept_id", columnDefinition = "text")
	    private String snomedctConceptId;

	    @Column(name = "pvd_snomedct_term_desc", columnDefinition = "text")
	    private String snomedctTermDesc;

	    @Column(name = "last_bill_cat_update_on")
	    private LocalDate lastBillCatUpdateOn;

	    @Column(name = "consultant_time", columnDefinition = "text")
	    private String consultantTime;

	    @Column(name = "mlc_type", length = 1, columnDefinition = "character varying(1) default 'M'")
	    private String mlcType;

	    @Column(name = "queue_status", columnDefinition = "integer default 0")
	    private Integer queueStatus;

	    @Column(name = "queue_no_nfp", length = 10, columnDefinition = "character varying(10) default '0'")
	    private String queueNoNfp;

	    @Column(name = "queue_index", columnDefinition = "integer default 0")
	    private Integer queueIndex;

	    @Column(name = "txt_ehs_no", length = 50)
	    private String txtEhsNo;

	    @Column(name = "app_time_str", length = 25)
	    private String appTimeStr;

	    @Column(name = "app_type")
	    private Integer appType;

	    @Column(name = "national_health_id", length = 50)
	    private String nationalHealthId;

	    @Column(name = "national_health_id_no", length = 50)
	    private String nationalHealthIdNo;

	    @Column(name = "health_id", length = 50)
	    private String healthId;

	    @Column(name = "health_id_no", length = 50)
	    private String healthIdNo;

	    @Column(name = "hl7_update", columnDefinition = "integer default 0")
	    private Integer hl7Update;

	    @Column(name = "cghs_pension", length = 200)
	    private String cghsPension;

	    @Column(name = "cghs_pension_card_validity")
	    private LocalDate cghsPensionCardValidity;

		public Long getTranId() {
			return tranId;
		}

		public void setTranId(Long tranId) {
			this.tranId = tranId;
		}

		public String getRegNo() {
			return regNo;
		}

		public void setRegNo(String regNo) {
			this.regNo = regNo;
		}

		public Integer getVisitNo() {
			return visitNo;
		}

		public void setVisitNo(Integer visitNo) {
			this.visitNo = visitNo;
		}

		public LocalDateTime getVisitDate() {
			return visitDate;
		}

		public void setVisitDate(LocalDateTime visitDate) {
			this.visitDate = visitDate;
		}

		public Integer getProcessStepId() {
			return processStepId;
		}

		public void setProcessStepId(Integer processStepId) {
			this.processStepId = processStepId;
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

		public String getAge() {
			return age;
		}

		public void setAge(String age) {
			this.age = age;
		}

		public Integer getCategoryId() {
			return categoryId;
		}

		public void setCategoryId(Integer categoryId) {
			this.categoryId = categoryId;
		}

		public Integer getSubCategoryId() {
			return subCategoryId;
		}

		public void setSubCategoryId(Integer subCategoryId) {
			this.subCategoryId = subCategoryId;
		}

		public String getDisease() {
			return disease;
		}

		public void setDisease(String disease) {
			this.disease = disease;
		}

		public Integer getUserId() {
			return userId;
		}

		public void setUserId(Integer userId) {
			this.userId = userId;
		}

		public Integer getRoomId() {
			return roomId;
		}

		public void setRoomId(Integer roomId) {
			this.roomId = roomId;
		}

		public Integer getSpecialClinicId() {
			return specialClinicId;
		}

		public void setSpecialClinicId(Integer specialClinicId) {
			this.specialClinicId = specialClinicId;
		}

		public Integer getQueueNo() {
			return queueNo;
		}

		public void setQueueNo(Integer queueNo) {
			this.queueNo = queueNo;
		}

		public BigDecimal getPatientId() {
			return patientId;
		}

		public void setPatientId(BigDecimal patientId) {
			this.patientId = patientId;
		}

		public String getCghsCardNo() {
			return cghsCardNo;
		}

		public void setCghsCardNo(String cghsCardNo) {
			this.cghsCardNo = cghsCardNo;
		}

		public Integer getClinicId() {
			return clinicId;
		}

		public void setClinicId(Integer clinicId) {
			this.clinicId = clinicId;
		}

		public Integer getDailyOpdNo() {
			return dailyOpdNo;
		}

		public void setDailyOpdNo(Integer dailyOpdNo) {
			this.dailyOpdNo = dailyOpdNo;
		}

		public Integer getShiftId() {
			return shiftId;
		}

		public void setShiftId(Integer shiftId) {
			this.shiftId = shiftId;
		}

		public String getTempOldSwRegNo() {
			return tempOldSwRegNo;
		}

		public void setTempOldSwRegNo(String tempOldSwRegNo) {
			this.tempOldSwRegNo = tempOldSwRegNo;
		}

		public LocalDateTime getOpdSlipDate() {
			return opdSlipDate;
		}

		public void setOpdSlipDate(LocalDateTime opdSlipDate) {
			this.opdSlipDate = opdSlipDate;
		}

		public String getContactNo() {
			return contactNo;
		}

		public void setContactNo(String contactNo) {
			this.contactNo = contactNo;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getMobileNo() {
			return mobileNo;
		}

		public void setMobileNo(String mobileNo) {
			this.mobileNo = mobileNo;
		}

		public Integer getHospitalId() {
			return hospitalId;
		}

		public void setHospitalId(Integer hospitalId) {
			this.hospitalId = hospitalId;
		}

		public Integer getIsCasualty() {
			return isCasualty;
		}

		public void setIsCasualty(Integer isCasualty) {
			this.isCasualty = isCasualty;
		}

		public String getSportsName() {
			return sportsName;
		}

		public void setSportsName(String sportsName) {
			this.sportsName = sportsName;
		}

		public Integer getSportsCode() {
			return sportsCode;
		}

		public void setSportsCode(Integer sportsCode) {
			this.sportsCode = sportsCode;
		}

		public Integer getDepContextVisitNo() {
			return depContextVisitNo;
		}

		public void setDepContextVisitNo(Integer depContextVisitNo) {
			this.depContextVisitNo = depContextVisitNo;
		}

		public Integer getOccupationId() {
			return occupationId;
		}

		public void setOccupationId(Integer occupationId) {
			this.occupationId = occupationId;
		}

		public String getIncomeMonthlyYearly() {
			return incomeMonthlyYearly;
		}

		public void setIncomeMonthlyYearly(String incomeMonthlyYearly) {
			this.incomeMonthlyYearly = incomeMonthlyYearly;
		}

		public BigDecimal getIncome() {
			return income;
		}

		public void setIncome(BigDecimal income) {
			this.income = income;
		}

		public BigDecimal getDeptRegNo() {
			return deptRegNo;
		}

		public void setDeptRegNo(BigDecimal deptRegNo) {
			this.deptRegNo = deptRegNo;
		}

		public Integer getIsApp() {
			return isApp;
		}

		public void setIsApp(Integer isApp) {
			this.isApp = isApp;
		}

		public Integer getCounterId() {
			return counterId;
		}

		public void setCounterId(Integer counterId) {
			this.counterId = counterId;
		}

		public String getEntFrm() {
			return entFrm;
		}

		public void setEntFrm(String entFrm) {
			this.entFrm = entFrm;
		}

		public Integer getFeeCollected() {
			return feeCollected;
		}

		public void setFeeCollected(Integer feeCollected) {
			this.feeCollected = feeCollected;
		}

		public BigDecimal getFeeAmount() {
			return feeAmount;
		}

		public void setFeeAmount(BigDecimal feeAmount) {
			this.feeAmount = feeAmount;
		}

		public String getBplVerifiedBy() {
			return bplVerifiedBy;
		}

		public void setBplVerifiedBy(String bplVerifiedBy) {
			this.bplVerifiedBy = bplVerifiedBy;
		}

		public String getJailDetails() {
			return jailDetails;
		}

		public void setJailDetails(String jailDetails) {
			this.jailDetails = jailDetails;
		}

		public String getOthersDetails() {
			return othersDetails;
		}

		public void setOthersDetails(String othersDetails) {
			this.othersDetails = othersDetails;
		}

		public Integer getDoctorId() {
			return doctorId;
		}

		public void setDoctorId(Integer doctorId) {
			this.doctorId = doctorId;
		}

		public String getUnknownPatient() {
			return unknownPatient;
		}

		public void setUnknownPatient(String unknownPatient) {
			this.unknownPatient = unknownPatient;
		}

		public String getBroughtBy() {
			return broughtBy;
		}

		public void setBroughtBy(String broughtBy) {
			this.broughtBy = broughtBy;
		}

		public String getPoliceStation() {
			return policeStation;
		}

		public void setPoliceStation(String policeStation) {
			this.policeStation = policeStation;
		}

		public String getIsRef() {
			return isRef;
		}

		public void setIsRef(String isRef) {
			this.isRef = isRef;
		}

		public BigDecimal getAppointmentId() {
			return appointmentId;
		}

		public void setAppointmentId(BigDecimal appointmentId) {
			this.appointmentId = appointmentId;
		}

		public Integer getBroughtByCategory() {
			return broughtByCategory;
		}

		public void setBroughtByCategory(Integer broughtByCategory) {
			this.broughtByCategory = broughtByCategory;
		}

		public String getCmoName() {
			return cmoName;
		}

		public void setCmoName(String cmoName) {
			this.cmoName = cmoName;
		}

		public Integer getThroughApp() {
			return throughApp;
		}

		public void setThroughApp(Integer throughApp) {
			this.throughApp = throughApp;
		}

		public Integer getDelhiStayYear() {
			return delhiStayYear;
		}

		public void setDelhiStayYear(Integer delhiStayYear) {
			this.delhiStayYear = delhiStayYear;
		}

		public Integer getDelhiStayMonths() {
			return delhiStayMonths;
		}

		public void setDelhiStayMonths(Integer delhiStayMonths) {
			this.delhiStayMonths = delhiStayMonths;
		}

		public Integer getFileStatus() {
			return fileStatus;
		}

		public void setFileStatus(Integer fileStatus) {
			this.fileStatus = fileStatus;
		}

		public Integer getMaritalStatus() {
			return maritalStatus;
		}

		public void setMaritalStatus(Integer maritalStatus) {
			this.maritalStatus = maritalStatus;
		}

		public String getCardType() {
			return cardType;
		}

		public void setCardType(String cardType) {
			this.cardType = cardType;
		}

		public String getSrDoctorName() {
			return srDoctorName;
		}

		public void setSrDoctorName(String srDoctorName) {
			this.srDoctorName = srDoctorName;
		}

		public String getClinicRegNo() {
			return clinicRegNo;
		}

		public void setClinicRegNo(String clinicRegNo) {
			this.clinicRegNo = clinicRegNo;
		}

		public Integer getSrRoomNo() {
			return srRoomNo;
		}

		public void setSrRoomNo(Integer srRoomNo) {
			this.srRoomNo = srRoomNo;
		}

		public Integer getAssignedDayId() {
			return assignedDayId;
		}

		public void setAssignedDayId(Integer assignedDayId) {
			this.assignedDayId = assignedDayId;
		}

		public String getPatMlcNo() {
			return patMlcNo;
		}

		public void setPatMlcNo(String patMlcNo) {
			this.patMlcNo = patMlcNo;
		}

		public String getBillingSubCatDetail() {
			return billingSubCatDetail;
		}

		public void setBillingSubCatDetail(String billingSubCatDetail) {
			this.billingSubCatDetail = billingSubCatDetail;
		}

		public String getBillingSubCategory() {
			return billingSubCategory;
		}

		public void setBillingSubCategory(String billingSubCategory) {
			this.billingSubCategory = billingSubCategory;
		}

		public String getDisplayAdditionalInfoDesc() {
			return displayAdditionalInfoDesc;
		}

		public void setDisplayAdditionalInfoDesc(String displayAdditionalInfoDesc) {
			this.displayAdditionalInfoDesc = displayAdditionalInfoDesc;
		}

		public String getDisplayUnitIncharge() {
			return displayUnitIncharge;
		}

		public void setDisplayUnitIncharge(String displayUnitIncharge) {
			this.displayUnitIncharge = displayUnitIncharge;
		}

		public Integer getClinicContextVisitNo() {
			return clinicContextVisitNo;
		}

		public void setClinicContextVisitNo(Integer clinicContextVisitNo) {
			this.clinicContextVisitNo = clinicContextVisitNo;
		}

		public Integer getDailyClinicQueueNo() {
			return dailyClinicQueueNo;
		}

		public void setDailyClinicQueueNo(Integer dailyClinicQueueNo) {
			this.dailyClinicQueueNo = dailyClinicQueueNo;
		}

		public String getProvisionDiagnosis() {
			return provisionDiagnosis;
		}

		public void setProvisionDiagnosis(String provisionDiagnosis) {
			this.provisionDiagnosis = provisionDiagnosis;
		}

		public Integer getIsAborted() {
			return isAborted;
		}

		public void setIsAborted(Integer isAborted) {
			this.isAborted = isAborted;
		}

		public Integer getEhsBenId() {
			return ehsBenId;
		}

		public void setEhsBenId(Integer ehsBenId) {
			this.ehsBenId = ehsBenId;
		}

		public Integer getIsUploadedIrch() {
			return isUploadedIrch;
		}

		public void setIsUploadedIrch(Integer isUploadedIrch) {
			this.isUploadedIrch = isUploadedIrch;
		}

		public String getTransactionId() {
			return transactionId;
		}

		public void setTransactionId(String transactionId) {
			this.transactionId = transactionId;
		}

		public LocalDate getTransactionDate() {
			return transactionDate;
		}

		public void setTransactionDate(LocalDate transactionDate) {
			this.transactionDate = transactionDate;
		}

		public BigDecimal getTransactionAmount() {
			return transactionAmount;
		}

		public void setTransactionAmount(BigDecimal transactionAmount) {
			this.transactionAmount = transactionAmount;
		}

		public Integer getSrDocId() {
			return srDocId;
		}

		public void setSrDocId(Integer srDocId) {
			this.srDocId = srDocId;
		}

		public String getIsPaidRemark() {
			return isPaidRemark;
		}

		public void setIsPaidRemark(String isPaidRemark) {
			this.isPaidRemark = isPaidRemark;
		}

		public Boolean getIsRedistributed() {
			return isRedistributed;
		}

		public void setIsRedistributed(Boolean isRedistributed) {
			this.isRedistributed = isRedistributed;
		}

		public Integer getRedistributedDocId() {
			return redistributedDocId;
		}

		public void setRedistributedDocId(Integer redistributedDocId) {
			this.redistributedDocId = redistributedDocId;
		}

		public Integer getIsEcgPaid() {
			return isEcgPaid;
		}

		public void setIsEcgPaid(Integer isEcgPaid) {
			this.isEcgPaid = isEcgPaid;
		}

		public BigDecimal getEcgFeeAmount() {
			return ecgFeeAmount;
		}

		public void setEcgFeeAmount(BigDecimal ecgFeeAmount) {
			this.ecgFeeAmount = ecgFeeAmount;
		}

		public String getRedistributedDeptUnitClinicRoomDocId() {
			return redistributedDeptUnitClinicRoomDocId;
		}

		public void setRedistributedDeptUnitClinicRoomDocId(String redistributedDeptUnitClinicRoomDocId) {
			this.redistributedDeptUnitClinicRoomDocId = redistributedDeptUnitClinicRoomDocId;
		}

		public String getGkNo() {
			return gkNo;
		}

		public void setGkNo(String gkNo) {
			this.gkNo = gkNo;
		}

		public Integer getIsSendToEhr() {
			return isSendToEhr;
		}

		public void setIsSendToEhr(Integer isSendToEhr) {
			this.isSendToEhr = isSendToEhr;
		}

		public String getSnomedctConceptId() {
			return snomedctConceptId;
		}

		public void setSnomedctConceptId(String snomedctConceptId) {
			this.snomedctConceptId = snomedctConceptId;
		}

		public String getSnomedctTermDesc() {
			return snomedctTermDesc;
		}

		public void setSnomedctTermDesc(String snomedctTermDesc) {
			this.snomedctTermDesc = snomedctTermDesc;
		}

		public LocalDate getLastBillCatUpdateOn() {
			return lastBillCatUpdateOn;
		}

		public void setLastBillCatUpdateOn(LocalDate lastBillCatUpdateOn) {
			this.lastBillCatUpdateOn = lastBillCatUpdateOn;
		}

		public String getConsultantTime() {
			return consultantTime;
		}

		public void setConsultantTime(String consultantTime) {
			this.consultantTime = consultantTime;
		}

		public String getMlcType() {
			return mlcType;
		}

		public void setMlcType(String mlcType) {
			this.mlcType = mlcType;
		}

		public Integer getQueueStatus() {
			return queueStatus;
		}

		public void setQueueStatus(Integer queueStatus) {
			this.queueStatus = queueStatus;
		}

		public String getQueueNoNfp() {
			return queueNoNfp;
		}

		public void setQueueNoNfp(String queueNoNfp) {
			this.queueNoNfp = queueNoNfp;
		}

		public Integer getQueueIndex() {
			return queueIndex;
		}

		public void setQueueIndex(Integer queueIndex) {
			this.queueIndex = queueIndex;
		}

		public String getTxtEhsNo() {
			return txtEhsNo;
		}

		public void setTxtEhsNo(String txtEhsNo) {
			this.txtEhsNo = txtEhsNo;
		}

		public String getAppTimeStr() {
			return appTimeStr;
		}

		public void setAppTimeStr(String appTimeStr) {
			this.appTimeStr = appTimeStr;
		}

		public Integer getAppType() {
			return appType;
		}

		public void setAppType(Integer appType) {
			this.appType = appType;
		}

		public String getNationalHealthId() {
			return nationalHealthId;
		}

		public void setNationalHealthId(String nationalHealthId) {
			this.nationalHealthId = nationalHealthId;
		}

		public String getNationalHealthIdNo() {
			return nationalHealthIdNo;
		}

		public void setNationalHealthIdNo(String nationalHealthIdNo) {
			this.nationalHealthIdNo = nationalHealthIdNo;
		}

		public String getHealthId() {
			return healthId;
		}

		public void setHealthId(String healthId) {
			this.healthId = healthId;
		}

		public String getHealthIdNo() {
			return healthIdNo;
		}

		public void setHealthIdNo(String healthIdNo) {
			this.healthIdNo = healthIdNo;
		}

		public Integer getHl7Update() {
			return hl7Update;
		}

		public void setHl7Update(Integer hl7Update) {
			this.hl7Update = hl7Update;
		}

		public String getCghsPension() {
			return cghsPension;
		}

		public void setCghsPension(String cghsPension) {
			this.cghsPension = cghsPension;
		}

		public LocalDate getCghsPensionCardValidity() {
			return cghsPensionCardValidity;
		}

		public void setCghsPensionCardValidity(LocalDate cghsPensionCardValidity) {
			this.cghsPensionCardValidity = cghsPensionCardValidity;
		}
	    
	    
	    

}
