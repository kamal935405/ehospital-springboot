package com.EhospitalApp.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "\"patient detail\"" , schema = "public")
public class PatientDetailMain {

    @Id
    @Column(name = "reg_no")
    private String regNo;

    @Column(name = "patient_id")
    private String patientId;

    @Column(name = "reg_date")
    private String regDate;

    @Column(name = "p_fname")
    private String pFname;

    @Column(name = "p_mname")
    private String pMname;

    @Column(name = "p_lname")
    private String pLname;

    @Column(name = "dist_id")
    private String distId;

    @Column(name = "subdiv_id")
    private String subdivId;

    @Column(name = "block_id")
    private String blockId;

    @Column(name = "p_address")
    private String pAddress;

    @Column(name = "p_sex")
    private String pSex;

    @Column(name = "p_cat_id")
    private String pCatId;

    @Column(name = "p_sub_cat_id")
    private String pSubCatId;

    @Column(name = "hospital_id")
    private String hospitalId;

    @Column(name = "race_id")
    private String raceId;

    @Column(name = "user_id")
    private String userId;

    @Column(name = "p_dob")
    private String pDob;

    @Column(name = "scode")
    private String scode;

    @Column(name = "p_cast_id")
    private String pCastId;

    @Column(name = "p_mobile_no")
    private String pMobileNo;

    @Column(name = "ipd_admission_id")
    private String ipdAdmissionId;

    @Column(name = "admission_date")
    private String admissionDate;

    @Column(name = "release_date")
    private String releaseDate;

    @Column(name = "ward_id")
    private String wardId;

    @Column(name = "ward_entry_date")
    private String wardEntryDate;

    @Column(name = "ward_release_date")
    private String wardReleaseDate;

    @Column(name = "bedid")
    private String bedId;

    @Column(name = "occupancydate")
    private String occupancyDate;

    @Column(name = "bed_releasedate")
    private String bedReleaseDate;

    @Column(name = "admission_unit")
    private String admissionUnit;

    @Column(name = "admission_department")
    private String admissionDepartment;

    @Column(name = "present_position")
    private String presentPosition;

    @Column(name = "email_addr")
    private String emailAddr;

    @Column(name = "phone_no_hm")
    private String phoneNoHm;

    @Column(name = "p_initial")
    private String pInitial;

    @Column(name = "pac_no")
    private String pacNo;

    @Column(name = "casualty_no")
    private String casualtyNo;

    @Column(name = "ration_card_no")
    private String rationCardNo;

    @Column(name = "vip_code")
    private String vipCode;

    @Column(name = "adverse_reaction")
    private String adverseReaction;

    @Column(name = "p_citizenship")
    private String pCitizenship;

    @Column(name = "monthly_income")
    private String monthlyIncome;

    @Column(name = "occupation")
    private String occupation;

    @Column(name = "education_qualification")
    private String educationQualification;

    @Column(name = "updated_from")
    private String updatedFrom;

    @Column(name = "updated_by")
    private String updatedBy;

    @Column(name = "updation_date")
    private String updationDate;

    @Column(name = "fathers_name")
    private String fathersName;

    @Column(name = "mothers_name")
    private String mothersName;

    @Column(name = "guardian_rel")
    private String guardianRel;

    @Column(name = "mrd_no")
    private String mrdNo;

    @Column(name = "present_address")
    private String presentAddress;

    @Column(name = "duration_of_stay")
    private String durationOfStay;

    @Column(name = "p_file_position")
    private String pFilePosition;

    @Column(name = "last_updated_name")
    private String lastUpdatedName;

    @Column(name = "last_updated_address")
    private String lastUpdatedAddress;

    @Column(name = "last_updated_guardian_relation_name")
    private String lastUpdatedGuardianRelationName;

    @Column(name = "last_updation_date")
    private String lastUpdationDate;

    @Column(name = "last_updation_by")
    private String lastUpdationBy;

    @Column(name = "remark")
    private String remark;

    @Column(name = "search_name_part")
    private String searchNamePart;

    @Column(name = "last_visit_no")
    private String lastVisitNo;

    @Column(name = "aadhar_uid")
    private String aadharUid;

    @Column(name = "file_creation_time")
    private String fileCreationTime;

    @Column(name = "pat_departmental_info")
    private String patDepartmentalInfo;

    @Column(name = "casualty_doctor")
    private String casualtyDoctor;

    @Column(name = "unicode_fname")
    private String unicodeFname;

    @Column(name = "unicode_mname")
    private String unicodeMname;

    @Column(name = "unicode_lname")
    private String unicodeLname;

    @Column(name = "unicode_fathers_name")
    private String unicodeFathersName;

    @Column(name = "unicode_mothers_name")
    private String unicodeMothersName;

    @Column(name = "perm_dist_code")
    private String permDistCode;

    @Column(name = "is_death")
    private String isDeath;

    @Column(name = "bloodgroup")
    private String bloodGroup;

    @Column(name = "alternate_reg_no")
    private String alternateRegNo;

    @Column(name = "hl7_update")
    private String hl7Update;

    @Column(name = "icd_o")
    private String icdO;

    @Column(name = "last_diagnosis")
    private String lastDiagnosis;

    @Column(name = "p_alias_name")
    private String pAliasName;

    @Column(name = "icd_diagnosis_detail")
    private String icdDiagnosisDetail;

    @Column(name = "ehr_no")
    private String ehrNo;

    @Column(name = "last_visited_dept_id")
    private String lastVisitedDeptId;

    @Column(name = "last_visited_dept_name")
    private String lastVisitedDeptName;

    @Column(name = "last_visited_unit_id")
    private String lastVisitedUnitId;

    @Column(name = "last_visited_unit_name")
    private String lastVisitedUnitName;

    @Column(name = "last_visited_ward_id")
    private String lastVisitedWardId;

    @Column(name = "last_visited_ward_name")
    private String lastVisitedWardName;

    @Column(name = "last_visited_clinic_id")
    private String lastVisitedClinicId;

    @Column(name = "last_visited_clinic_name")
    private String lastVisitedClinicName;

    @Column(name = "last_visited_dept_reg_no")
    private String lastVisitedDeptRegNo;

    @Column(name = "last_visited_clinic_reg_no")
    private String lastVisitedClinicRegNo;

    @Column(name = "last_visited_p_age")
    private String lastVisitedPAge;

    @Column(name = "last_visited_p_age_entry_dt")
    private String lastVisitedPAgeEntryDate;

    @Column(name = "last_visited_process_step_id")
    private String lastVisitedProcessStepId;

    @Column(name = "p_sub_old_cat_id")
    private String pSubOldCatId;

    @Column(name = "snomedct_concept_id")
    private String snomedCtConceptId;

    @Column(name = "snomedct_term_desc")
    private String snomedCtTermDesc;

    @Column(name = "last_billing_cat_updated")
    private String lastBillingCatUpdated;

    @Column(name = "updated_date")
    private String updatedDate;

    @Column(name = "masked_aadhaar")
    private String maskedAadhaar;

    @Column(name = "authorization_no")
    private String authorizationNo;

    @Column(name = "authorization_cat")
    private String authorizationCat;

    @Column(name = "authorization_days")
    private String authorizationDays;

    @Column(name = "scheme_code")
    private String schemeCode;

    @Column(name = "approval_no")
    private String approvalNo;

    @Column(name = "scheme_id")
    private String schemeId;

    @Column(name = "scheme_name")
    private String schemeName;

    @Column(name = "txt_ext_uhid")
    private String txtExtUhid;

    @Column(name = "ration_card_type")
    private String rationCardType;

    @Column(name = "pr_scode")
    private String prScode;

    @Column(name = "pres_dist_code")
    private String presDistCode;

    @Column(name = "national_health_id")
    private String nationalHealthId;

    @Column(name = "national_health_id_no")
    private String nationalHealthIdNo;

    @Column(name = "is_drug_availed")
    private String isDrugAvailed;

    @Column(name = "cghs_pension")
    private String cghsPension;

    @Column(name = "cghs_pension_card_validity")
    private String cghsPensionCardValidity;

    @Column(name = "reg_no-2")
    private String regNo2;

    @Column(name = "p_visit_no")
    private String pVisitNo;

    @Column(name = "visit_date")
    private String visitDate;

    @Column(name = "process_step_id")
    private String processStepId;

    @Column(name = "dept_id")
    private String deptId;

    @Column(name = "unit_id")
    private String unitId;

    @Column(name = "p_age")
    private String pAge;

    @Column(name = "p_cat_id-2")
    private String pCatId2;

    @Column(name = "p_sub_cat_id-2")
    private String pSubCatId2;

    @Column(name = "p_disease")
    private String pDisease;

    @Column(name = "user_id-2")
    private String userId2;

    @Column(name = "room_id")
    private String roomId;

    @Column(name = "spl_clinic_id")
    private String splClinicId;

    @Column(name = "queue_no")
    private String queueNo;

    @Column(name = "patient_id-2")
    private String patientId2;

    @Column(name = "cghscardno")
    private String cghsCardNo;

    @Column(name = "clinic_id")
    private String clinicId;

    @Column(name = "daily_opdno")
    private String dailyOpdNo;

    @Column(name = "shift_id")
    private String shiftId;

    @Column(name = "temp_old_sw_regno")
    private String tempOldSwRegNo;

    @Column(name = "opdslipate")
    private String opdSlipDate;

    @Column(name = "p_contact_no")
    private String pContactNo;

    @Column(name = "p_email")
    private String pEmail;

    @Column(name = "p_mobile_no-2")
    private String pMobileNo2;

    @Column(name = "hospital_id-2")
    private String hospitalId2;

    @Column(name = "is_casualty")
    private String isCasualty;

    @Column(name = "sports_name")
    private String sportsName;

    @Column(name = "sports_code")
    private String sportsCode;

    @Column(name = "dep_context_visit_no")
    private String depContextVisitNo;

    @Column(name = "occupation_id")
    private String occupationId;

    @Column(name = "income_monthly_yearly")
    private String incomeMonthlyYearly;

    @Column(name = "income")
    private String income;

    @Column(name = "dept_reg_no")
    private String deptRegNo;

    @Column(name = "is_app")
    private String isApp;

    @Column(name = "counter_id")
    private String counterId;

    @Column(name = "ent_frm")
    private String entFrm;

    @Column(name = "fee_collected")
    private String feeCollected;

    @Column(name = "fee_amount")
    private String feeAmount;

    @Column(name = "bpl_verified_by")
    private String bplVerifiedBy;

    @Column(name = "jail_details")
    private String jailDetails;

    @Column(name = "others_details")
    private String othersDetails;

    @Column(name = "doctor_id")
    private String doctorId;

    @Column(name = "unknown_patient")
    private String unknownPatient;

    @Column(name = "brought_by")
    private String broughtBy;

    @Column(name = "police_station")
    private String policeStation;

    @Column(name = "is_ref")
    private String isRef;

    @Column(name = "appointment_id")
    private String appointmentId;

    @Column(name = "brought_by_category")
    private String broughtByCategory;

    @Column(name = "cmo_name")
    private String cmoName;

    @Column(name = "throu_app")
    private String throughApp;

    @Column(name = "delhi_stay_year")
    private String delhiStayYear;

    @Column(name = "delhi_stay_months")
    private String delhiStayMonths;

    @Column(name = "file_status")
    private String fileStatus;

    @Column(name = "marital_status")
    private String maritalStatus;

    @Column(name = "card_type")
    private String cardType;

    @Column(name = "sr_doctor_name")
    private String srDoctorName;

    @Column(name = "clinic_reg_no")
    private String clinicRegNo;

    @Column(name = "sr_room_no")
    private String srRoomNo;

    @Column(name = "assigned_day_id")
    private String assignedDayId;

    @Column(name = "pat_mlc_no")
    private String patMlcNo;

    @Column(name = "billing_sub_cat_detail")
    private String billingSubCatDetail;

    @Column(name = "billing_sub_categoty")
    private String billingSubCategory;

    @Column(name = "display_add_info_desc")
    private String displayAddInfoDesc;

    @Column(name = "display_unit_incharge")
    private String displayUnitIncharge;

    @Column(name = "clinic_context_visit_no")
    private String clinicContextVisitNo;

    @Column(name = "daily_clinic_queue_no")
    private String dailyClinicQueueNo;

    @Column(name = "provision_diagnosis")
    private String provisionDiagnosis;

    @Column(name = "is_aborted")
    private String isAborted;

    @Column(name = "ehs_ben_id")
    private String ehsBenId;

    @Column(name = "is_uploaded_irch")
    private String isUploadedIrch;

    @Column(name = "transaction_id")
    private String transactionId;

    @Column(name = "transaction_date")
    private String transactionDate;

    @Column(name = "transaction_amount")
    private String transactionAmount;

    @Column(name = "sr_doc_id")
    private String srDocId;

    @Column(name = "is_paid_remark")
    private String isPaidRemark;

    @Column(name = "pat_is_redistributed")
    private String patIsRedistributed;

    @Column(name = "pat_redistributed_doc_id")
    private String patRedistributedDocId;

    @Column(name = "is_ecg_paid")
    private String isEcgPaid;

    @Column(name = "ecg_fee_amount")
    private String ecgFeeAmount;

    @Column(name = "pat_redistributed_dept_unit_clinic_room_doc_id")
    private String patRedistributedDeptUnitClinicRoomDocId;

    @Column(name = "gk_no")
    private String gkNo;

    @Column(name = "is_send_to_ehr")
    private String isSendToEhr;

    @Column(name = "pvd_snomedct_concept_id")
    private String pvdSnomedCtConceptId;

    @Column(name = "pvd_snomedct_term_desc")
    private String pvdSnomedCtTermDesc;

    @Column(name = "last_bill_cat_update_on")
    private String lastBillCatUpdateOn;

    @Column(name = "consultant_time")
    private String consultantTime;

    @Column(name = "mlc_type")
    private String mlcType;

    @Column(name = "queue_status")
    private String queueStatus;

    @Column(name = "queue_no_nfp")
    private String queueNoNfp;

    @Column(name = "queue_index")
    private String queueIndex;

    @Column(name = "tran_id")
    private String tranId;

    @Column(name = "txt_ehs_no")
    private String txtEhsNo;

    @Column(name = "app_time_str")
    private String appTimeStr;

    @Column(name = "app_type")
    private String appType;

    @Column(name = "national_health_id-2")
    private String nationalHealthId2;

    @Column(name = "national_health_id_no-2")
    private String nationalHealthIdNo2;

    @Column(name = "health_id")
    private String healthId;

    @Column(name = "health_id_no")
    private String healthIdNo;

    @Column(name = "hl7_update-2")
    private String hl7Update2;

    @Column(name = "cghs_pension-2")
    private String cghsPension2;

    @Column(name = "cghs_pension_card_validity-2")
    private String cghsPensionCardValidity2;

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public String getPatientId() {
		return patientId;
	}

	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public String getpFname() {
		return pFname;
	}

	public void setpFname(String pFname) {
		this.pFname = pFname;
	}

	public String getpMname() {
		return pMname;
	}

	public void setpMname(String pMname) {
		this.pMname = pMname;
	}

	public String getpLname() {
		return pLname;
	}

	public void setpLname(String pLname) {
		this.pLname = pLname;
	}

	public String getDistId() {
		return distId;
	}

	public void setDistId(String distId) {
		this.distId = distId;
	}

	public String getSubdivId() {
		return subdivId;
	}

	public void setSubdivId(String subdivId) {
		this.subdivId = subdivId;
	}

	public String getBlockId() {
		return blockId;
	}

	public void setBlockId(String blockId) {
		this.blockId = blockId;
	}

	public String getpAddress() {
		return pAddress;
	}

	public void setpAddress(String pAddress) {
		this.pAddress = pAddress;
	}

	public String getpSex() {
		return pSex;
	}

	public void setpSex(String pSex) {
		this.pSex = pSex;
	}

	public String getpCatId() {
		return pCatId;
	}

	public void setpCatId(String pCatId) {
		this.pCatId = pCatId;
	}

	public String getpSubCatId() {
		return pSubCatId;
	}

	public void setpSubCatId(String pSubCatId) {
		this.pSubCatId = pSubCatId;
	}

	public String getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getRaceId() {
		return raceId;
	}

	public void setRaceId(String raceId) {
		this.raceId = raceId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getpDob() {
		return pDob;
	}

	public void setpDob(String pDob) {
		this.pDob = pDob;
	}

	public String getScode() {
		return scode;
	}

	public void setScode(String scode) {
		this.scode = scode;
	}

	public String getpCastId() {
		return pCastId;
	}

	public void setpCastId(String pCastId) {
		this.pCastId = pCastId;
	}

	public String getpMobileNo() {
		return pMobileNo;
	}

	public void setpMobileNo(String pMobileNo) {
		this.pMobileNo = pMobileNo;
	}

	public String getIpdAdmissionId() {
		return ipdAdmissionId;
	}

	public void setIpdAdmissionId(String ipdAdmissionId) {
		this.ipdAdmissionId = ipdAdmissionId;
	}

	public String getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(String admissionDate) {
		this.admissionDate = admissionDate;
	}

	public String getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}

	public String getWardId() {
		return wardId;
	}

	public void setWardId(String wardId) {
		this.wardId = wardId;
	}

	public String getWardEntryDate() {
		return wardEntryDate;
	}

	public void setWardEntryDate(String wardEntryDate) {
		this.wardEntryDate = wardEntryDate;
	}

	public String getWardReleaseDate() {
		return wardReleaseDate;
	}

	public void setWardReleaseDate(String wardReleaseDate) {
		this.wardReleaseDate = wardReleaseDate;
	}

	public String getBedId() {
		return bedId;
	}

	public void setBedId(String bedId) {
		this.bedId = bedId;
	}

	public String getOccupancyDate() {
		return occupancyDate;
	}

	public void setOccupancyDate(String occupancyDate) {
		this.occupancyDate = occupancyDate;
	}

	public String getBedReleaseDate() {
		return bedReleaseDate;
	}

	public void setBedReleaseDate(String bedReleaseDate) {
		this.bedReleaseDate = bedReleaseDate;
	}

	public String getAdmissionUnit() {
		return admissionUnit;
	}

	public void setAdmissionUnit(String admissionUnit) {
		this.admissionUnit = admissionUnit;
	}

	public String getAdmissionDepartment() {
		return admissionDepartment;
	}

	public void setAdmissionDepartment(String admissionDepartment) {
		this.admissionDepartment = admissionDepartment;
	}

	public String getPresentPosition() {
		return presentPosition;
	}

	public void setPresentPosition(String presentPosition) {
		this.presentPosition = presentPosition;
	}

	public String getEmailAddr() {
		return emailAddr;
	}

	public void setEmailAddr(String emailAddr) {
		this.emailAddr = emailAddr;
	}

	public String getPhoneNoHm() {
		return phoneNoHm;
	}

	public void setPhoneNoHm(String phoneNoHm) {
		this.phoneNoHm = phoneNoHm;
	}

	public String getpInitial() {
		return pInitial;
	}

	public void setpInitial(String pInitial) {
		this.pInitial = pInitial;
	}

	public String getPacNo() {
		return pacNo;
	}

	public void setPacNo(String pacNo) {
		this.pacNo = pacNo;
	}

	public String getCasualtyNo() {
		return casualtyNo;
	}

	public void setCasualtyNo(String casualtyNo) {
		this.casualtyNo = casualtyNo;
	}

	public String getRationCardNo() {
		return rationCardNo;
	}

	public void setRationCardNo(String rationCardNo) {
		this.rationCardNo = rationCardNo;
	}

	public String getVipCode() {
		return vipCode;
	}

	public void setVipCode(String vipCode) {
		this.vipCode = vipCode;
	}

	public String getAdverseReaction() {
		return adverseReaction;
	}

	public void setAdverseReaction(String adverseReaction) {
		this.adverseReaction = adverseReaction;
	}

	public String getpCitizenship() {
		return pCitizenship;
	}

	public void setpCitizenship(String pCitizenship) {
		this.pCitizenship = pCitizenship;
	}

	public String getMonthlyIncome() {
		return monthlyIncome;
	}

	public void setMonthlyIncome(String monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public String getEducationQualification() {
		return educationQualification;
	}

	public void setEducationQualification(String educationQualification) {
		this.educationQualification = educationQualification;
	}

	public String getUpdatedFrom() {
		return updatedFrom;
	}

	public void setUpdatedFrom(String updatedFrom) {
		this.updatedFrom = updatedFrom;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getUpdationDate() {
		return updationDate;
	}

	public void setUpdationDate(String updationDate) {
		this.updationDate = updationDate;
	}

	public String getFathersName() {
		return fathersName;
	}

	public void setFathersName(String fathersName) {
		this.fathersName = fathersName;
	}

	public String getMothersName() {
		return mothersName;
	}

	public void setMothersName(String mothersName) {
		this.mothersName = mothersName;
	}

	public String getGuardianRel() {
		return guardianRel;
	}

	public void setGuardianRel(String guardianRel) {
		this.guardianRel = guardianRel;
	}

	public String getMrdNo() {
		return mrdNo;
	}

	public void setMrdNo(String mrdNo) {
		this.mrdNo = mrdNo;
	}

	public String getPresentAddress() {
		return presentAddress;
	}

	public void setPresentAddress(String presentAddress) {
		this.presentAddress = presentAddress;
	}

	public String getDurationOfStay() {
		return durationOfStay;
	}

	public void setDurationOfStay(String durationOfStay) {
		this.durationOfStay = durationOfStay;
	}

	public String getpFilePosition() {
		return pFilePosition;
	}

	public void setpFilePosition(String pFilePosition) {
		this.pFilePosition = pFilePosition;
	}

	public String getLastUpdatedName() {
		return lastUpdatedName;
	}

	public void setLastUpdatedName(String lastUpdatedName) {
		this.lastUpdatedName = lastUpdatedName;
	}

	public String getLastUpdatedAddress() {
		return lastUpdatedAddress;
	}

	public void setLastUpdatedAddress(String lastUpdatedAddress) {
		this.lastUpdatedAddress = lastUpdatedAddress;
	}

	public String getLastUpdatedGuardianRelationName() {
		return lastUpdatedGuardianRelationName;
	}

	public void setLastUpdatedGuardianRelationName(String lastUpdatedGuardianRelationName) {
		this.lastUpdatedGuardianRelationName = lastUpdatedGuardianRelationName;
	}

	public String getLastUpdationDate() {
		return lastUpdationDate;
	}

	public void setLastUpdationDate(String lastUpdationDate) {
		this.lastUpdationDate = lastUpdationDate;
	}

	public String getLastUpdationBy() {
		return lastUpdationBy;
	}

	public void setLastUpdationBy(String lastUpdationBy) {
		this.lastUpdationBy = lastUpdationBy;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getSearchNamePart() {
		return searchNamePart;
	}

	public void setSearchNamePart(String searchNamePart) {
		this.searchNamePart = searchNamePart;
	}

	public String getLastVisitNo() {
		return lastVisitNo;
	}

	public void setLastVisitNo(String lastVisitNo) {
		this.lastVisitNo = lastVisitNo;
	}

	public String getAadharUid() {
		return aadharUid;
	}

	public void setAadharUid(String aadharUid) {
		this.aadharUid = aadharUid;
	}

	public String getFileCreationTime() {
		return fileCreationTime;
	}

	public void setFileCreationTime(String fileCreationTime) {
		this.fileCreationTime = fileCreationTime;
	}

	public String getPatDepartmentalInfo() {
		return patDepartmentalInfo;
	}

	public void setPatDepartmentalInfo(String patDepartmentalInfo) {
		this.patDepartmentalInfo = patDepartmentalInfo;
	}

	public String getCasualtyDoctor() {
		return casualtyDoctor;
	}

	public void setCasualtyDoctor(String casualtyDoctor) {
		this.casualtyDoctor = casualtyDoctor;
	}

	public String getUnicodeFname() {
		return unicodeFname;
	}

	public void setUnicodeFname(String unicodeFname) {
		this.unicodeFname = unicodeFname;
	}

	public String getUnicodeMname() {
		return unicodeMname;
	}

	public void setUnicodeMname(String unicodeMname) {
		this.unicodeMname = unicodeMname;
	}

	public String getUnicodeLname() {
		return unicodeLname;
	}

	public void setUnicodeLname(String unicodeLname) {
		this.unicodeLname = unicodeLname;
	}

	public String getUnicodeFathersName() {
		return unicodeFathersName;
	}

	public void setUnicodeFathersName(String unicodeFathersName) {
		this.unicodeFathersName = unicodeFathersName;
	}

	public String getUnicodeMothersName() {
		return unicodeMothersName;
	}

	public void setUnicodeMothersName(String unicodeMothersName) {
		this.unicodeMothersName = unicodeMothersName;
	}

	public String getPermDistCode() {
		return permDistCode;
	}

	public void setPermDistCode(String permDistCode) {
		this.permDistCode = permDistCode;
	}

	public String getIsDeath() {
		return isDeath;
	}

	public void setIsDeath(String isDeath) {
		this.isDeath = isDeath;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

	public String getAlternateRegNo() {
		return alternateRegNo;
	}

	public void setAlternateRegNo(String alternateRegNo) {
		this.alternateRegNo = alternateRegNo;
	}

	public String getHl7Update() {
		return hl7Update;
	}

	public void setHl7Update(String hl7Update) {
		this.hl7Update = hl7Update;
	}

	public String getIcdO() {
		return icdO;
	}

	public void setIcdO(String icdO) {
		this.icdO = icdO;
	}

	public String getLastDiagnosis() {
		return lastDiagnosis;
	}

	public void setLastDiagnosis(String lastDiagnosis) {
		this.lastDiagnosis = lastDiagnosis;
	}

	public String getpAliasName() {
		return pAliasName;
	}

	public void setpAliasName(String pAliasName) {
		this.pAliasName = pAliasName;
	}

	public String getIcdDiagnosisDetail() {
		return icdDiagnosisDetail;
	}

	public void setIcdDiagnosisDetail(String icdDiagnosisDetail) {
		this.icdDiagnosisDetail = icdDiagnosisDetail;
	}

	public String getEhrNo() {
		return ehrNo;
	}

	public void setEhrNo(String ehrNo) {
		this.ehrNo = ehrNo;
	}

	public String getLastVisitedDeptId() {
		return lastVisitedDeptId;
	}

	public void setLastVisitedDeptId(String lastVisitedDeptId) {
		this.lastVisitedDeptId = lastVisitedDeptId;
	}

	public String getLastVisitedDeptName() {
		return lastVisitedDeptName;
	}

	public void setLastVisitedDeptName(String lastVisitedDeptName) {
		this.lastVisitedDeptName = lastVisitedDeptName;
	}

	public String getLastVisitedUnitId() {
		return lastVisitedUnitId;
	}

	public void setLastVisitedUnitId(String lastVisitedUnitId) {
		this.lastVisitedUnitId = lastVisitedUnitId;
	}

	public String getLastVisitedUnitName() {
		return lastVisitedUnitName;
	}

	public void setLastVisitedUnitName(String lastVisitedUnitName) {
		this.lastVisitedUnitName = lastVisitedUnitName;
	}

	public String getLastVisitedWardId() {
		return lastVisitedWardId;
	}

	public void setLastVisitedWardId(String lastVisitedWardId) {
		this.lastVisitedWardId = lastVisitedWardId;
	}

	public String getLastVisitedWardName() {
		return lastVisitedWardName;
	}

	public void setLastVisitedWardName(String lastVisitedWardName) {
		this.lastVisitedWardName = lastVisitedWardName;
	}

	public String getLastVisitedClinicId() {
		return lastVisitedClinicId;
	}

	public void setLastVisitedClinicId(String lastVisitedClinicId) {
		this.lastVisitedClinicId = lastVisitedClinicId;
	}

	public String getLastVisitedClinicName() {
		return lastVisitedClinicName;
	}

	public void setLastVisitedClinicName(String lastVisitedClinicName) {
		this.lastVisitedClinicName = lastVisitedClinicName;
	}

	public String getLastVisitedDeptRegNo() {
		return lastVisitedDeptRegNo;
	}

	public void setLastVisitedDeptRegNo(String lastVisitedDeptRegNo) {
		this.lastVisitedDeptRegNo = lastVisitedDeptRegNo;
	}

	public String getLastVisitedClinicRegNo() {
		return lastVisitedClinicRegNo;
	}

	public void setLastVisitedClinicRegNo(String lastVisitedClinicRegNo) {
		this.lastVisitedClinicRegNo = lastVisitedClinicRegNo;
	}

	public String getLastVisitedPAge() {
		return lastVisitedPAge;
	}

	public void setLastVisitedPAge(String lastVisitedPAge) {
		this.lastVisitedPAge = lastVisitedPAge;
	}

	public String getLastVisitedPAgeEntryDate() {
		return lastVisitedPAgeEntryDate;
	}

	public void setLastVisitedPAgeEntryDate(String lastVisitedPAgeEntryDate) {
		this.lastVisitedPAgeEntryDate = lastVisitedPAgeEntryDate;
	}

	public String getLastVisitedProcessStepId() {
		return lastVisitedProcessStepId;
	}

	public void setLastVisitedProcessStepId(String lastVisitedProcessStepId) {
		this.lastVisitedProcessStepId = lastVisitedProcessStepId;
	}

	public String getpSubOldCatId() {
		return pSubOldCatId;
	}

	public void setpSubOldCatId(String pSubOldCatId) {
		this.pSubOldCatId = pSubOldCatId;
	}

	public String getSnomedCtConceptId() {
		return snomedCtConceptId;
	}

	public void setSnomedCtConceptId(String snomedCtConceptId) {
		this.snomedCtConceptId = snomedCtConceptId;
	}

	public String getSnomedCtTermDesc() {
		return snomedCtTermDesc;
	}

	public void setSnomedCtTermDesc(String snomedCtTermDesc) {
		this.snomedCtTermDesc = snomedCtTermDesc;
	}

	public String getLastBillingCatUpdated() {
		return lastBillingCatUpdated;
	}

	public void setLastBillingCatUpdated(String lastBillingCatUpdated) {
		this.lastBillingCatUpdated = lastBillingCatUpdated;
	}

	public String getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(String updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getMaskedAadhaar() {
		return maskedAadhaar;
	}

	public void setMaskedAadhaar(String maskedAadhaar) {
		this.maskedAadhaar = maskedAadhaar;
	}

	public String getAuthorizationNo() {
		return authorizationNo;
	}

	public void setAuthorizationNo(String authorizationNo) {
		this.authorizationNo = authorizationNo;
	}

	public String getAuthorizationCat() {
		return authorizationCat;
	}

	public void setAuthorizationCat(String authorizationCat) {
		this.authorizationCat = authorizationCat;
	}

	public String getAuthorizationDays() {
		return authorizationDays;
	}

	public void setAuthorizationDays(String authorizationDays) {
		this.authorizationDays = authorizationDays;
	}

	public String getSchemeCode() {
		return schemeCode;
	}

	public void setSchemeCode(String schemeCode) {
		this.schemeCode = schemeCode;
	}

	public String getApprovalNo() {
		return approvalNo;
	}

	public void setApprovalNo(String approvalNo) {
		this.approvalNo = approvalNo;
	}

	public String getSchemeId() {
		return schemeId;
	}

	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
	}

	public String getSchemeName() {
		return schemeName;
	}

	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
	}

	public String getTxtExtUhid() {
		return txtExtUhid;
	}

	public void setTxtExtUhid(String txtExtUhid) {
		this.txtExtUhid = txtExtUhid;
	}

	public String getRationCardType() {
		return rationCardType;
	}

	public void setRationCardType(String rationCardType) {
		this.rationCardType = rationCardType;
	}

	public String getPrScode() {
		return prScode;
	}

	public void setPrScode(String prScode) {
		this.prScode = prScode;
	}

	public String getPresDistCode() {
		return presDistCode;
	}

	public void setPresDistCode(String presDistCode) {
		this.presDistCode = presDistCode;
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

	public String getIsDrugAvailed() {
		return isDrugAvailed;
	}

	public void setIsDrugAvailed(String isDrugAvailed) {
		this.isDrugAvailed = isDrugAvailed;
	}

	public String getCghsPension() {
		return cghsPension;
	}

	public void setCghsPension(String cghsPension) {
		this.cghsPension = cghsPension;
	}

	public String getCghsPensionCardValidity() {
		return cghsPensionCardValidity;
	}

	public void setCghsPensionCardValidity(String cghsPensionCardValidity) {
		this.cghsPensionCardValidity = cghsPensionCardValidity;
	}

	public String getRegNo2() {
		return regNo2;
	}

	public void setRegNo2(String regNo2) {
		this.regNo2 = regNo2;
	}

	public String getpVisitNo() {
		return pVisitNo;
	}

	public void setpVisitNo(String pVisitNo) {
		this.pVisitNo = pVisitNo;
	}

	public String getVisitDate() {
		return visitDate;
	}

	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}

	public String getProcessStepId() {
		return processStepId;
	}

	public void setProcessStepId(String processStepId) {
		this.processStepId = processStepId;
	}

	public String getDeptId() {
		return deptId;
	}

	public void setDeptId(String deptId) {
		this.deptId = deptId;
	}

	public String getUnitId() {
		return unitId;
	}

	public void setUnitId(String unitId) {
		this.unitId = unitId;
	}

	public String getpAge() {
		return pAge;
	}

	public void setpAge(String pAge) {
		this.pAge = pAge;
	}

	public String getpCatId2() {
		return pCatId2;
	}

	public void setpCatId2(String pCatId2) {
		this.pCatId2 = pCatId2;
	}

	public String getpSubCatId2() {
		return pSubCatId2;
	}

	public void setpSubCatId2(String pSubCatId2) {
		this.pSubCatId2 = pSubCatId2;
	}

	public String getpDisease() {
		return pDisease;
	}

	public void setpDisease(String pDisease) {
		this.pDisease = pDisease;
	}

	public String getUserId2() {
		return userId2;
	}

	public void setUserId2(String userId2) {
		this.userId2 = userId2;
	}

	public String getRoomId() {
		return roomId;
	}

	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}

	public String getSplClinicId() {
		return splClinicId;
	}

	public void setSplClinicId(String splClinicId) {
		this.splClinicId = splClinicId;
	}

	public String getQueueNo() {
		return queueNo;
	}

	public void setQueueNo(String queueNo) {
		this.queueNo = queueNo;
	}

	public String getPatientId2() {
		return patientId2;
	}

	public void setPatientId2(String patientId2) {
		this.patientId2 = patientId2;
	}

	public String getCghsCardNo() {
		return cghsCardNo;
	}

	public void setCghsCardNo(String cghsCardNo) {
		this.cghsCardNo = cghsCardNo;
	}

	public String getClinicId() {
		return clinicId;
	}

	public void setClinicId(String clinicId) {
		this.clinicId = clinicId;
	}

	public String getDailyOpdNo() {
		return dailyOpdNo;
	}

	public void setDailyOpdNo(String dailyOpdNo) {
		this.dailyOpdNo = dailyOpdNo;
	}

	public String getShiftId() {
		return shiftId;
	}

	public void setShiftId(String shiftId) {
		this.shiftId = shiftId;
	}

	public String getTempOldSwRegNo() {
		return tempOldSwRegNo;
	}

	public void setTempOldSwRegNo(String tempOldSwRegNo) {
		this.tempOldSwRegNo = tempOldSwRegNo;
	}

	public String getOpdSlipDate() {
		return opdSlipDate;
	}

	public void setOpdSlipDate(String opdSlipDate) {
		this.opdSlipDate = opdSlipDate;
	}

	public String getpContactNo() {
		return pContactNo;
	}

	public void setpContactNo(String pContactNo) {
		this.pContactNo = pContactNo;
	}

	public String getpEmail() {
		return pEmail;
	}

	public void setpEmail(String pEmail) {
		this.pEmail = pEmail;
	}

	public String getpMobileNo2() {
		return pMobileNo2;
	}

	public void setpMobileNo2(String pMobileNo2) {
		this.pMobileNo2 = pMobileNo2;
	}

	public String getHospitalId2() {
		return hospitalId2;
	}

	public void setHospitalId2(String hospitalId2) {
		this.hospitalId2 = hospitalId2;
	}

	public String getIsCasualty() {
		return isCasualty;
	}

	public void setIsCasualty(String isCasualty) {
		this.isCasualty = isCasualty;
	}

	public String getSportsName() {
		return sportsName;
	}

	public void setSportsName(String sportsName) {
		this.sportsName = sportsName;
	}

	public String getSportsCode() {
		return sportsCode;
	}

	public void setSportsCode(String sportsCode) {
		this.sportsCode = sportsCode;
	}

	public String getDepContextVisitNo() {
		return depContextVisitNo;
	}

	public void setDepContextVisitNo(String depContextVisitNo) {
		this.depContextVisitNo = depContextVisitNo;
	}

	public String getOccupationId() {
		return occupationId;
	}

	public void setOccupationId(String occupationId) {
		this.occupationId = occupationId;
	}

	public String getIncomeMonthlyYearly() {
		return incomeMonthlyYearly;
	}

	public void setIncomeMonthlyYearly(String incomeMonthlyYearly) {
		this.incomeMonthlyYearly = incomeMonthlyYearly;
	}

	public String getIncome() {
		return income;
	}

	public void setIncome(String income) {
		this.income = income;
	}

	public String getDeptRegNo() {
		return deptRegNo;
	}

	public void setDeptRegNo(String deptRegNo) {
		this.deptRegNo = deptRegNo;
	}

	public String getIsApp() {
		return isApp;
	}

	public void setIsApp(String isApp) {
		this.isApp = isApp;
	}

	public String getCounterId() {
		return counterId;
	}

	public void setCounterId(String counterId) {
		this.counterId = counterId;
	}

	public String getEntFrm() {
		return entFrm;
	}

	public void setEntFrm(String entFrm) {
		this.entFrm = entFrm;
	}

	public String getFeeCollected() {
		return feeCollected;
	}

	public void setFeeCollected(String feeCollected) {
		this.feeCollected = feeCollected;
	}

	public String getFeeAmount() {
		return feeAmount;
	}

	public void setFeeAmount(String feeAmount) {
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

	public String getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(String doctorId) {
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

	public String getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(String appointmentId) {
		this.appointmentId = appointmentId;
	}

	public String getBroughtByCategory() {
		return broughtByCategory;
	}

	public void setBroughtByCategory(String broughtByCategory) {
		this.broughtByCategory = broughtByCategory;
	}

	public String getCmoName() {
		return cmoName;
	}

	public void setCmoName(String cmoName) {
		this.cmoName = cmoName;
	}

	public String getThroughApp() {
		return throughApp;
	}

	public void setThroughApp(String throughApp) {
		this.throughApp = throughApp;
	}

	public String getDelhiStayYear() {
		return delhiStayYear;
	}

	public void setDelhiStayYear(String delhiStayYear) {
		this.delhiStayYear = delhiStayYear;
	}

	public String getDelhiStayMonths() {
		return delhiStayMonths;
	}

	public void setDelhiStayMonths(String delhiStayMonths) {
		this.delhiStayMonths = delhiStayMonths;
	}

	public String getFileStatus() {
		return fileStatus;
	}

	public void setFileStatus(String fileStatus) {
		this.fileStatus = fileStatus;
	}

	public String getMaritalStatus() {
		return maritalStatus;
	}

	public void setMaritalStatus(String maritalStatus) {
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

	public String getSrRoomNo() {
		return srRoomNo;
	}

	public void setSrRoomNo(String srRoomNo) {
		this.srRoomNo = srRoomNo;
	}

	public String getAssignedDayId() {
		return assignedDayId;
	}

	public void setAssignedDayId(String assignedDayId) {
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

	public String getDisplayAddInfoDesc() {
		return displayAddInfoDesc;
	}

	public void setDisplayAddInfoDesc(String displayAddInfoDesc) {
		this.displayAddInfoDesc = displayAddInfoDesc;
	}

	public String getDisplayUnitIncharge() {
		return displayUnitIncharge;
	}

	public void setDisplayUnitIncharge(String displayUnitIncharge) {
		this.displayUnitIncharge = displayUnitIncharge;
	}

	public String getClinicContextVisitNo() {
		return clinicContextVisitNo;
	}

	public void setClinicContextVisitNo(String clinicContextVisitNo) {
		this.clinicContextVisitNo = clinicContextVisitNo;
	}

	public String getDailyClinicQueueNo() {
		return dailyClinicQueueNo;
	}

	public void setDailyClinicQueueNo(String dailyClinicQueueNo) {
		this.dailyClinicQueueNo = dailyClinicQueueNo;
	}

	public String getProvisionDiagnosis() {
		return provisionDiagnosis;
	}

	public void setProvisionDiagnosis(String provisionDiagnosis) {
		this.provisionDiagnosis = provisionDiagnosis;
	}

	public String getIsAborted() {
		return isAborted;
	}

	public void setIsAborted(String isAborted) {
		this.isAborted = isAborted;
	}

	public String getEhsBenId() {
		return ehsBenId;
	}

	public void setEhsBenId(String ehsBenId) {
		this.ehsBenId = ehsBenId;
	}

	public String getIsUploadedIrch() {
		return isUploadedIrch;
	}

	public void setIsUploadedIrch(String isUploadedIrch) {
		this.isUploadedIrch = isUploadedIrch;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(String transactionDate) {
		this.transactionDate = transactionDate;
	}

	public String getTransactionAmount() {
		return transactionAmount;
	}

	public void setTransactionAmount(String transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public String getSrDocId() {
		return srDocId;
	}

	public void setSrDocId(String srDocId) {
		this.srDocId = srDocId;
	}

	public String getIsPaidRemark() {
		return isPaidRemark;
	}

	public void setIsPaidRemark(String isPaidRemark) {
		this.isPaidRemark = isPaidRemark;
	}

	public String getPatIsRedistributed() {
		return patIsRedistributed;
	}

	public void setPatIsRedistributed(String patIsRedistributed) {
		this.patIsRedistributed = patIsRedistributed;
	}

	public String getPatRedistributedDocId() {
		return patRedistributedDocId;
	}

	public void setPatRedistributedDocId(String patRedistributedDocId) {
		this.patRedistributedDocId = patRedistributedDocId;
	}

	public String getIsEcgPaid() {
		return isEcgPaid;
	}

	public void setIsEcgPaid(String isEcgPaid) {
		this.isEcgPaid = isEcgPaid;
	}

	public String getEcgFeeAmount() {
		return ecgFeeAmount;
	}

	public void setEcgFeeAmount(String ecgFeeAmount) {
		this.ecgFeeAmount = ecgFeeAmount;
	}

	public String getPatRedistributedDeptUnitClinicRoomDocId() {
		return patRedistributedDeptUnitClinicRoomDocId;
	}

	public void setPatRedistributedDeptUnitClinicRoomDocId(String patRedistributedDeptUnitClinicRoomDocId) {
		this.patRedistributedDeptUnitClinicRoomDocId = patRedistributedDeptUnitClinicRoomDocId;
	}

	public String getGkNo() {
		return gkNo;
	}

	public void setGkNo(String gkNo) {
		this.gkNo = gkNo;
	}

	public String getIsSendToEhr() {
		return isSendToEhr;
	}

	public void setIsSendToEhr(String isSendToEhr) {
		this.isSendToEhr = isSendToEhr;
	}

	public String getPvdSnomedCtConceptId() {
		return pvdSnomedCtConceptId;
	}

	public void setPvdSnomedCtConceptId(String pvdSnomedCtConceptId) {
		this.pvdSnomedCtConceptId = pvdSnomedCtConceptId;
	}

	public String getPvdSnomedCtTermDesc() {
		return pvdSnomedCtTermDesc;
	}

	public void setPvdSnomedCtTermDesc(String pvdSnomedCtTermDesc) {
		this.pvdSnomedCtTermDesc = pvdSnomedCtTermDesc;
	}

	public String getLastBillCatUpdateOn() {
		return lastBillCatUpdateOn;
	}

	public void setLastBillCatUpdateOn(String lastBillCatUpdateOn) {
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

	public String getQueueStatus() {
		return queueStatus;
	}

	public void setQueueStatus(String queueStatus) {
		this.queueStatus = queueStatus;
	}

	public String getQueueNoNfp() {
		return queueNoNfp;
	}

	public void setQueueNoNfp(String queueNoNfp) {
		this.queueNoNfp = queueNoNfp;
	}

	public String getQueueIndex() {
		return queueIndex;
	}

	public void setQueueIndex(String queueIndex) {
		this.queueIndex = queueIndex;
	}

	public String getTranId() {
		return tranId;
	}

	public void setTranId(String tranId) {
		this.tranId = tranId;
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

	public String getAppType() {
		return appType;
	}

	public void setAppType(String appType) {
		this.appType = appType;
	}

	public String getNationalHealthId2() {
		return nationalHealthId2;
	}

	public void setNationalHealthId2(String nationalHealthId2) {
		this.nationalHealthId2 = nationalHealthId2;
	}

	public String getNationalHealthIdNo2() {
		return nationalHealthIdNo2;
	}

	public void setNationalHealthIdNo2(String nationalHealthIdNo2) {
		this.nationalHealthIdNo2 = nationalHealthIdNo2;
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

	public String getHl7Update2() {
		return hl7Update2;
	}

	public void setHl7Update2(String hl7Update2) {
		this.hl7Update2 = hl7Update2;
	}

	public String getCghsPension2() {
		return cghsPension2;
	}

	public void setCghsPension2(String cghsPension2) {
		this.cghsPension2 = cghsPension2;
	}

	public String getCghsPensionCardValidity2() {
		return cghsPensionCardValidity2;
	}

	public void setCghsPensionCardValidity2(String cghsPensionCardValidity2) {
		this.cghsPensionCardValidity2 = cghsPensionCardValidity2;
	}

	public PatientDetailMain() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PatientDetailMain(String regNo, String patientId, String regDate, String pFname, String pMname,
			String pLname, String distId, String subdivId, String blockId, String pAddress, String pSex, String pCatId,
			String pSubCatId, String hospitalId, String raceId, String userId, String pDob, String scode,
			String pCastId, String pMobileNo, String ipdAdmissionId, String admissionDate, String releaseDate,
			String wardId, String wardEntryDate, String wardReleaseDate, String bedId, String occupancyDate,
			String bedReleaseDate, String admissionUnit, String admissionDepartment, String presentPosition,
			String emailAddr, String phoneNoHm, String pInitial, String pacNo, String casualtyNo, String rationCardNo,
			String vipCode, String adverseReaction, String pCitizenship, String monthlyIncome, String occupation,
			String educationQualification, String updatedFrom, String updatedBy, String updationDate,
			String fathersName, String mothersName, String guardianRel, String mrdNo, String presentAddress,
			String durationOfStay, String pFilePosition, String lastUpdatedName, String lastUpdatedAddress,
			String lastUpdatedGuardianRelationName, String lastUpdationDate, String lastUpdationBy, String remark,
			String searchNamePart, String lastVisitNo, String aadharUid, String fileCreationTime,
			String patDepartmentalInfo, String casualtyDoctor, String unicodeFname, String unicodeMname,
			String unicodeLname, String unicodeFathersName, String unicodeMothersName, String permDistCode,
			String isDeath, String bloodGroup, String alternateRegNo, String hl7Update, String icdO,
			String lastDiagnosis, String pAliasName, String icdDiagnosisDetail, String ehrNo, String lastVisitedDeptId,
			String lastVisitedDeptName, String lastVisitedUnitId, String lastVisitedUnitName, String lastVisitedWardId,
			String lastVisitedWardName, String lastVisitedClinicId, String lastVisitedClinicName,
			String lastVisitedDeptRegNo, String lastVisitedClinicRegNo, String lastVisitedPAge,
			String lastVisitedPAgeEntryDate, String lastVisitedProcessStepId, String pSubOldCatId,
			String snomedCtConceptId, String snomedCtTermDesc, String lastBillingCatUpdated, String updatedDate,
			String maskedAadhaar, String authorizationNo, String authorizationCat, String authorizationDays,
			String schemeCode, String approvalNo, String schemeId, String schemeName, String txtExtUhid,
			String rationCardType, String prScode, String presDistCode, String nationalHealthId,
			String nationalHealthIdNo, String isDrugAvailed, String cghsPension, String cghsPensionCardValidity,
			String regNo2, String pVisitNo, String visitDate, String processStepId, String deptId, String unitId,
			String pAge, String pCatId2, String pSubCatId2, String pDisease, String userId2, String roomId,
			String splClinicId, String queueNo, String patientId2, String cghsCardNo, String clinicId,
			String dailyOpdNo, String shiftId, String tempOldSwRegNo, String opdSlipDate, String pContactNo,
			String pEmail, String pMobileNo2, String hospitalId2, String isCasualty, String sportsName,
			String sportsCode, String depContextVisitNo, String occupationId, String incomeMonthlyYearly, String income,
			String deptRegNo, String isApp, String counterId, String entFrm, String feeCollected, String feeAmount,
			String bplVerifiedBy, String jailDetails, String othersDetails, String doctorId, String unknownPatient,
			String broughtBy, String policeStation, String isRef, String appointmentId, String broughtByCategory,
			String cmoName, String throughApp, String delhiStayYear, String delhiStayMonths, String fileStatus,
			String maritalStatus, String cardType, String srDoctorName, String clinicRegNo, String srRoomNo,
			String assignedDayId, String patMlcNo, String billingSubCatDetail, String billingSubCategory,
			String displayAddInfoDesc, String displayUnitIncharge, String clinicContextVisitNo,
			String dailyClinicQueueNo, String provisionDiagnosis, String isAborted, String ehsBenId,
			String isUploadedIrch, String transactionId, String transactionDate, String transactionAmount,
			String srDocId, String isPaidRemark, String patIsRedistributed, String patRedistributedDocId,
			String isEcgPaid, String ecgFeeAmount, String patRedistributedDeptUnitClinicRoomDocId, String gkNo,
			String isSendToEhr, String pvdSnomedCtConceptId, String pvdSnomedCtTermDesc, String lastBillCatUpdateOn,
			String consultantTime, String mlcType, String queueStatus, String queueNoNfp, String queueIndex,
			String tranId, String txtEhsNo, String appTimeStr, String appType, String nationalHealthId2,
			String nationalHealthIdNo2, String healthId, String healthIdNo, String hl7Update2, String cghsPension2,
			String cghsPensionCardValidity2) {
		super();
		this.regNo = regNo;
		this.patientId = patientId;
		this.regDate = regDate;
		this.pFname = pFname;
		this.pMname = pMname;
		this.pLname = pLname;
		this.distId = distId;
		this.subdivId = subdivId;
		this.blockId = blockId;
		this.pAddress = pAddress;
		this.pSex = pSex;
		this.pCatId = pCatId;
		this.pSubCatId = pSubCatId;
		this.hospitalId = hospitalId;
		this.raceId = raceId;
		this.userId = userId;
		this.pDob = pDob;
		this.scode = scode;
		this.pCastId = pCastId;
		this.pMobileNo = pMobileNo;
		this.ipdAdmissionId = ipdAdmissionId;
		this.admissionDate = admissionDate;
		this.releaseDate = releaseDate;
		this.wardId = wardId;
		this.wardEntryDate = wardEntryDate;
		this.wardReleaseDate = wardReleaseDate;
		this.bedId = bedId;
		this.occupancyDate = occupancyDate;
		this.bedReleaseDate = bedReleaseDate;
		this.admissionUnit = admissionUnit;
		this.admissionDepartment = admissionDepartment;
		this.presentPosition = presentPosition;
		this.emailAddr = emailAddr;
		this.phoneNoHm = phoneNoHm;
		this.pInitial = pInitial;
		this.pacNo = pacNo;
		this.casualtyNo = casualtyNo;
		this.rationCardNo = rationCardNo;
		this.vipCode = vipCode;
		this.adverseReaction = adverseReaction;
		this.pCitizenship = pCitizenship;
		this.monthlyIncome = monthlyIncome;
		this.occupation = occupation;
		this.educationQualification = educationQualification;
		this.updatedFrom = updatedFrom;
		this.updatedBy = updatedBy;
		this.updationDate = updationDate;
		this.fathersName = fathersName;
		this.mothersName = mothersName;
		this.guardianRel = guardianRel;
		this.mrdNo = mrdNo;
		this.presentAddress = presentAddress;
		this.durationOfStay = durationOfStay;
		this.pFilePosition = pFilePosition;
		this.lastUpdatedName = lastUpdatedName;
		this.lastUpdatedAddress = lastUpdatedAddress;
		this.lastUpdatedGuardianRelationName = lastUpdatedGuardianRelationName;
		this.lastUpdationDate = lastUpdationDate;
		this.lastUpdationBy = lastUpdationBy;
		this.remark = remark;
		this.searchNamePart = searchNamePart;
		this.lastVisitNo = lastVisitNo;
		this.aadharUid = aadharUid;
		this.fileCreationTime = fileCreationTime;
		this.patDepartmentalInfo = patDepartmentalInfo;
		this.casualtyDoctor = casualtyDoctor;
		this.unicodeFname = unicodeFname;
		this.unicodeMname = unicodeMname;
		this.unicodeLname = unicodeLname;
		this.unicodeFathersName = unicodeFathersName;
		this.unicodeMothersName = unicodeMothersName;
		this.permDistCode = permDistCode;
		this.isDeath = isDeath;
		this.bloodGroup = bloodGroup;
		this.alternateRegNo = alternateRegNo;
		this.hl7Update = hl7Update;
		this.icdO = icdO;
		this.lastDiagnosis = lastDiagnosis;
		this.pAliasName = pAliasName;
		this.icdDiagnosisDetail = icdDiagnosisDetail;
		this.ehrNo = ehrNo;
		this.lastVisitedDeptId = lastVisitedDeptId;
		this.lastVisitedDeptName = lastVisitedDeptName;
		this.lastVisitedUnitId = lastVisitedUnitId;
		this.lastVisitedUnitName = lastVisitedUnitName;
		this.lastVisitedWardId = lastVisitedWardId;
		this.lastVisitedWardName = lastVisitedWardName;
		this.lastVisitedClinicId = lastVisitedClinicId;
		this.lastVisitedClinicName = lastVisitedClinicName;
		this.lastVisitedDeptRegNo = lastVisitedDeptRegNo;
		this.lastVisitedClinicRegNo = lastVisitedClinicRegNo;
		this.lastVisitedPAge = lastVisitedPAge;
		this.lastVisitedPAgeEntryDate = lastVisitedPAgeEntryDate;
		this.lastVisitedProcessStepId = lastVisitedProcessStepId;
		this.pSubOldCatId = pSubOldCatId;
		this.snomedCtConceptId = snomedCtConceptId;
		this.snomedCtTermDesc = snomedCtTermDesc;
		this.lastBillingCatUpdated = lastBillingCatUpdated;
		this.updatedDate = updatedDate;
		this.maskedAadhaar = maskedAadhaar;
		this.authorizationNo = authorizationNo;
		this.authorizationCat = authorizationCat;
		this.authorizationDays = authorizationDays;
		this.schemeCode = schemeCode;
		this.approvalNo = approvalNo;
		this.schemeId = schemeId;
		this.schemeName = schemeName;
		this.txtExtUhid = txtExtUhid;
		this.rationCardType = rationCardType;
		this.prScode = prScode;
		this.presDistCode = presDistCode;
		this.nationalHealthId = nationalHealthId;
		this.nationalHealthIdNo = nationalHealthIdNo;
		this.isDrugAvailed = isDrugAvailed;
		this.cghsPension = cghsPension;
		this.cghsPensionCardValidity = cghsPensionCardValidity;
		this.regNo2 = regNo2;
		this.pVisitNo = pVisitNo;
		this.visitDate = visitDate;
		this.processStepId = processStepId;
		this.deptId = deptId;
		this.unitId = unitId;
		this.pAge = pAge;
		this.pCatId2 = pCatId2;
		this.pSubCatId2 = pSubCatId2;
		this.pDisease = pDisease;
		this.userId2 = userId2;
		this.roomId = roomId;
		this.splClinicId = splClinicId;
		this.queueNo = queueNo;
		this.patientId2 = patientId2;
		this.cghsCardNo = cghsCardNo;
		this.clinicId = clinicId;
		this.dailyOpdNo = dailyOpdNo;
		this.shiftId = shiftId;
		this.tempOldSwRegNo = tempOldSwRegNo;
		this.opdSlipDate = opdSlipDate;
		this.pContactNo = pContactNo;
		this.pEmail = pEmail;
		this.pMobileNo2 = pMobileNo2;
		this.hospitalId2 = hospitalId2;
		this.isCasualty = isCasualty;
		this.sportsName = sportsName;
		this.sportsCode = sportsCode;
		this.depContextVisitNo = depContextVisitNo;
		this.occupationId = occupationId;
		this.incomeMonthlyYearly = incomeMonthlyYearly;
		this.income = income;
		this.deptRegNo = deptRegNo;
		this.isApp = isApp;
		this.counterId = counterId;
		this.entFrm = entFrm;
		this.feeCollected = feeCollected;
		this.feeAmount = feeAmount;
		this.bplVerifiedBy = bplVerifiedBy;
		this.jailDetails = jailDetails;
		this.othersDetails = othersDetails;
		this.doctorId = doctorId;
		this.unknownPatient = unknownPatient;
		this.broughtBy = broughtBy;
		this.policeStation = policeStation;
		this.isRef = isRef;
		this.appointmentId = appointmentId;
		this.broughtByCategory = broughtByCategory;
		this.cmoName = cmoName;
		this.throughApp = throughApp;
		this.delhiStayYear = delhiStayYear;
		this.delhiStayMonths = delhiStayMonths;
		this.fileStatus = fileStatus;
		this.maritalStatus = maritalStatus;
		this.cardType = cardType;
		this.srDoctorName = srDoctorName;
		this.clinicRegNo = clinicRegNo;
		this.srRoomNo = srRoomNo;
		this.assignedDayId = assignedDayId;
		this.patMlcNo = patMlcNo;
		this.billingSubCatDetail = billingSubCatDetail;
		this.billingSubCategory = billingSubCategory;
		this.displayAddInfoDesc = displayAddInfoDesc;
		this.displayUnitIncharge = displayUnitIncharge;
		this.clinicContextVisitNo = clinicContextVisitNo;
		this.dailyClinicQueueNo = dailyClinicQueueNo;
		this.provisionDiagnosis = provisionDiagnosis;
		this.isAborted = isAborted;
		this.ehsBenId = ehsBenId;
		this.isUploadedIrch = isUploadedIrch;
		this.transactionId = transactionId;
		this.transactionDate = transactionDate;
		this.transactionAmount = transactionAmount;
		this.srDocId = srDocId;
		this.isPaidRemark = isPaidRemark;
		this.patIsRedistributed = patIsRedistributed;
		this.patRedistributedDocId = patRedistributedDocId;
		this.isEcgPaid = isEcgPaid;
		this.ecgFeeAmount = ecgFeeAmount;
		this.patRedistributedDeptUnitClinicRoomDocId = patRedistributedDeptUnitClinicRoomDocId;
		this.gkNo = gkNo;
		this.isSendToEhr = isSendToEhr;
		this.pvdSnomedCtConceptId = pvdSnomedCtConceptId;
		this.pvdSnomedCtTermDesc = pvdSnomedCtTermDesc;
		this.lastBillCatUpdateOn = lastBillCatUpdateOn;
		this.consultantTime = consultantTime;
		this.mlcType = mlcType;
		this.queueStatus = queueStatus;
		this.queueNoNfp = queueNoNfp;
		this.queueIndex = queueIndex;
		this.tranId = tranId;
		this.txtEhsNo = txtEhsNo;
		this.appTimeStr = appTimeStr;
		this.appType = appType;
		this.nationalHealthId2 = nationalHealthId2;
		this.nationalHealthIdNo2 = nationalHealthIdNo2;
		this.healthId = healthId;
		this.healthIdNo = healthIdNo;
		this.hl7Update2 = hl7Update2;
		this.cghsPension2 = cghsPension2;
		this.cghsPensionCardValidity2 = cghsPensionCardValidity2;
	}
    
	
    
    
    
}
