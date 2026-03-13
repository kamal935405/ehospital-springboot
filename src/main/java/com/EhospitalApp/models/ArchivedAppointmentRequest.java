package com.EhospitalApp.models;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;

import jakarta.persistence.*;

@Entity
@Table(name = "appointment_request", schema = "archive")
public class ArchivedAppointmentRequest {
	
	
	@Id
    @Column(name = "appointment_id")
    private BigDecimal appointmentId;
	
	
	    @Column(name = "hospital_id")
	    private Short hospitalId;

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
	    private Date dob;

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
	    private Date prefDate;

	    @Column(name = "app_date")
	    private Date appDate;

	    @Column(name = "app_time")
	    private Time appTime;

	    @Column(name = "app_status")
	    private Short appStatus;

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
	    private Date reqDate;

	    @Column(name = "modify_date")
	    private Date modifyDate;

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
	    private Timestamp confirmAppDate;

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
	    private Timestamp regDate;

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
	    private Timestamp backlogUpdate;

	    @Column(name = "dept_reg_no")
	    private BigDecimal deptRegNo;

	    @Column(name = "entry_time")
	    private Timestamp entryTime;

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
	    private Time procedureStartTime;

	    @Column(name = "procedure_end_time")
	    private Time procedureEndTime;

	    @Column(name = "is_ehs_patient")
	    private Boolean isEhsPatient;

	    @Column(name = "irch_no")
	    private String irchNo;

	    @Column(name = "irch_clinic_no")
	    private String irchClinicNo;

	    @Column(name = "transaction_id")
	    private String transactionId;

	    @Column(name = "transaction_date")
	    private Date transactionDate;

	    @Column(name = "transaction_amount")
	    private BigDecimal transactionAmount;

	    @Column(name = "reg_no_portal")
	    private String regNoPortal;

	    @Column(name = "dept_regno_portal")
	    private String deptRegnoPortal;

	    @Column(name = "ref_hospital")
	    private String refHospital;

	    @Column(name = "dept_queue_no")
	    private BigDecimal deptQueueNo;

	    @Column(name = "web_entry_source")
	    private Integer webEntrySource;

	    @Column(name = "aadhaar_id")
	    private BigDecimal aadhaarId;

	    @Column(name = "clinic_reg_no")
	    private String clinicRegNo;

	    @Column(name = "req_mode_int")
	    private Integer reqModeInt;

	    @Column(name = "ctvs_no")
	    private String ctvsNo;

	    @Column(name = "is_rescheduled")
	    private Boolean isRescheduled;

	    @Column(name = "prev_appointment_id")
	    private BigDecimal prevAppointmentId;

	    @Column(name = "ref_ehs_no")
	    private String refEhsNo;

	    @Column(name = "ors_ref_no")
	    private String orsRefNo;

	    @Column(name = "p_visit_no")
	    private Integer pVisitNo;

	    @Column(name = "is_redistributed")
	    private Boolean isRedistributed;

	    @Column(name = "redistributed_doc_id")
	    private Integer redistributedDocId;

	    @Column(name = "redistributed_by")
	    private Integer redistributedBy;

	    @Column(name = "redistributed_time")
	    private Timestamp redistributedTime;

	    @Column(name = "redistribute_ent_from")
	    private String redistributeEntFrom;

	    @Column(name = "redistributed_dept_unit_clinic_room_doc_id")
	    private String redistributedDeptUnitClinicRoomDocId;

	    @Column(name = "is_known_to_patient")
	    private Boolean isKnownToPatient;

	    @Column(name = "chk_in_date")
	    private Timestamp chkInDate;

	    @Column(name = "chk_out_date")
	    private Timestamp chkOutDate;

	    @Column(name = "appointment_verified")
	    private Boolean appointmentVerified;

	    @Column(name = "verified_remarks")
	    private String verifiedRemarks;

	    @Column(name = "system_clinic_no")
	    private String systemClinicNo;

	    @Column(name = "gk_no")
	    private String gkNo;

	    @Column(name = "cancel_dt")
	    private Timestamp cancelDt;

	    @Column(name = "previous_clinic_no")
	    private String previousClinicNo;

	    @Column(name = "cancel_reason")
	    private String cancelReason;

	    @Column(name = "snomedct_concept_id")
	    private String snomedctConceptId;

	    @Column(name = "snomedct_term_desc")
	    private String snomedctTermDesc;

	    @Column(name = "is_send_to_ehr")
	    private Integer isSendToEhr;

	    @Column(name = "consultant_time")
	    private String consultantTime;

	    @Column(name = "is_tmp_confm")
	    private Integer isTmpConfm;

	    @Column(name = "app_spl_ttype")
	    private Integer appSplTType;

	    @Column(name = "app_type")
	    private Integer appType;

	    @Column(name = "txt_app_remarks_det")
	    private String txtAppRemarksDet;

	    @Column(name = "ref_dept")
	    private String refDept;

	    @Column(name = "ref_reg_no")
	    private String refRegNo;

	    @Column(name = "ref_date")
	    private Date refDate;

	    @Column(name = "unicode_fname")
	    private String unicodeFName;

	    @Column(name = "unicode_mname")
	    private String unicodeMName;

	    @Column(name = "unicode_lname")
	    private String unicodeLName;

	    @Column(name = "unicode_fathers_name")
	    private String unicodeFathersName;

	   

	    @Column(name = "queue_status")
	    private Integer queueStatus;

	    @Column(name = "queue_no_nfp")
	    private String queueNoNfp;

	    @Column(name = "queue_index")
	    private Integer queueIndex;

	    @Column(name = "is_tele_med_app")
	    private Integer isTeleMedApp;

	    @Column(name = "tele_med_status")
	    private String teleMedStatus;

	    @Column(name = "tele_med_remarks")
	    private String teleMedRemarks;

	    @Column(name = "updated_by")
	    private Integer updatedBy;

	    @Column(name = "is_overlimitslot")
	    private Short isOverLimitSlot;

	  

	    @Column(name = "national_health_id")
	    private String nationalHealthId;

	    @Column(name = "national_health_id_no")
	    private String nationalHealthIdNo;

		public ArchivedAppointmentRequest(BigDecimal appointmentId, Short hospitalId, String regNo, BigDecimal uid,
				String patientName, Short gender, String pAddress, Date dob, String pAge, Short stateCode,
				Short countryCode, String mobileNo, String email, Short billingType, Short religion, String reqMode,
				Date prefDate, Date appDate, Time appTime, Short appStatus, Short deptId, Integer doctorId,
				String doctorName, Short shiftId, String remarks, Date reqDate, Date modifyDate, Short isAttended,
				Short isCancelled, Integer dailyDeptDoctSlno, String entFrom, Integer confirmBy, Timestamp confirmAppDate,
				Integer entBy, BigDecimal requestId, Integer requestYear, BigDecimal webUid, String regDone,
				Timestamp regDate, String fathersName, String mothersName, String guardianRel, String appTimeStr,
				String cghsCardNo, Integer feeCollected, BigDecimal feeAmount, String bplVerifiedBy, String jailDetails,
				String othersDetails, Integer counterId, Integer isNewPatient, Integer dailyDoctSlno, Short isAutodoc,
				Integer clinicId, Short todayAppointment, Short isWithUhid, Integer patRoomId, Integer patUnitId,
				Timestamp backlogUpdate, BigDecimal deptRegNo, Timestamp entryTime, Short entrySource, Integer isSmsSend,
				Integer birthOrder, Integer parity, Integer gravida, Integer pregnancyIndicator,
				Integer durationOfPregnancy, Integer isEmailSendToDoc, String prvRegNo, Integer canceledBy,
				String appSlotType, String appSlotDetails, Integer procedureId, Integer procedureSlno,
				Time procedureStartTime, Time procedureEndTime, Boolean isEhsPatient, String irchNo, String irchClinicNo,
				String transactionId, Date transactionDate, BigDecimal transactionAmount, String regNoPortal,
				String deptRegnoPortal, String refHospital, BigDecimal deptQueueNo, Integer webEntrySource,
				BigDecimal aadhaarId, String clinicRegNo, Integer reqModeInt, String ctvsNo, Boolean isRescheduled,
				BigDecimal prevAppointmentId, String refEhsNo, String orsRefNo, Integer pVisitNo, Boolean isRedistributed,
				Integer redistributedDocId, Integer redistributedBy, Timestamp redistributedTime,
				String redistributeEntFrom, String redistributedDeptUnitClinicRoomDocId, Boolean isKnownToPatient,
				Timestamp chkInDate, Timestamp chkOutDate, Boolean appointmentVerified, String verifiedRemarks,
				String systemClinicNo, String gkNo, Timestamp cancelDt, String previousClinicNo, String cancelReason,
				String snomedctConceptId, String snomedctTermDesc, Integer isSendToEhr, String consultantTime,
				Integer isTmpConfm, Integer appSplTType, Integer appType, String txtAppRemarksDet, String refDept,
				String refRegNo, Date refDate, String unicodeFName, String unicodeMName, String unicodeLName,
				String unicodeFathersName, Integer configuredOldRoom, Integer queueStatus, String queueNoNfp,
				Integer queueIndex, Integer isTeleMedApp, String teleMedStatus, String teleMedRemarks, Integer updatedBy,
				Short isOverLimitSlot, Integer isPrioritysSpclappt, String nationalHealthId, String nationalHealthIdNo) {
			super();
			this.appointmentId = appointmentId;
			this.hospitalId = hospitalId;
			this.regNo = regNo;
			this.uid = uid;
			this.patientName = patientName;
			this.gender = gender;
			this.pAddress = pAddress;
			this.dob = dob;
			this.pAge = pAge;
			this.stateCode = stateCode;
			this.countryCode = countryCode;
			this.mobileNo = mobileNo;
			this.email = email;
			this.billingType = billingType;
			this.religion = religion;
			this.reqMode = reqMode;
			this.prefDate = prefDate;
			this.appDate = appDate;
			this.appTime = appTime;
			this.appStatus = appStatus;
			this.deptId = deptId;
			this.doctorId = doctorId;
			this.doctorName = doctorName;
			this.shiftId = shiftId;
			this.remarks = remarks;
			this.reqDate = reqDate;
			this.modifyDate = modifyDate;
			this.isAttended = isAttended;
			this.isCancelled = isCancelled;
			this.dailyDeptDoctSlno = dailyDeptDoctSlno;
			this.entFrom = entFrom;
			this.confirmBy = confirmBy;
			this.confirmAppDate = confirmAppDate;
			this.entBy = entBy;
			this.requestId = requestId;
			this.requestYear = requestYear;
			this.webUid = webUid;
			this.regDone = regDone;
			this.regDate = regDate;
			this.fathersName = fathersName;
			this.mothersName = mothersName;
			this.guardianRel = guardianRel;
			this.appTimeStr = appTimeStr;
			this.cghsCardNo = cghsCardNo;
			this.feeCollected = feeCollected;
			this.feeAmount = feeAmount;
			this.bplVerifiedBy = bplVerifiedBy;
			this.jailDetails = jailDetails;
			this.othersDetails = othersDetails;
			this.counterId = counterId;
			this.isNewPatient = isNewPatient;
			this.dailyDoctSlno = dailyDoctSlno;
			this.isAutodoc = isAutodoc;
			this.clinicId = clinicId;
			this.todayAppointment = todayAppointment;
			this.isWithUhid = isWithUhid;
			this.patRoomId = patRoomId;
			this.patUnitId = patUnitId;
			this.backlogUpdate = backlogUpdate;
			this.deptRegNo = deptRegNo;
			this.entryTime = entryTime;
			this.entrySource = entrySource;
			this.isSmsSend = isSmsSend;
			this.birthOrder = birthOrder;
			this.parity = parity;
			this.gravida = gravida;
			this.pregnancyIndicator = pregnancyIndicator;
			this.durationOfPregnancy = durationOfPregnancy;
			
			this.prvRegNo = prvRegNo;
			this.canceledBy = canceledBy;
			this.appSlotType = appSlotType;
			this.appSlotDetails = appSlotDetails;
			this.procedureId = procedureId;
			this.procedureSlno = procedureSlno;
			this.procedureStartTime = procedureStartTime;
			this.procedureEndTime = procedureEndTime;
			this.isEhsPatient = isEhsPatient;
			this.irchNo = irchNo;
			this.irchClinicNo = irchClinicNo;
			this.transactionId = transactionId;
			this.transactionDate = transactionDate;
			this.transactionAmount = transactionAmount;
			this.regNoPortal = regNoPortal;
			this.deptRegnoPortal = deptRegnoPortal;
			this.refHospital = refHospital;
			this.deptQueueNo = deptQueueNo;
			this.webEntrySource = webEntrySource;
			this.aadhaarId = aadhaarId;
			this.clinicRegNo = clinicRegNo;
			this.reqModeInt = reqModeInt;
			this.ctvsNo = ctvsNo;
			this.isRescheduled = isRescheduled;
			this.prevAppointmentId = prevAppointmentId;
			this.refEhsNo = refEhsNo;
			this.orsRefNo = orsRefNo;
			this.pVisitNo = pVisitNo;
			this.isRedistributed = isRedistributed;
			this.redistributedDocId = redistributedDocId;
			this.redistributedBy = redistributedBy;
			this.redistributedTime = redistributedTime;
			this.redistributeEntFrom = redistributeEntFrom;
			this.redistributedDeptUnitClinicRoomDocId = redistributedDeptUnitClinicRoomDocId;
			this.isKnownToPatient = isKnownToPatient;
			this.chkInDate = chkInDate;
			this.chkOutDate = chkOutDate;
			this.appointmentVerified = appointmentVerified;
			this.verifiedRemarks = verifiedRemarks;
			this.systemClinicNo = systemClinicNo;
			this.gkNo = gkNo;
			this.cancelDt = cancelDt;
			this.previousClinicNo = previousClinicNo;
			this.cancelReason = cancelReason;
			this.snomedctConceptId = snomedctConceptId;
			this.snomedctTermDesc = snomedctTermDesc;
			this.isSendToEhr = isSendToEhr;
			this.consultantTime = consultantTime;
			this.isTmpConfm = isTmpConfm;
			this.appSplTType = appSplTType;
			this.appType = appType;
			this.txtAppRemarksDet = txtAppRemarksDet;
			this.refDept = refDept;
			this.refRegNo = refRegNo;
			this.refDate = refDate;
			this.unicodeFName = unicodeFName;
			this.unicodeMName = unicodeMName;
			this.unicodeLName = unicodeLName;
			this.unicodeFathersName = unicodeFathersName;
			
			this.queueStatus = queueStatus;
			this.queueNoNfp = queueNoNfp;
			this.queueIndex = queueIndex;
			this.isTeleMedApp = isTeleMedApp;
			this.teleMedStatus = teleMedStatus;
			this.teleMedRemarks = teleMedRemarks;
			this.updatedBy = updatedBy;
			this.isOverLimitSlot = isOverLimitSlot;
		
			this.nationalHealthId = nationalHealthId;
			this.nationalHealthIdNo = nationalHealthIdNo;
		}

		public BigDecimal getAppointmentId() {
			return appointmentId;
		}

		public void setAppointmentId(BigDecimal appointmentId) {
			this.appointmentId = appointmentId;
		}

		public Short getHospitalId() {
			return hospitalId;
		}

		public void setHospitalId(Short hospitalId) {
			this.hospitalId = hospitalId;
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

		public Date getDob() {
			return dob;
		}

		public void setDob(Date dob) {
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

		public Date getPrefDate() {
			return prefDate;
		}

		public void setPrefDate(Date prefDate) {
			this.prefDate = prefDate;
		}

		public Date getAppDate() {
			return appDate;
		}

		public void setAppDate(Date appDate) {
			this.appDate = appDate;
		}

		public Time getAppTime() {
			return appTime;
		}

		public void setAppTime(Time appTime) {
			this.appTime = appTime;
		}

		public Short getAppStatus() {
			return appStatus;
		}

		public void setAppStatus(Short appStatus) {
			this.appStatus = appStatus;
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

		public Date getReqDate() {
			return reqDate;
		}

		public void setReqDate(Date reqDate) {
			this.reqDate = reqDate;
		}

		public Date getModifyDate() {
			return modifyDate;
		}

		public void setModifyDate(Date modifyDate) {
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

		public Timestamp getConfirmAppDate() {
			return confirmAppDate;
		}

		public void setConfirmAppDate(Timestamp confirmAppDate) {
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

		public Timestamp getRegDate() {
			return regDate;
		}

		public void setRegDate(Timestamp regDate) {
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

		public Timestamp getBacklogUpdate() {
			return backlogUpdate;
		}

		public void setBacklogUpdate(Timestamp backlogUpdate) {
			this.backlogUpdate = backlogUpdate;
		}

		public BigDecimal getDeptRegNo() {
			return deptRegNo;
		}

		public void setDeptRegNo(BigDecimal deptRegNo) {
			this.deptRegNo = deptRegNo;
		}

		public Timestamp getEntryTime() {
			return entryTime;
		}

		public void setEntryTime(Timestamp entryTime) {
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

		public Time getProcedureStartTime() {
			return procedureStartTime;
		}

		public void setProcedureStartTime(Time procedureStartTime) {
			this.procedureStartTime = procedureStartTime;
		}

		public Time getProcedureEndTime() {
			return procedureEndTime;
		}

		public void setProcedureEndTime(Time procedureEndTime) {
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

		public Date getTransactionDate() {
			return transactionDate;
		}

		public void setTransactionDate(Date transactionDate) {
			this.transactionDate = transactionDate;
		}

		public BigDecimal getTransactionAmount() {
			return transactionAmount;
		}

		public void setTransactionAmount(BigDecimal transactionAmount) {
			this.transactionAmount = transactionAmount;
		}

		public String getRegNoPortal() {
			return regNoPortal;
		}

		public void setRegNoPortal(String regNoPortal) {
			this.regNoPortal = regNoPortal;
		}

		public String getDeptRegnoPortal() {
			return deptRegnoPortal;
		}

		public void setDeptRegnoPortal(String deptRegnoPortal) {
			this.deptRegnoPortal = deptRegnoPortal;
		}

		public String getRefHospital() {
			return refHospital;
		}

		public void setRefHospital(String refHospital) {
			this.refHospital = refHospital;
		}

		public BigDecimal getDeptQueueNo() {
			return deptQueueNo;
		}

		public void setDeptQueueNo(BigDecimal deptQueueNo) {
			this.deptQueueNo = deptQueueNo;
		}

		public Integer getWebEntrySource() {
			return webEntrySource;
		}

		public void setWebEntrySource(Integer webEntrySource) {
			this.webEntrySource = webEntrySource;
		}

		public BigDecimal getAadhaarId() {
			return aadhaarId;
		}

		public void setAadhaarId(BigDecimal aadhaarId) {
			this.aadhaarId = aadhaarId;
		}

		public String getClinicRegNo() {
			return clinicRegNo;
		}

		public void setClinicRegNo(String clinicRegNo) {
			this.clinicRegNo = clinicRegNo;
		}

		public Integer getReqModeInt() {
			return reqModeInt;
		}

		public void setReqModeInt(Integer reqModeInt) {
			this.reqModeInt = reqModeInt;
		}

		public String getCtvsNo() {
			return ctvsNo;
		}

		public void setCtvsNo(String ctvsNo) {
			this.ctvsNo = ctvsNo;
		}

		public Boolean getIsRescheduled() {
			return isRescheduled;
		}

		public void setIsRescheduled(Boolean isRescheduled) {
			this.isRescheduled = isRescheduled;
		}

		public BigDecimal getPrevAppointmentId() {
			return prevAppointmentId;
		}

		public void setPrevAppointmentId(BigDecimal prevAppointmentId) {
			this.prevAppointmentId = prevAppointmentId;
		}

		public String getRefEhsNo() {
			return refEhsNo;
		}

		public void setRefEhsNo(String refEhsNo) {
			this.refEhsNo = refEhsNo;
		}

		public String getOrsRefNo() {
			return orsRefNo;
		}

		public void setOrsRefNo(String orsRefNo) {
			this.orsRefNo = orsRefNo;
		}

		public Integer getpVisitNo() {
			return pVisitNo;
		}

		public void setpVisitNo(Integer pVisitNo) {
			this.pVisitNo = pVisitNo;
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

		public Integer getRedistributedBy() {
			return redistributedBy;
		}

		public void setRedistributedBy(Integer redistributedBy) {
			this.redistributedBy = redistributedBy;
		}

		public Timestamp getRedistributedTime() {
			return redistributedTime;
		}

		public void setRedistributedTime(Timestamp redistributedTime) {
			this.redistributedTime = redistributedTime;
		}

		public String getRedistributeEntFrom() {
			return redistributeEntFrom;
		}

		public void setRedistributeEntFrom(String redistributeEntFrom) {
			this.redistributeEntFrom = redistributeEntFrom;
		}

		public String getRedistributedDeptUnitClinicRoomDocId() {
			return redistributedDeptUnitClinicRoomDocId;
		}

		public void setRedistributedDeptUnitClinicRoomDocId(String redistributedDeptUnitClinicRoomDocId) {
			this.redistributedDeptUnitClinicRoomDocId = redistributedDeptUnitClinicRoomDocId;
		}

		public Boolean getIsKnownToPatient() {
			return isKnownToPatient;
		}

		public void setIsKnownToPatient(Boolean isKnownToPatient) {
			this.isKnownToPatient = isKnownToPatient;
		}

		public Timestamp getChkInDate() {
			return chkInDate;
		}

		public void setChkInDate(Timestamp chkInDate) {
			this.chkInDate = chkInDate;
		}

		public Timestamp getChkOutDate() {
			return chkOutDate;
		}

		public void setChkOutDate(Timestamp chkOutDate) {
			this.chkOutDate = chkOutDate;
		}

		public Boolean getAppointmentVerified() {
			return appointmentVerified;
		}

		public void setAppointmentVerified(Boolean appointmentVerified) {
			this.appointmentVerified = appointmentVerified;
		}

		public String getVerifiedRemarks() {
			return verifiedRemarks;
		}

		public void setVerifiedRemarks(String verifiedRemarks) {
			this.verifiedRemarks = verifiedRemarks;
		}

		public String getSystemClinicNo() {
			return systemClinicNo;
		}

		public void setSystemClinicNo(String systemClinicNo) {
			this.systemClinicNo = systemClinicNo;
		}

		public String getGkNo() {
			return gkNo;
		}

		public void setGkNo(String gkNo) {
			this.gkNo = gkNo;
		}

		public Timestamp getCancelDt() {
			return cancelDt;
		}

		public void setCancelDt(Timestamp cancelDt) {
			this.cancelDt = cancelDt;
		}

		public String getPreviousClinicNo() {
			return previousClinicNo;
		}

		public void setPreviousClinicNo(String previousClinicNo) {
			this.previousClinicNo = previousClinicNo;
		}

		public String getCancelReason() {
			return cancelReason;
		}

		public void setCancelReason(String cancelReason) {
			this.cancelReason = cancelReason;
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

		public Integer getIsSendToEhr() {
			return isSendToEhr;
		}

		public void setIsSendToEhr(Integer isSendToEhr) {
			this.isSendToEhr = isSendToEhr;
		}

		public String getConsultantTime() {
			return consultantTime;
		}

		public void setConsultantTime(String consultantTime) {
			this.consultantTime = consultantTime;
		}

		public Integer getIsTmpConfm() {
			return isTmpConfm;
		}

		public void setIsTmpConfm(Integer isTmpConfm) {
			this.isTmpConfm = isTmpConfm;
		}

		public Integer getAppSplTType() {
			return appSplTType;
		}

		public void setAppSplTType(Integer appSplTType) {
			this.appSplTType = appSplTType;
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

		public Date getRefDate() {
			return refDate;
		}

		public void setRefDate(Date refDate) {
			this.refDate = refDate;
		}

		public String getUnicodeFName() {
			return unicodeFName;
		}

		public void setUnicodeFName(String unicodeFName) {
			this.unicodeFName = unicodeFName;
		}

		public String getUnicodeMName() {
			return unicodeMName;
		}

		public void setUnicodeMName(String unicodeMName) {
			this.unicodeMName = unicodeMName;
		}

		public String getUnicodeLName() {
			return unicodeLName;
		}

		public void setUnicodeLName(String unicodeLName) {
			this.unicodeLName = unicodeLName;
		}

		public String getUnicodeFathersName() {
			return unicodeFathersName;
		}

		public void setUnicodeFathersName(String unicodeFathersName) {
			this.unicodeFathersName = unicodeFathersName;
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

		public Integer getIsTeleMedApp() {
			return isTeleMedApp;
		}

		public void setIsTeleMedApp(Integer isTeleMedApp) {
			this.isTeleMedApp = isTeleMedApp;
		}

		public String getTeleMedStatus() {
			return teleMedStatus;
		}

		public void setTeleMedStatus(String teleMedStatus) {
			this.teleMedStatus = teleMedStatus;
		}

		public String getTeleMedRemarks() {
			return teleMedRemarks;
		}

		public void setTeleMedRemarks(String teleMedRemarks) {
			this.teleMedRemarks = teleMedRemarks;
		}

		public Integer getUpdatedBy() {
			return updatedBy;
		}

		public void setUpdatedBy(Integer updatedBy) {
			this.updatedBy = updatedBy;
		}

		public Short getIsOverLimitSlot() {
			return isOverLimitSlot;
		}

		public void setIsOverLimitSlot(Short isOverLimitSlot) {
			this.isOverLimitSlot = isOverLimitSlot;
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

		public ArchivedAppointmentRequest() {
			super();
			
		}
		
		
		

}
