package com.EhospitalApp.models;


import com.EhospitalApp.dto.Hl7Pv1DetailsId;

import jakarta.persistence.*;

@Entity
@Table(name = "hl7_pv1_details")
@IdClass(Hl7Pv1DetailsId.class)
public class Hl7Pv1Details {

    @Id
    @Column(name = "hospital_id")
    private String hospitalId;

    @Id
    @Column(name = "regd_no")
    private String regdNo;

    @Id
    @Column(name = "admission_id")
    private String admissionId;

    @Column(name = "staff_id")
    private String staffId;

    @Column(name = "patient_class")
    private String patientClass;

    @Column(name = "assigned_patient_location")
    private String assignedPatientLocation;

    @Column(name = "admission_type")
    private String admissionType;

    @Column(name = "attending_doctor")
    private String attendingDoctor;

    @Column(name = "referring_doctor")
    private String referringDoctor;

    @Column(name = "consulting_doctor")
    private String consultingDoctor;

    @Column(name = "ambulatory_status")
    private String ambulatoryStatus;

    @Column(name = "admitting_doctor")
    private String admittingDoctor;

    @Column(name = "visit_number")
    private String visitNumber;

    @Column(name = "diet_type")
    private String dietType;

    @Column(name = "bed_status")
    private String bedStatus;

    @Column(name = "account_status")
    private String accountStatus;

    @Column(name = "police_case")
    private String policeCase;

    @Column(name = "referring_dept")
    private String referringDept;

    @Column(name = "medical_dept")
    private String medicalDept;

    @Column(name = "unit")
    private String unit;

    @Column(name = "ward")
    private String ward;

    @Column(name = "prov_diag")
    private String provDiag;

    @Column(name = "admit_date_time")
    private java.time.OffsetDateTime admitDateTime;

	public String getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getRegdNo() {
		return regdNo;
	}

	public void setRegdNo(String regdNo) {
		this.regdNo = regdNo;
	}

	public String getAdmissionId() {
		return admissionId;
	}

	public void setAdmissionId(String admissionId) {
		this.admissionId = admissionId;
	}

	public String getStaffId() {
		return staffId;
	}

	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}

	public String getPatientClass() {
		return patientClass;
	}

	public void setPatientClass(String patientClass) {
		this.patientClass = patientClass;
	}

	public String getAssignedPatientLocation() {
		return assignedPatientLocation;
	}

	public void setAssignedPatientLocation(String assignedPatientLocation) {
		this.assignedPatientLocation = assignedPatientLocation;
	}

	public String getAdmissionType() {
		return admissionType;
	}

	public void setAdmissionType(String admissionType) {
		this.admissionType = admissionType;
	}

	public String getAttendingDoctor() {
		return attendingDoctor;
	}

	public void setAttendingDoctor(String attendingDoctor) {
		this.attendingDoctor = attendingDoctor;
	}

	public String getReferringDoctor() {
		return referringDoctor;
	}

	public void setReferringDoctor(String referringDoctor) {
		this.referringDoctor = referringDoctor;
	}

	public String getConsultingDoctor() {
		return consultingDoctor;
	}

	public void setConsultingDoctor(String consultingDoctor) {
		this.consultingDoctor = consultingDoctor;
	}

	public String getAmbulatoryStatus() {
		return ambulatoryStatus;
	}

	public void setAmbulatoryStatus(String ambulatoryStatus) {
		this.ambulatoryStatus = ambulatoryStatus;
	}

	public String getAdmittingDoctor() {
		return admittingDoctor;
	}

	public void setAdmittingDoctor(String admittingDoctor) {
		this.admittingDoctor = admittingDoctor;
	}

	public String getVisitNumber() {
		return visitNumber;
	}

	public void setVisitNumber(String visitNumber) {
		this.visitNumber = visitNumber;
	}

	public String getDietType() {
		return dietType;
	}

	public void setDietType(String dietType) {
		this.dietType = dietType;
	}

	public String getBedStatus() {
		return bedStatus;
	}

	public void setBedStatus(String bedStatus) {
		this.bedStatus = bedStatus;
	}

	public String getAccountStatus() {
		return accountStatus;
	}

	public void setAccountStatus(String accountStatus) {
		this.accountStatus = accountStatus;
	}

	public String getPoliceCase() {
		return policeCase;
	}

	public void setPoliceCase(String policeCase) {
		this.policeCase = policeCase;
	}

	public String getReferringDept() {
		return referringDept;
	}

	public void setReferringDept(String referringDept) {
		this.referringDept = referringDept;
	}

	public String getMedicalDept() {
		return medicalDept;
	}

	public void setMedicalDept(String medicalDept) {
		this.medicalDept = medicalDept;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public String getWard() {
		return ward;
	}

	public void setWard(String ward) {
		this.ward = ward;
	}

	public String getProvDiag() {
		return provDiag;
	}

	public void setProvDiag(String provDiag) {
		this.provDiag = provDiag;
	}

	public java.time.OffsetDateTime getAdmitDateTime() {
		return admitDateTime;
	}

	public void setAdmitDateTime(java.time.OffsetDateTime admitDateTime) {
		this.admitDateTime = admitDateTime;
	}
    
    
    
}

