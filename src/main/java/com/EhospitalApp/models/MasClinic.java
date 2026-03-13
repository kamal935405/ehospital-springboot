package com.EhospitalApp.models;

import java.time.ZonedDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "mas_clinic")
public class MasClinic {
	
	
	@Id
    @Column(name = "clinic_id", nullable = false)
    private Integer clinicId;

    @Column(name = "hospitalid", nullable = false)
    private Integer hospitalId;

    @Column(name = "clinic_name", length = 100)
    private String clinicName;

    @Column(name = "updated_on")
    private ZonedDateTime updatedOn;

    @Column(name = "updated_by")
    private Integer updatedBy;

    @Column(name = "is_casualty", columnDefinition = "integer default 0")
    private Integer isCasualty;

    @Column(name = "is_pac", columnDefinition = "integer default 0")
    private Integer isPac;

    @Column(name = "isactive", length = 1, columnDefinition = "character varying(1) default '1'")
    private String isActive;

    @Column(name = "is_spl", columnDefinition = "integer default 0")
    private Integer isSpl;

    @Column(name = "clinic_abbreviation", length = 20)
    private String clinicAbbreviation;

    @Column(name = "opd_clinic_reg_same_event", columnDefinition = "integer default 0")
    private Integer opdClinicRegSameEvent;

    @Column(name = "is_print_clinic_reg_no", columnDefinition = "integer default 0")
    private Integer isPrintClinicRegNo;

    @Column(name = "is_sticker_print_rpc", columnDefinition = "integer default 0")
    private Integer isStickerPrintRpc;

    @Column(name = "is_opd_clinic", columnDefinition = "smallint default 0")
    private Short isOpdClinic;

    @Column(name = "is_child_clinic", columnDefinition = "smallint default 0")
    private Short isChildClinic;

    @Column(name = "parent_clinic_id", columnDefinition = "integer default 0")
    private Integer parentClinicId;

    @Column(name = "reservation_percent", columnDefinition = "integer default 0")
    private Integer reservationPercent;

    @Column(name = "is_created", columnDefinition = "smallint default 0")
    private Short isCreated;

    @Column(name = "appointment_min_age", columnDefinition = "integer default 0")
    private Integer appointmentMinAge;

    @Column(name = "appointment_max_age", columnDefinition = "integer default 999")
    private Integer appointmentMaxAge;

    @Column(name = "day_limit_new_app", columnDefinition = "integer default 365")
    private Integer dayLimitNewApp;

    @Column(name = "day_limit_followup_app", columnDefinition = "integer default 365")
    private Integer dayLimitFollowupApp;

    @Column(name = "default_dept", columnDefinition = "integer default 0")
    private Integer defaultDept;

    @Column(name = "time_solt_perc_configure", columnDefinition = "boolean default false")
    private Boolean timeSoltPercConfigure;

    @Column(name = "is_ors", columnDefinition = "integer default 0")
    private Integer isOrs;

	public Integer getClinicId() {
		return clinicId;
	}

	public void setClinicId(Integer clinicId) {
		this.clinicId = clinicId;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getClinicName() {
		return clinicName;
	}

	public void setClinicName(String clinicName) {
		this.clinicName = clinicName;
	}

	public ZonedDateTime getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(ZonedDateTime updatedOn) {
		this.updatedOn = updatedOn;
	}

	public Integer getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(Integer updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Integer getIsCasualty() {
		return isCasualty;
	}

	public void setIsCasualty(Integer isCasualty) {
		this.isCasualty = isCasualty;
	}

	public Integer getIsPac() {
		return isPac;
	}

	public void setIsPac(Integer isPac) {
		this.isPac = isPac;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public Integer getIsSpl() {
		return isSpl;
	}

	public void setIsSpl(Integer isSpl) {
		this.isSpl = isSpl;
	}

	public String getClinicAbbreviation() {
		return clinicAbbreviation;
	}

	public void setClinicAbbreviation(String clinicAbbreviation) {
		this.clinicAbbreviation = clinicAbbreviation;
	}

	public Integer getOpdClinicRegSameEvent() {
		return opdClinicRegSameEvent;
	}

	public void setOpdClinicRegSameEvent(Integer opdClinicRegSameEvent) {
		this.opdClinicRegSameEvent = opdClinicRegSameEvent;
	}

	public Integer getIsPrintClinicRegNo() {
		return isPrintClinicRegNo;
	}

	public void setIsPrintClinicRegNo(Integer isPrintClinicRegNo) {
		this.isPrintClinicRegNo = isPrintClinicRegNo;
	}

	public Integer getIsStickerPrintRpc() {
		return isStickerPrintRpc;
	}

	public void setIsStickerPrintRpc(Integer isStickerPrintRpc) {
		this.isStickerPrintRpc = isStickerPrintRpc;
	}

	public Short getIsOpdClinic() {
		return isOpdClinic;
	}

	public void setIsOpdClinic(Short isOpdClinic) {
		this.isOpdClinic = isOpdClinic;
	}

	public Short getIsChildClinic() {
		return isChildClinic;
	}

	public void setIsChildClinic(Short isChildClinic) {
		this.isChildClinic = isChildClinic;
	}

	public Integer getParentClinicId() {
		return parentClinicId;
	}

	public void setParentClinicId(Integer parentClinicId) {
		this.parentClinicId = parentClinicId;
	}

	public Integer getReservationPercent() {
		return reservationPercent;
	}

	public void setReservationPercent(Integer reservationPercent) {
		this.reservationPercent = reservationPercent;
	}

	public Short getIsCreated() {
		return isCreated;
	}

	public void setIsCreated(Short isCreated) {
		this.isCreated = isCreated;
	}

	public Integer getAppointmentMinAge() {
		return appointmentMinAge;
	}

	public void setAppointmentMinAge(Integer appointmentMinAge) {
		this.appointmentMinAge = appointmentMinAge;
	}

	public Integer getAppointmentMaxAge() {
		return appointmentMaxAge;
	}

	public void setAppointmentMaxAge(Integer appointmentMaxAge) {
		this.appointmentMaxAge = appointmentMaxAge;
	}

	public Integer getDayLimitNewApp() {
		return dayLimitNewApp;
	}

	public void setDayLimitNewApp(Integer dayLimitNewApp) {
		this.dayLimitNewApp = dayLimitNewApp;
	}

	public Integer getDayLimitFollowupApp() {
		return dayLimitFollowupApp;
	}

	public void setDayLimitFollowupApp(Integer dayLimitFollowupApp) {
		this.dayLimitFollowupApp = dayLimitFollowupApp;
	}

	public Integer getDefaultDept() {
		return defaultDept;
	}

	public void setDefaultDept(Integer defaultDept) {
		this.defaultDept = defaultDept;
	}

	public Boolean getTimeSoltPercConfigure() {
		return timeSoltPercConfigure;
	}

	public void setTimeSoltPercConfigure(Boolean timeSoltPercConfigure) {
		this.timeSoltPercConfigure = timeSoltPercConfigure;
	}

	public Integer getIsOrs() {
		return isOrs;
	}

	public void setIsOrs(Integer isOrs) {
		this.isOrs = isOrs;
	}

	public MasClinic() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
    

}
