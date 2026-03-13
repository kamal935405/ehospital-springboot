package com.EhospitalApp.models;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


//@Entity
//@Table(name = "appointment_request_tmp", schema = "appointment")
public class AppointmentRequestTmp {
	
	@Id
    @Column(name = "appointment_id", nullable = false, precision = 19)
    private BigDecimal appointmentId;

    @Column(name = "reg_no", length = 20)
    private String regNo;

    @Column(name = "uid", precision = 19)
    private BigDecimal uid;

    @Column(name = "patient_name")
    private String patientName;

    @Column(name = "gender")
    private Short gender;

    @Column(name = "p_address")
    private String pAddress;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "p_age", length = 30)
    private String pAge;

    @Column(name = "state_code")
    private Short stateCode;

    @Column(name = "country_code")
    private Short countryCode;

    @Column(name = "mobile_no", length = 14)
    private String mobileNo;

    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "billing_type")
    private Short billingType = 1;

    @Column(name = "religion")
    private Short religion = 3;

    @Column(name = "req_mode", length = 15)
    private String reqMode;

    @Column(name = "pref_date")
    private LocalDate prefDate;

    @Column(name = "app_date")
    private LocalDate appDate;

    @Column(name = "app_time")
    private LocalTime appTime;

    @Column(name = "app_status")
    private Short appStatus;

    @Column(name = "hospital_id", nullable = false)
    private Short hospitalId;

    @Column(name = "dept_id")
    private Short deptId;

    @Column(name = "doctor_id")
    private Integer doctorId;

    @Column(name = "doctor_name", length = 150)
    private String doctorName;

    @Column(name = "shift_id")
    private Short shiftId;

    @Column(name = "remarks", length = 100)
    private String remarks;

    @Column(name = "req_date")
    private LocalDate reqDate;

    @Column(name = "modify_date")
    private LocalDate modifyDate;

    @Column(name = "is_attended")
    private Short isAttended = 0;

    @Column(name = "is_cancelled")
    private Short isCancelled = 0;

    @Column(name = "daily_dept_doct_slno", nullable = false)
    private Integer dailyDeptDoctSlno = 0;

    @Column(name = "ent_from", length = 50)
    private String entFrom;

    @Column(name = "confirm_by")
    private Integer confirmBy;

    @Column(name = "comfirm_app_date")
    private Instant comfirmAppDate;

    @Column(name = "ent_by", nullable = false)
    private Integer entBy = 0;

    @Column(name = "request_id", nullable = false, precision = 18)
    private BigDecimal requestId = BigDecimal.ZERO;

    @Column(name = "request_year", nullable = false)
    private Integer requestYear = 0;

    @Column(name = "web_uid", nullable = false, precision = 19)
    private BigDecimal webUid = BigDecimal.ZERO;

    @Column(name = "reg_done", length = 2)
    private String regDone = "N";

    @Column(name = "reg_date")
    private Instant regDate;

    @Column(name = "fathers_name", length = 150)
    private String fathersName;

    @Column(name = "mothers_name", length = 150)
    private String mothersName;

    @Column(name = "guardian_rel", length = 20)
    private String guardianRel;

    @Column(name = "app_time_str", length = 25)
    private String appTimeStr;

    @Column(name = "cghscardno", length = 100)
    private String cghscardno;

    @Column(name = "fee_collected")
    private Integer feeCollected = 0;

    @Column(name = "fee_amount", precision = 6, scale = 2, nullable = false)
    private BigDecimal feeAmount = BigDecimal.ZERO;

    @Column(name = "bpl_verified_by", length = 50)
    private String bplVerifiedBy;

    @Column(name = "jail_details", length = 50)
    private String jailDetails;

    @Column(name = "others_details", length = 50)
    private String othersDetails;

    @Column(name = "counter_id", nullable = false)
    private Integer counterId = 0;

    @Column(name = "is_new_patient", nullable = false)
    private Integer isNewPatient = 0;

    @Column(name = "daily_doct_slno")
    private Integer dailyDoctSlno;

    @Column(name = "is_autodoc")
    private Short isAutodoc = 0;

    @Column(name = "clinic_id", nullable = false)
    private Integer clinicId = 0;

    @Column(name = "today_appointment")
    private Short todayAppointment = 0;

    @Column(name = "is_with_uhid")
    private Short isWithUhid = 0;

    @Column(name = "pat_room_id")
    private Integer patRoomId = 0;

    @Column(name = "pat_unit_id")
    private Integer patUnitId = 0;

    @Column(name = "backlog_update")
    private Instant backlogUpdate;

    @Column(name = "dept_reg_no", precision = 15)
    private BigDecimal deptRegNo = BigDecimal.ZERO;

    @Column(name = "entry_time")
    private Instant entryTime;

    @Column(name = "entry_source")
    private Short entrySource;

    @Column(name = "is_sms_send")
    private Integer isSmsSend = 0;

    @Column(name = "birth_order")
    private Integer birthOrder;

    @Column(name = "parity")
    private Integer parity;

    @Column(name = "gravida")
    private Integer gravida;

    @Column(name = "pregnancy_indicator")
    private Integer pregnancyIndicator;

    @Column(name = "duration_of_pregnancy")
    private Integer durationOfPregnancy;

    @Column(name = "prv_reg_no")
    private String prvRegNo;

    @Column(name = "irch_no")
    private String irchNo;

    @Column(name = "irch_clinic_no")
    private String irchClinicNo;

    @Column(name = "clinic_reg_no", length = 60)
    private String clinicRegNo;

    @Column(name = "ctvs_no", length = 60)
    private String ctvsNo;

    @Column(name = "ref_ehs_no")
    private String refEhsNo;

    @Column(name = "gk_no")
    private String gkNo;

    @Column(name = "verified_remarks")
    private String verifiedRemarks;

    @Column(name = "unicode_fname", length = 30)
    private String unicodeFname;

    @Column(name = "unicode_mname", length = 30)
    private String unicodeMname;

    @Column(name = "unicode_lname", length = 30)
    private String unicodeLname;

    @Column(name = "unicode_fathers_name", length = 150)
    private String unicodeFathersName;

    @Column(name = "app_spl_ttype")
    private Integer appSplTtype = 0;

    @Column(name = "app_type")
    private Integer appType = 0;

    @Column(name = "txt_app_remarks_det")
    private String txtAppRemarksDet;

    @Column(name = "ref_dept")
    private String refDept;

    @Column(name = "ref_reg_no")
    private String refRegNo;

    @Column(name = "ref_date")
    private LocalDate refDate;

    @Column(name = "is_prioritys_spclappt")
    private Integer isPrioritysSpclappt = 0;

    @Column(name = "national_health_id", length = 50)
    private String nationalHealthId;

    @Column(name = "national_health_id_no", length = 50)
    private String nationalHealthIdNo;

	public BigDecimal getAppointmentId() {
		return appointmentId;
	}

	public void setAppointmentId(BigDecimal appointmentId) {
		this.appointmentId = appointmentId;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public BigDecimal getUid() {
		return uid;
	}

	public void setUid(BigDecimal uid) {
		this.uid = uid;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public Short getGender() {
		return gender;
	}

	public void setGender(Short gender) {
		this.gender = gender;
	}

	public String getpAddress() {
		return pAddress;
	}

	public void setpAddress(String pAddress) {
		this.pAddress = pAddress;
	}

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getpAge() {
		return pAge;
	}

	public void setpAge(String pAge) {
		this.pAge = pAge;
	}

	public Short getStateCode() {
		return stateCode;
	}

	public void setStateCode(Short stateCode) {
		this.stateCode = stateCode;
	}

	public Short getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(Short countryCode) {
		this.countryCode = countryCode;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Short getBillingType() {
		return billingType;
	}

	public void setBillingType(Short billingType) {
		this.billingType = billingType;
	}

	public Short getReligion() {
		return religion;
	}

	public void setReligion(Short religion) {
		this.religion = religion;
	}

	public String getReqMode() {
		return reqMode;
	}

	public void setReqMode(String reqMode) {
		this.reqMode = reqMode;
	}

	public LocalDate getPrefDate() {
		return prefDate;
	}

	public void setPrefDate(LocalDate prefDate) {
		this.prefDate = prefDate;
	}

	public LocalDate getAppDate() {
		return appDate;
	}

	public void setAppDate(LocalDate appDate) {
		this.appDate = appDate;
	}

	public LocalTime getAppTime() {
		return appTime;
	}

	public void setAppTime(LocalTime appTime) {
		this.appTime = appTime;
	}

	public Short getAppStatus() {
		return appStatus;
	}

	public void setAppStatus(Short appStatus) {
		this.appStatus = appStatus;
	}

	public Short getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Short hospitalId) {
		this.hospitalId = hospitalId;
	}

	public Short getDeptId() {
		return deptId;
	}

	public void setDeptId(Short deptId) {
		this.deptId = deptId;
	}

	public Integer getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(Integer doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public Short getShiftId() {
		return shiftId;
	}

	public void setShiftId(Short shiftId) {
		this.shiftId = shiftId;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public LocalDate getReqDate() {
		return reqDate;
	}

	public void setReqDate(LocalDate reqDate) {
		this.reqDate = reqDate;
	}

	public LocalDate getModifyDate() {
		return modifyDate;
	}

	public void setModifyDate(LocalDate modifyDate) {
		this.modifyDate = modifyDate;
	}

	public Short getIsAttended() {
		return isAttended;
	}

	public void setIsAttended(Short isAttended) {
		this.isAttended = isAttended;
	}

	public Short getIsCancelled() {
		return isCancelled;
	}

	public void setIsCancelled(Short isCancelled) {
		this.isCancelled = isCancelled;
	}

	public Integer getDailyDeptDoctSlno() {
		return dailyDeptDoctSlno;
	}

	public void setDailyDeptDoctSlno(Integer dailyDeptDoctSlno) {
		this.dailyDeptDoctSlno = dailyDeptDoctSlno;
	}

	public String getEntFrom() {
		return entFrom;
	}

	public void setEntFrom(String entFrom) {
		this.entFrom = entFrom;
	}

	public Integer getConfirmBy() {
		return confirmBy;
	}

	public void setConfirmBy(Integer confirmBy) {
		this.confirmBy = confirmBy;
	}

	public Instant getComfirmAppDate() {
		return comfirmAppDate;
	}

	public void setComfirmAppDate(Instant comfirmAppDate) {
		this.comfirmAppDate = comfirmAppDate;
	}

	public Integer getEntBy() {
		return entBy;
	}

	public void setEntBy(Integer entBy) {
		this.entBy = entBy;
	}

	public BigDecimal getRequestId() {
		return requestId;
	}

	public void setRequestId(BigDecimal requestId) {
		this.requestId = requestId;
	}

	public Integer getRequestYear() {
		return requestYear;
	}

	public void setRequestYear(Integer requestYear) {
		this.requestYear = requestYear;
	}

	public BigDecimal getWebUid() {
		return webUid;
	}

	public void setWebUid(BigDecimal webUid) {
		this.webUid = webUid;
	}

	public String getRegDone() {
		return regDone;
	}

	public void setRegDone(String regDone) {
		this.regDone = regDone;
	}

	public Instant getRegDate() {
		return regDate;
	}

	public void setRegDate(Instant regDate) {
		this.regDate = regDate;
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

	public String getAppTimeStr() {
		return appTimeStr;
	}

	public void setAppTimeStr(String appTimeStr) {
		this.appTimeStr = appTimeStr;
	}

	public String getCghscardno() {
		return cghscardno;
	}

	public void setCghscardno(String cghscardno) {
		this.cghscardno = cghscardno;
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

	public Integer getCounterId() {
		return counterId;
	}

	public void setCounterId(Integer counterId) {
		this.counterId = counterId;
	}

	public Integer getIsNewPatient() {
		return isNewPatient;
	}

	public void setIsNewPatient(Integer isNewPatient) {
		this.isNewPatient = isNewPatient;
	}

	public Integer getDailyDoctSlno() {
		return dailyDoctSlno;
	}

	public void setDailyDoctSlno(Integer dailyDoctSlno) {
		this.dailyDoctSlno = dailyDoctSlno;
	}

	public Short getIsAutodoc() {
		return isAutodoc;
	}

	public void setIsAutodoc(Short isAutodoc) {
		this.isAutodoc = isAutodoc;
	}

	public Integer getClinicId() {
		return clinicId;
	}

	public void setClinicId(Integer clinicId) {
		this.clinicId = clinicId;
	}

	public Short getTodayAppointment() {
		return todayAppointment;
	}

	public void setTodayAppointment(Short todayAppointment) {
		this.todayAppointment = todayAppointment;
	}

	public Short getIsWithUhid() {
		return isWithUhid;
	}

	public void setIsWithUhid(Short isWithUhid) {
		this.isWithUhid = isWithUhid;
	}

	public Integer getPatRoomId() {
		return patRoomId;
	}

	public void setPatRoomId(Integer patRoomId) {
		this.patRoomId = patRoomId;
	}

	public Integer getPatUnitId() {
		return patUnitId;
	}

	public void setPatUnitId(Integer patUnitId) {
		this.patUnitId = patUnitId;
	}

	public Instant getBacklogUpdate() {
		return backlogUpdate;
	}

	public void setBacklogUpdate(Instant backlogUpdate) {
		this.backlogUpdate = backlogUpdate;
	}

	public BigDecimal getDeptRegNo() {
		return deptRegNo;
	}

	public void setDeptRegNo(BigDecimal deptRegNo) {
		this.deptRegNo = deptRegNo;
	}

	public Instant getEntryTime() {
		return entryTime;
	}

	public void setEntryTime(Instant entryTime) {
		this.entryTime = entryTime;
	}

	public Short getEntrySource() {
		return entrySource;
	}

	public void setEntrySource(Short entrySource) {
		this.entrySource = entrySource;
	}

	public Integer getIsSmsSend() {
		return isSmsSend;
	}

	public void setIsSmsSend(Integer isSmsSend) {
		this.isSmsSend = isSmsSend;
	}

	public Integer getBirthOrder() {
		return birthOrder;
	}

	public void setBirthOrder(Integer birthOrder) {
		this.birthOrder = birthOrder;
	}

	public Integer getParity() {
		return parity;
	}

	public void setParity(Integer parity) {
		this.parity = parity;
	}

	public Integer getGravida() {
		return gravida;
	}

	public void setGravida(Integer gravida) {
		this.gravida = gravida;
	}

	public Integer getPregnancyIndicator() {
		return pregnancyIndicator;
	}

	public void setPregnancyIndicator(Integer pregnancyIndicator) {
		this.pregnancyIndicator = pregnancyIndicator;
	}

	public Integer getDurationOfPregnancy() {
		return durationOfPregnancy;
	}

	public void setDurationOfPregnancy(Integer durationOfPregnancy) {
		this.durationOfPregnancy = durationOfPregnancy;
	}

	public String getPrvRegNo() {
		return prvRegNo;
	}

	public void setPrvRegNo(String prvRegNo) {
		this.prvRegNo = prvRegNo;
	}

	public String getIrchNo() {
		return irchNo;
	}

	public void setIrchNo(String irchNo) {
		this.irchNo = irchNo;
	}

	public String getIrchClinicNo() {
		return irchClinicNo;
	}

	public void setIrchClinicNo(String irchClinicNo) {
		this.irchClinicNo = irchClinicNo;
	}

	public String getClinicRegNo() {
		return clinicRegNo;
	}

	public void setClinicRegNo(String clinicRegNo) {
		this.clinicRegNo = clinicRegNo;
	}

	public String getCtvsNo() {
		return ctvsNo;
	}

	public void setCtvsNo(String ctvsNo) {
		this.ctvsNo = ctvsNo;
	}

	public String getRefEhsNo() {
		return refEhsNo;
	}

	public void setRefEhsNo(String refEhsNo) {
		this.refEhsNo = refEhsNo;
	}

	public String getGkNo() {
		return gkNo;
	}

	public void setGkNo(String gkNo) {
		this.gkNo = gkNo;
	}

	public String getVerifiedRemarks() {
		return verifiedRemarks;
	}

	public void setVerifiedRemarks(String verifiedRemarks) {
		this.verifiedRemarks = verifiedRemarks;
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

	public Integer getAppSplTtype() {
		return appSplTtype;
	}

	public void setAppSplTtype(Integer appSplTtype) {
		this.appSplTtype = appSplTtype;
	}

	public Integer getAppType() {
		return appType;
	}

	public void setAppType(Integer appType) {
		this.appType = appType;
	}

	public String getTxtAppRemarksDet() {
		return txtAppRemarksDet;
	}

	public void setTxtAppRemarksDet(String txtAppRemarksDet) {
		this.txtAppRemarksDet = txtAppRemarksDet;
	}

	public String getRefDept() {
		return refDept;
	}

	public void setRefDept(String refDept) {
		this.refDept = refDept;
	}

	public String getRefRegNo() {
		return refRegNo;
	}

	public void setRefRegNo(String refRegNo) {
		this.refRegNo = refRegNo;
	}

	public LocalDate getRefDate() {
		return refDate;
	}

	public void setRefDate(LocalDate refDate) {
		this.refDate = refDate;
	}

	public Integer getIsPrioritysSpclappt() {
		return isPrioritysSpclappt;
	}

	public void setIsPrioritysSpclappt(Integer isPrioritysSpclappt) {
		this.isPrioritysSpclappt = isPrioritysSpclappt;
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
	
	

}
