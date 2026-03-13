package com.EhospitalApp.models;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import java.time.ZonedDateTime;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mas_department")
public class Department {

	@Id
    @Column(name = "dept_id", nullable = false)
    private Integer deptId;

    @Column(name = "hospital_id", nullable = false)
    private Integer hospitalId;

    @Column(name = "dept_name", nullable = false, length = 100)
    private String deptName;

    @Column(name = "dept_desc", length = 254)
    private String deptDesc;

    @Column(name = "no_of_unit")
    private Integer noOfUnit;

    @Column(name = "gender_specific_unit", nullable = false, length = 1)
    private String genderSpecificUnit;

    @Column(name = "medi_dept_yn", nullable = false, length = 1)
    private String mediDeptYn;

    @Column(name = "ipd_dept_yn", length = 1)
    private String ipdDeptYn;

    @Column(name = "lab_dept_yn", length = 1)
    private String labDeptYn;

    @Column(name = "op_dept_yn", length = 1)
    private String opDeptYn;

    @Column(name = "oi_dept_yn", length = 1, columnDefinition = "character varying(1) default 'N'")
    private String oiDeptYn;

    @Column(name = "is_clinic", columnDefinition = "integer default 1")
    private Integer isClinic;

    @Column(name = "is_enable_new_app", columnDefinition = "boolean default true")
    private Boolean isEnableNewApp;

    @Column(name = "is_enable_followup_app", columnDefinition = "boolean default true")
    private Boolean isEnableFollowupApp;

    @Column(name = "is_super_specility", columnDefinition = "integer default 0")
    private Integer isSuperSpecility;

    @Column(name = "is_msg", columnDefinition = "integer default 0")
    private Integer isMsg;

    @Column(name = "additional_description", columnDefinition = "text")
    private String additionalDescription;

    @Column(name = "is_tatkal_slot_enable", length = 1, columnDefinition = "character(1) default 'Y'")
    private String isTatkalSlotEnable;

    @Column(name = "is_walking_app_new", columnDefinition = "boolean default true")
    private Boolean isWalkingAppNew;

    @Column(name = "is_walking_app_follow_up", columnDefinition = "boolean default true")
    private Boolean isWalkingAppFollowUp;

    @Column(name = "default_centre", columnDefinition = "integer default 0")
    private Integer defaultCentre;

    @Column(name = "default_counter_id", columnDefinition = "integer default 0")
    private Integer defaultCounterId;

    @Column(name = "default_headofaccount_id", columnDefinition = "integer default 0")
    private Integer defaultHeadofAccountId;

    @Column(name = "default_colection_user_id", columnDefinition = "integer default 0")
    private Integer defaultCollectionUserId;

    @Column(name = "default_cash_book", length = 20)
    private String defaultCashBook;

    @Column(name = "default_head_name", length = 20)
    private String defaultHeadName;

    @Column(name = "vc_appointment_available", columnDefinition = "integer default 0")
    private Integer vcAppointmentAvailable;

    @Column(name = "is_new_appointment_dept", columnDefinition = "integer default 1")
    private Integer isNewAppointmentDept;

    @Column(name = "is_followup_appointment_dept", columnDefinition = "integer default 1")
    private Integer isFollowupAppointmentDept;

    @Column(name = "is_new_tele_appointment_dept", columnDefinition = "integer default 1")
    private Integer isNewTeleAppointmentDept;

    @Column(name = "is_followup_tele_appointment_dept", columnDefinition = "integer default 1")
    private Integer isFollowupTeleAppointmentDept;

    @Column(name = "is_casualty")
    private Integer isCasualty;

	/*
	 * @Column(name = "ent_by") private Integer entBy;
	 * 
	 * @Column(name = "ent_frm", length = 50) private String entFrm;
	 * 
	 * @Column(name = "ent_date", columnDefinition =
	 * "timestamp with time zone default now()") private ZonedDateTime entDate;
	 * 
	 * @Column(name = "entry_os", length = 20) private String entryOs;
	 * 
	 * @Column(name = "entry_os_version", length = 20) private String
	 * entryOsVersion;
	 * 
	 * @Column(name = "entry_browser_name", length = 20) private String
	 * entryBrowserName;
	 * 
	 * @Column(name = "entry_browser_ver", length = 20) private String
	 * entryBrowserVer;
	 * 
	 * @Column(name = "is_enable", columnDefinition = "integer default 0") private
	 * Integer isEnable;
	 */

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getDeptDesc() {
		return deptDesc;
	}

	public void setDeptDesc(String deptDesc) {
		this.deptDesc = deptDesc;
	}

	public Integer getNoOfUnit() {
		return noOfUnit;
	}

	public void setNoOfUnit(Integer noOfUnit) {
		this.noOfUnit = noOfUnit;
	}

	public String getGenderSpecificUnit() {
		return genderSpecificUnit;
	}

	public void setGenderSpecificUnit(String genderSpecificUnit) {
		this.genderSpecificUnit = genderSpecificUnit;
	}

	public String getMediDeptYn() {
		return mediDeptYn;
	}

	public void setMediDeptYn(String mediDeptYn) {
		this.mediDeptYn = mediDeptYn;
	}

	public String getIpdDeptYn() {
		return ipdDeptYn;
	}

	public void setIpdDeptYn(String ipdDeptYn) {
		this.ipdDeptYn = ipdDeptYn;
	}

	public String getLabDeptYn() {
		return labDeptYn;
	}

	public void setLabDeptYn(String labDeptYn) {
		this.labDeptYn = labDeptYn;
	}

	public String getOpDeptYn() {
		return opDeptYn;
	}

	public void setOpDeptYn(String opDeptYn) {
		this.opDeptYn = opDeptYn;
	}

	public String getOiDeptYn() {
		return oiDeptYn;
	}

	public void setOiDeptYn(String oiDeptYn) {
		this.oiDeptYn = oiDeptYn;
	}

	public Integer getIsClinic() {
		return isClinic;
	}

	public void setIsClinic(Integer isClinic) {
		this.isClinic = isClinic;
	}

	public Boolean getIsEnableNewApp() {
		return isEnableNewApp;
	}

	public void setIsEnableNewApp(Boolean isEnableNewApp) {
		this.isEnableNewApp = isEnableNewApp;
	}

	public Boolean getIsEnableFollowupApp() {
		return isEnableFollowupApp;
	}

	public void setIsEnableFollowupApp(Boolean isEnableFollowupApp) {
		this.isEnableFollowupApp = isEnableFollowupApp;
	}

	public Integer getIsSuperSpecility() {
		return isSuperSpecility;
	}

	public void setIsSuperSpecility(Integer isSuperSpecility) {
		this.isSuperSpecility = isSuperSpecility;
	}

	public Integer getIsMsg() {
		return isMsg;
	}

	public void setIsMsg(Integer isMsg) {
		this.isMsg = isMsg;
	}

	public String getAdditionalDescription() {
		return additionalDescription;
	}

	public void setAdditionalDescription(String additionalDescription) {
		this.additionalDescription = additionalDescription;
	}

	public String getIsTatkalSlotEnable() {
		return isTatkalSlotEnable;
	}

	public void setIsTatkalSlotEnable(String isTatkalSlotEnable) {
		this.isTatkalSlotEnable = isTatkalSlotEnable;
	}

	public Boolean getIsWalkingAppNew() {
		return isWalkingAppNew;
	}

	public void setIsWalkingAppNew(Boolean isWalkingAppNew) {
		this.isWalkingAppNew = isWalkingAppNew;
	}

	public Boolean getIsWalkingAppFollowUp() {
		return isWalkingAppFollowUp;
	}

	public void setIsWalkingAppFollowUp(Boolean isWalkingAppFollowUp) {
		this.isWalkingAppFollowUp = isWalkingAppFollowUp;
	}

	public Integer getDefaultCentre() {
		return defaultCentre;
	}

	public void setDefaultCentre(Integer defaultCentre) {
		this.defaultCentre = defaultCentre;
	}

	public Integer getDefaultCounterId() {
		return defaultCounterId;
	}

	public void setDefaultCounterId(Integer defaultCounterId) {
		this.defaultCounterId = defaultCounterId;
	}

	public Integer getDefaultHeadofAccountId() {
		return defaultHeadofAccountId;
	}

	public void setDefaultHeadofAccountId(Integer defaultHeadofAccountId) {
		this.defaultHeadofAccountId = defaultHeadofAccountId;
	}

	public Integer getDefaultCollectionUserId() {
		return defaultCollectionUserId;
	}

	public void setDefaultCollectionUserId(Integer defaultCollectionUserId) {
		this.defaultCollectionUserId = defaultCollectionUserId;
	}

	public String getDefaultCashBook() {
		return defaultCashBook;
	}

	public void setDefaultCashBook(String defaultCashBook) {
		this.defaultCashBook = defaultCashBook;
	}

	public String getDefaultHeadName() {
		return defaultHeadName;
	}

	public void setDefaultHeadName(String defaultHeadName) {
		this.defaultHeadName = defaultHeadName;
	}

	public Integer getVcAppointmentAvailable() {
		return vcAppointmentAvailable;
	}

	public void setVcAppointmentAvailable(Integer vcAppointmentAvailable) {
		this.vcAppointmentAvailable = vcAppointmentAvailable;
	}

	public Integer getIsNewAppointmentDept() {
		return isNewAppointmentDept;
	}

	public void setIsNewAppointmentDept(Integer isNewAppointmentDept) {
		this.isNewAppointmentDept = isNewAppointmentDept;
	}

	public Integer getIsFollowupAppointmentDept() {
		return isFollowupAppointmentDept;
	}

	public void setIsFollowupAppointmentDept(Integer isFollowupAppointmentDept) {
		this.isFollowupAppointmentDept = isFollowupAppointmentDept;
	}

	public Integer getIsNewTeleAppointmentDept() {
		return isNewTeleAppointmentDept;
	}

	public void setIsNewTeleAppointmentDept(Integer isNewTeleAppointmentDept) {
		this.isNewTeleAppointmentDept = isNewTeleAppointmentDept;
	}

	public Integer getIsFollowupTeleAppointmentDept() {
		return isFollowupTeleAppointmentDept;
	}

	public void setIsFollowupTeleAppointmentDept(Integer isFollowupTeleAppointmentDept) {
		this.isFollowupTeleAppointmentDept = isFollowupTeleAppointmentDept;
	}

	public Integer getIsCasualty() {
		return isCasualty;
	}

	public void setIsCasualty(Integer isCasualty) {
		this.isCasualty = isCasualty;
	}

	/*
	 * public Integer getEntBy() { return entBy; }
	 * 
	 * public void setEntBy(Integer entBy) { this.entBy = entBy; }
	 * 
	 * public String getEntFrm() { return entFrm; }
	 * 
	 * public void setEntFrm(String entFrm) { this.entFrm = entFrm; }
	 * 
	 * public ZonedDateTime getEntDate() { return entDate; }
	 * 
	 * public void setEntDate(ZonedDateTime entDate) { this.entDate = entDate; }
	 * 
	 * public String getEntryOs() { return entryOs; }
	 * 
	 * public void setEntryOs(String entryOs) { this.entryOs = entryOs; }
	 * 
	 * public String getEntryOsVersion() { return entryOsVersion; }
	 * 
	 * public void setEntryOsVersion(String entryOsVersion) { this.entryOsVersion =
	 * entryOsVersion; }
	 * 
	 * public String getEntryBrowserName() { return entryBrowserName; }
	 * 
	 * public void setEntryBrowserName(String entryBrowserName) {
	 * this.entryBrowserName = entryBrowserName; }
	 * 
	 * public String getEntryBrowserVer() { return entryBrowserVer; }
	 * 
	 * public void setEntryBrowserVer(String entryBrowserVer) { this.entryBrowserVer
	 * = entryBrowserVer; }
	 * 
	 * public Integer getIsEnable() { return isEnable; }
	 * 
	 * public void setIsEnable(Integer isEnable) { this.isEnable = isEnable; }
	 */

	public Department() {
		super();
	}
	
	
    
    

}
