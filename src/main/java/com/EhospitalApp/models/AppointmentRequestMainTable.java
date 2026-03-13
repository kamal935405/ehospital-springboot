package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "appointment_request", schema = "appointment")
public class AppointmentRequestMainTable {

    @Id
    @Column(name = "appointment_id")
    private BigDecimal appointmentId;

    @Column(name = "reg_no")
    private String regNo;

    @Column(name = "uid")
    private BigDecimal uid;

    @Column(name = "patient_name")
    private String patientName;

    @Column(name = "gender")
    private Short gender;

    @Column(name = "p_address")
    private String pAddress;

    @Column(name = "dob")
    private LocalDate dob;

    @Column(name = "p_age")
    private String pAge;

    @Column(name = "state_code")
    private Short stateCode;

    @Column(name = "country_code")
    private Short countryCode;

    @Column(name = "mobile_no")
    private String mobileNo;

    @Column(name = "email")
    private String email;

    @Column(name = "billing_type")
    private Short billingType;

    @Column(name = "religion")
    private Short religion;

    @Column(name = "req_mode")
    private String reqMode;

    @Column(name = "pref_date")
    private LocalDate prefDate;

    @Column(name = "app_date")
    private LocalDate appDate;

    @Column(name = "app_time")
    private LocalTime appTime;

    @Column(name = "app_status")
    private Short appStatus;

    @Column(name = "hospital_id")
    private Short hospitalId;

    @Column(name = "dept_id")
    private Short deptId;

    @Column(name = "doctor_id")
    private Integer doctorId;

    @Column(name = "doctor_name")
    private String doctorName;

    @Column(name = "shift_id")
    private Short shiftId;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "req_date")
    private LocalDate reqDate;

    @Column(name = "modify_date")
    private LocalDate modifyDate;

    @Column(name = "is_attended")
    private Short isAttended;

    @Column(name = "is_cancelled")
    private Short isCancelled;

    @Column(name = "daily_dept_doct_slno")
    private Integer dailyDeptDoctSlno;

    @Column(name = "ent_from")
    private String entFrom;

    @Column(name = "confirm_by")
    private Integer confirmBy;

    @Column(name = "comfirm_app_date")
    private LocalDateTime confirmAppDate;

    @Column(name = "ent_by")
    private Integer entBy;

    @Column(name = "request_id")
    private BigDecimal requestId;

    @Column(name = "request_year")
    private Integer requestYear;

    @Column(name = "web_uid")
    private BigDecimal webUid;

    @Column(name = "reg_done")
    private String regDone;

    @Column(name = "reg_date")
    private LocalDateTime regDate;

    @Column(name = "fathers_name")
    private String fathersName;

    @Column(name = "mothers_name")
    private String mothersName;

    @Column(name = "guardian_rel")
    private String guardianRel;

    @Column(name = "app_time_str")
    private String appTimeStr;

    @Column(name = "cghscardno")
    private String cghsCardNo;

    @Column(name = "fee_collected")
    private Integer feeCollected;

    @Column(name = "fee_amount")
    private BigDecimal feeAmount;

    @Column(name = "bpl_verified_by")
    private String bplVerifiedBy;

    @Column(name = "jail_details")
    private String jailDetails;

    @Column(name = "others_details")
    private String othersDetails;

    @Column(name = "counter_id")
    private Integer counterId;

    @Column(name = "is_new_patient")
    private Integer isNewPatient;

    @Column(name = "daily_doct_slno")
    private Integer dailyDoctSlno;

    @Column(name = "is_autodoc")
    private Short isAutodoc;

    @Column(name = "clinic_id")
    private Integer clinicId;

    @Column(name = "today_appointment")
    private Short todayAppointment;

    @Column(name = "is_with_uhid")
    private Short isWithUhid;

    @Column(name = "pat_room_id")
    private Integer patRoomId;

    @Column(name = "pat_unit_id")
    private Integer patUnitId;

    @Column(name = "backlog_update")
    private LocalDateTime backlogUpdate;

    @Column(name = "dept_reg_no")
    private BigDecimal deptRegNo;

    @Column(name = "entry_time")
    private LocalDateTime entryTime;

    @Column(name = "entry_source")
    private Short entrySource;

    @Column(name = "is_sms_send")
    private Integer isSmsSend;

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

    @Column(name = "is_email_send_to_doc")
    private Integer isEmailSendToDoc;

    @Column(name = "prv_reg_no")
    private String prvRegNo;

    @Column(name = "canceled_by")
    private Integer canceledBy;

    @Column(name = "app_slot_type")
    private String appSlotType;

    @Column(name = "app_slot_details")
    private String appSlotDetails;

    @Column(name = "procedure_id")
    private Integer procedureId;

    @Column(name = "procedure_slno")
    private Integer procedureSlno;

    @Column(name = "procedure_start_time")
    private LocalTime procedureStartTime;

    @Column(name = "procedure_end_time")
    private LocalTime procedureEndTime;

    @Column(name = "is_ehs_patient")
    private Boolean isEhsPatient;

    @Column(name = "irch_no")
    private String irchNo;

    @Column(name = "irch_clinic_no")
    private String irchClinicNo;

    @Column(name = "transaction_id")
    private String transactionId;

    @Column(name = "transaction_date")
    private LocalDate transactionDate;

    @Column(name = "transaction_amount")
    private BigDecimal transactionAmount;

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

	public LocalDateTime getConfirmAppDate() {
		return confirmAppDate;
	}

	public void setConfirmAppDate(LocalDateTime confirmAppDate) {
		this.confirmAppDate = confirmAppDate;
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

	public LocalDateTime getRegDate() {
		return regDate;
	}

	public void setRegDate(LocalDateTime regDate) {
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

	public String getCghsCardNo() {
		return cghsCardNo;
	}

	public void setCghsCardNo(String cghsCardNo) {
		this.cghsCardNo = cghsCardNo;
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

	public LocalDateTime getBacklogUpdate() {
		return backlogUpdate;
	}

	public void setBacklogUpdate(LocalDateTime backlogUpdate) {
		this.backlogUpdate = backlogUpdate;
	}

	public BigDecimal getDeptRegNo() {
		return deptRegNo;
	}

	public void setDeptRegNo(BigDecimal deptRegNo) {
		this.deptRegNo = deptRegNo;
	}

	public LocalDateTime getEntryTime() {
		return entryTime;
	}

	public void setEntryTime(LocalDateTime entryTime) {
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

	public Integer getIsEmailSendToDoc() {
		return isEmailSendToDoc;
	}

	public void setIsEmailSendToDoc(Integer isEmailSendToDoc) {
		this.isEmailSendToDoc = isEmailSendToDoc;
	}

	public String getPrvRegNo() {
		return prvRegNo;
	}

	public void setPrvRegNo(String prvRegNo) {
		this.prvRegNo = prvRegNo;
	}

	public Integer getCanceledBy() {
		return canceledBy;
	}

	public void setCanceledBy(Integer canceledBy) {
		this.canceledBy = canceledBy;
	}

	public String getAppSlotType() {
		return appSlotType;
	}

	public void setAppSlotType(String appSlotType) {
		this.appSlotType = appSlotType;
	}

	public String getAppSlotDetails() {
		return appSlotDetails;
	}

	public void setAppSlotDetails(String appSlotDetails) {
		this.appSlotDetails = appSlotDetails;
	}

	public Integer getProcedureId() {
		return procedureId;
	}

	public void setProcedureId(Integer procedureId) {
		this.procedureId = procedureId;
	}

	public Integer getProcedureSlno() {
		return procedureSlno;
	}

	public void setProcedureSlno(Integer procedureSlno) {
		this.procedureSlno = procedureSlno;
	}

	public LocalTime getProcedureStartTime() {
		return procedureStartTime;
	}

	public void setProcedureStartTime(LocalTime procedureStartTime) {
		this.procedureStartTime = procedureStartTime;
	}

	public LocalTime getProcedureEndTime() {
		return procedureEndTime;
	}

	public void setProcedureEndTime(LocalTime procedureEndTime) {
		this.procedureEndTime = procedureEndTime;
	}

	public Boolean getIsEhsPatient() {
		return isEhsPatient;
	}

	public void setIsEhsPatient(Boolean isEhsPatient) {
		this.isEhsPatient = isEhsPatient;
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

	public AppointmentRequestMainTable() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "AppointmentRequestMainTable [appointmentId=" + appointmentId + ", regNo=" + regNo + ", uid=" + uid
				+ ", patientName=" + patientName + ", gender=" + gender + ", pAddress=" + pAddress + ", dob=" + dob
				+ ", pAge=" + pAge + ", stateCode=" + stateCode + ", countryCode=" + countryCode + ", mobileNo="
				+ mobileNo + ", email=" + email + ", billingType=" + billingType + ", religion=" + religion
				+ ", reqMode=" + reqMode + ", prefDate=" + prefDate + ", appDate=" + appDate + ", appTime=" + appTime
				+ ", appStatus=" + appStatus + ", hospitalId=" + hospitalId + ", deptId=" + deptId + ", doctorId="
				+ doctorId + ", doctorName=" + doctorName + ", shiftId=" + shiftId + ", remarks=" + remarks
				+ ", reqDate=" + reqDate + ", modifyDate=" + modifyDate + ", isAttended=" + isAttended
				+ ", isCancelled=" + isCancelled + ", dailyDeptDoctSlno=" + dailyDeptDoctSlno + ", entFrom=" + entFrom
				+ ", confirmBy=" + confirmBy + ", confirmAppDate=" + confirmAppDate + ", entBy=" + entBy
				+ ", requestId=" + requestId + ", requestYear=" + requestYear + ", webUid=" + webUid + ", regDone="
				+ regDone + ", regDate=" + regDate + ", fathersName=" + fathersName + ", mothersName=" + mothersName
				+ ", guardianRel=" + guardianRel + ", appTimeStr=" + appTimeStr + ", cghsCardNo=" + cghsCardNo
				+ ", feeCollected=" + feeCollected + ", feeAmount=" + feeAmount + ", bplVerifiedBy=" + bplVerifiedBy
				+ ", jailDetails=" + jailDetails + ", othersDetails=" + othersDetails + ", counterId=" + counterId
				+ ", isNewPatient=" + isNewPatient + ", dailyDoctSlno=" + dailyDoctSlno + ", isAutodoc=" + isAutodoc
				+ ", clinicId=" + clinicId + ", todayAppointment=" + todayAppointment + ", isWithUhid=" + isWithUhid
				+ ", patRoomId=" + patRoomId + ", patUnitId=" + patUnitId + ", backlogUpdate=" + backlogUpdate
				+ ", deptRegNo=" + deptRegNo + ", entryTime=" + entryTime + ", entrySource=" + entrySource
				+ ", isSmsSend=" + isSmsSend + ", birthOrder=" + birthOrder + ", parity=" + parity + ", gravida="
				+ gravida + ", pregnancyIndicator=" + pregnancyIndicator + ", durationOfPregnancy="
				+ durationOfPregnancy + ", isEmailSendToDoc=" + isEmailSendToDoc + ", prvRegNo=" + prvRegNo
				+ ", canceledBy=" + canceledBy + ", appSlotType=" + appSlotType + ", appSlotDetails=" + appSlotDetails
				+ ", procedureId=" + procedureId + ", procedureSlno=" + procedureSlno + ", procedureStartTime="
				+ procedureStartTime + ", procedureEndTime=" + procedureEndTime + ", isEhsPatient=" + isEhsPatient
				+ ", irchNo=" + irchNo + ", irchClinicNo=" + irchClinicNo + ", transactionId=" + transactionId
				+ ", transactionDate=" + transactionDate + ", transactionAmount=" + transactionAmount + "]";
	}

   
}

