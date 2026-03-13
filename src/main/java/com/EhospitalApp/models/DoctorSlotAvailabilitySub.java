package com.EhospitalApp.models;



import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "doctor_slot_availability_sub", schema = "appointment")
public class DoctorSlotAvailabilitySub {

    @EmbeddedId
    private DoctorSlotAvailabilitySubId id;

    @Column(name = "is_pa")
    private Short isPa;

    @Column(name = "is_available")
    private Boolean isAvailable;

    @Column(name = "valid_upto")
    private LocalDate validUpto;

    // counts
    @Column(name = "counter_actual")
    private Integer counterActual;

    @Column(name = "counter_advance")
    private Integer counterAdvance;

    @Column(name = "counter_overbook")
    private Integer counterOverbook;

    @Column(name = "counter_given")
    private Integer counterGiven;

    @Column(name = "web_actual")
    private Integer webActual;

    @Column(name = "web_advance")
    private Integer webAdvance;

    @Column(name = "web_overbook")
    private Integer webOverbook;

    @Column(name = "web_given")
    private Integer webGiven;

    @Column(name = "phone_actual")
    private Integer phoneActual;

    @Column(name = "phone_advance")
    private Integer phoneAdvance;

    @Column(name = "phone_overbook")
    private Integer phoneOverbook;

    @Column(name = "phone_given")
    private Integer phoneGiven;

    @Column(name = "email_actual")
    private Integer emailActual;

    @Column(name = "email_advance")
    private Integer emailAdvance;

    @Column(name = "email_overbook")
    private Integer emailOverbook;

    @Column(name = "email_given")
    private Integer emailGiven;

    @Column(name = "other_actual")
    private Integer otherActual;

    @Column(name = "other_advance")
    private Integer otherAdvance;

    @Column(name = "other_overbook")
    private Integer otherOverbook;

    @Column(name = "other_given")
    private Integer otherGiven;

    // portal / override columns
    @Column(name = "portal_counter_overbook")
    private Integer portalCounterOverbook;

    @Column(name = "portal_counter_given")
    private Integer portalCounterGiven;

    @Column(name = "portal_web_overbook")
    private Integer portalWebOverbook;

    @Column(name = "portal_web_given")
    private Integer portalWebGiven;

    @Column(name = "is_ors_display")
    private Integer isOrsDisplay;

	public DoctorSlotAvailabilitySubId getId() {
		return id;
	}

	public void setId(DoctorSlotAvailabilitySubId id) {
		this.id = id;
	}



	
	public Short getIsPa() {
		return isPa;
	}

	public void setIsPa(Short isPa) {
		this.isPa = isPa;
	}

	public Boolean getIsAvailable() {
		return isAvailable;
	}

	public void setIsAvailable(Boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public LocalDate getValidUpto() {
		return validUpto;
	}

	public void setValidUpto(LocalDate validUpto) {
		this.validUpto = validUpto;
	}

	public Integer getCounterActual() {
		return counterActual;
	}

	public void setCounterActual(Integer counterActual) {
		this.counterActual = counterActual;
	}

	public Integer getCounterAdvance() {
		return counterAdvance;
	}

	public void setCounterAdvance(Integer counterAdvance) {
		this.counterAdvance = counterAdvance;
	}

	public Integer getCounterOverbook() {
		return counterOverbook;
	}

	public void setCounterOverbook(Integer counterOverbook) {
		this.counterOverbook = counterOverbook;
	}

	public Integer getCounterGiven() {
		return counterGiven;
	}

	public void setCounterGiven(Integer counterGiven) {
		this.counterGiven = counterGiven;
	}

	public Integer getWebActual() {
		return webActual;
	}

	public void setWebActual(Integer webActual) {
		this.webActual = webActual;
	}

	public Integer getWebAdvance() {
		return webAdvance;
	}

	public void setWebAdvance(Integer webAdvance) {
		this.webAdvance = webAdvance;
	}

	public Integer getWebOverbook() {
		return webOverbook;
	}

	public void setWebOverbook(Integer webOverbook) {
		this.webOverbook = webOverbook;
	}

	public Integer getWebGiven() {
		return webGiven;
	}

	public void setWebGiven(Integer webGiven) {
		this.webGiven = webGiven;
	}

	public Integer getPhoneActual() {
		return phoneActual;
	}

	public void setPhoneActual(Integer phoneActual) {
		this.phoneActual = phoneActual;
	}

	public Integer getPhoneAdvance() {
		return phoneAdvance;
	}

	public void setPhoneAdvance(Integer phoneAdvance) {
		this.phoneAdvance = phoneAdvance;
	}

	public Integer getPhoneOverbook() {
		return phoneOverbook;
	}

	public void setPhoneOverbook(Integer phoneOverbook) {
		this.phoneOverbook = phoneOverbook;
	}

	public Integer getPhoneGiven() {
		return phoneGiven;
	}

	public void setPhoneGiven(Integer phoneGiven) {
		this.phoneGiven = phoneGiven;
	}

	public Integer getEmailActual() {
		return emailActual;
	}

	public void setEmailActual(Integer emailActual) {
		this.emailActual = emailActual;
	}

	public Integer getEmailAdvance() {
		return emailAdvance;
	}

	public void setEmailAdvance(Integer emailAdvance) {
		this.emailAdvance = emailAdvance;
	}

	public Integer getEmailOverbook() {
		return emailOverbook;
	}

	public void setEmailOverbook(Integer emailOverbook) {
		this.emailOverbook = emailOverbook;
	}

	public Integer getEmailGiven() {
		return emailGiven;
	}

	public void setEmailGiven(Integer emailGiven) {
		this.emailGiven = emailGiven;
	}

	public Integer getOtherActual() {
		return otherActual;
	}

	public void setOtherActual(Integer otherActual) {
		this.otherActual = otherActual;
	}

	public Integer getOtherAdvance() {
		return otherAdvance;
	}

	public void setOtherAdvance(Integer otherAdvance) {
		this.otherAdvance = otherAdvance;
	}

	public Integer getOtherOverbook() {
		return otherOverbook;
	}

	public void setOtherOverbook(Integer otherOverbook) {
		this.otherOverbook = otherOverbook;
	}

	public Integer getOtherGiven() {
		return otherGiven;
	}

	public void setOtherGiven(Integer otherGiven) {
		this.otherGiven = otherGiven;
	}

	public Integer getPortalCounterOverbook() {
		return portalCounterOverbook;
	}

	public void setPortalCounterOverbook(Integer portalCounterOverbook) {
		this.portalCounterOverbook = portalCounterOverbook;
	}

	public Integer getPortalCounterGiven() {
		return portalCounterGiven;
	}

	public void setPortalCounterGiven(Integer portalCounterGiven) {
		this.portalCounterGiven = portalCounterGiven;
	}

	public Integer getPortalWebOverbook() {
		return portalWebOverbook;
	}

	public void setPortalWebOverbook(Integer portalWebOverbook) {
		this.portalWebOverbook = portalWebOverbook;
	}

	public Integer getPortalWebGiven() {
		return portalWebGiven;
	}

	public void setPortalWebGiven(Integer portalWebGiven) {
		this.portalWebGiven = portalWebGiven;
	}

	public Integer getIsOrsDisplay() {
		return isOrsDisplay;
	}

	public void setIsOrsDisplay(Integer isOrsDisplay) {
		this.isOrsDisplay = isOrsDisplay;
	}

	public DoctorSlotAvailabilitySub() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DoctorSlotAvailabilitySub(DoctorSlotAvailabilitySubId id, 
			Short isPa, Boolean isAvailable, LocalDate validUpto, Integer counterActual, Integer counterAdvance,
			Integer counterOverbook, Integer counterGiven, Integer webActual, Integer webAdvance, Integer webOverbook,
			Integer webGiven, Integer phoneActual, Integer phoneAdvance, Integer phoneOverbook, Integer phoneGiven,
			Integer emailActual, Integer emailAdvance, Integer emailOverbook, Integer emailGiven, Integer otherActual,
			Integer otherAdvance, Integer otherOverbook, Integer otherGiven, Integer portalCounterOverbook,
			Integer portalCounterGiven, Integer portalWebOverbook, Integer portalWebGiven, Integer isOrsDisplay) {
		super();
		this.id = id;
		
		
		this.isPa = isPa;
		this.isAvailable = isAvailable;
		this.validUpto = validUpto;
		this.counterActual = counterActual;
		this.counterAdvance = counterAdvance;
		this.counterOverbook = counterOverbook;
		this.counterGiven = counterGiven;
		this.webActual = webActual;
		this.webAdvance = webAdvance;
		this.webOverbook = webOverbook;
		this.webGiven = webGiven;
		this.phoneActual = phoneActual;
		this.phoneAdvance = phoneAdvance;
		this.phoneOverbook = phoneOverbook;
		this.phoneGiven = phoneGiven;
		this.emailActual = emailActual;
		this.emailAdvance = emailAdvance;
		this.emailOverbook = emailOverbook;
		this.emailGiven = emailGiven;
		this.otherActual = otherActual;
		this.otherAdvance = otherAdvance;
		this.otherOverbook = otherOverbook;
		this.otherGiven = otherGiven;
		this.portalCounterOverbook = portalCounterOverbook;
		this.portalCounterGiven = portalCounterGiven;
		this.portalWebOverbook = portalWebOverbook;
		this.portalWebGiven = portalWebGiven;
		this.isOrsDisplay = isOrsDisplay;
	}

	@Override
	public int hashCode() {
		return Objects.hash(  counterActual, counterAdvance, counterGiven, counterOverbook,
			 emailActual, emailAdvance, emailGiven, emailOverbook, id, isAvailable,
				isOrsDisplay, isPa, otherActual, otherAdvance, otherGiven, otherOverbook, phoneActual, phoneAdvance,
				phoneGiven, phoneOverbook, portalCounterGiven, portalCounterOverbook, portalWebGiven, portalWebOverbook,
				 validUpto, webActual, webAdvance, webGiven, webOverbook);
	}

	

   
}

