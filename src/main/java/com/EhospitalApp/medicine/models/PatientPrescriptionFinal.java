package com.EhospitalApp.medicine.models;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "patient_prescription_final")
public class PatientPrescriptionFinal {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@Column(name = "patient_generalcontentnote")
	private String patientGeneralContentNote;

	@Column(name = "patient_diagnosis")
	private String patientDiagnosis;

	@Column(name = "patient_advise")
	private String patientAdvise;

	@Column(name = "patient_id_uhid")
	private String patientIdUHID;

	@Column(name = "dr_employee_id")
	private String drEmployeeId;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonManagedReference
	private Set<MedicineDetailsPatientFinal> medicinesNew = new HashSet<>();

	@OneToMany(mappedBy = "prescription", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JsonManagedReference
	private Set<PatientInvestigation> investigation = new HashSet<>();

	@Column(name = "patient_symptoms")
	private String patientSymptoms;

	@Column(name = "prescription_type")
	private String prescriptionType;

	@Column(name = "prescription_pdfpath")
	private String prescriptionPdfPath;

	@Column(name = "prescription_pdfpathbyte")
	private String prescriptionPdfPathByte;

	@Column(name = "unit_id")
	private Integer unitId;

	@Column(name = "room_id")
	private Integer roomId;

	@Column(name = "dept_id")
	private Integer deptId;

	@Column(name = "clinic_id")
	private Integer clinicId;

	
	
	
	

	public PatientPrescriptionFinal(Integer id, String patientGeneralContentNote, String patientDiagnosis,
			String patientAdvise, String patientIdUHID, String drEmployeeId, LocalDateTime createdAt,
			String patientSymptoms, String prescriptionType, String prescriptionPdfPath, String prescriptionPdfPathByte,
			Integer unitId, Integer roomId, Integer deptId, Integer clinicId) {
		this.id = id;
		this.patientGeneralContentNote = patientGeneralContentNote;
		this.patientDiagnosis = patientDiagnosis;
		this.patientAdvise = patientAdvise;
		this.patientIdUHID = patientIdUHID;
		this.drEmployeeId = drEmployeeId;
		this.createdAt = createdAt;
		this.patientSymptoms = patientSymptoms;
		this.prescriptionType = prescriptionType;
		this.prescriptionPdfPath = prescriptionPdfPath;
		this.prescriptionPdfPathByte = prescriptionPdfPathByte;
		this.unitId = unitId;
		this.roomId = roomId;
		this.deptId = deptId;
		this.clinicId = clinicId;
		
	}
	
	

	public Integer getUnitId() {
		return unitId;
	}

	public void setUnitId(Integer unitId) {
		this.unitId = unitId;
	}

	public Integer getRoomId() {
		return roomId;
	}

	public void setRoomId(Integer roomId) {
		this.roomId = roomId;
	}

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public Integer getClinicId() {
		return clinicId;
	}

	public void setClinicId(Integer clinicId) {
		this.clinicId = clinicId;
	}


	public String getPatientSymptoms() {
		return patientSymptoms;
	}

	public void setPatientSymptoms(String patientSymptoms) {
		this.patientSymptoms = patientSymptoms;
	}

	public String getPrescriptionType() {
		return prescriptionType;
	}

	public void setPrescriptionType(String prescriptionType) {
		this.prescriptionType = prescriptionType;
	}

	public String getPrescriptionPdfPath() {
		return prescriptionPdfPath;
	}

	public void setPrescriptionPdfPath(String prescriptionPdfPath) {
		this.prescriptionPdfPath = prescriptionPdfPath;
	}

	public String getPrescriptionPdfPathByte() {
		return prescriptionPdfPathByte;
	}

	public void setPrescriptionPdfPathByte(String prescriptionPdfPathByte) {
		this.prescriptionPdfPathByte = prescriptionPdfPathByte;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPatientGeneralContentNote() {
		return patientGeneralContentNote;
	}

	public void setPatientGeneralContentNote(String patientGeneralContentNote) {
		this.patientGeneralContentNote = patientGeneralContentNote;
	}

	public String getPatientDiagnosis() {
		return patientDiagnosis;
	}

	public void setPatientDiagnosis(String patientDiagnosis) {
		this.patientDiagnosis = patientDiagnosis;
	}

	public String getPatientAdvise() {
		return patientAdvise;
	}

	public void setPatientAdvise(String patientAdvise) {
		this.patientAdvise = patientAdvise;
	}

	public String getPatientIdUHID() {
		return patientIdUHID;
	}

	public void setPatientIdUHID(String patientIdUHID) {
		this.patientIdUHID = patientIdUHID;
	}

	public String getDrEmployeeId() {
		return drEmployeeId;
	}

	public void setDrEmployeeId(String drEmployeeId) {
		this.drEmployeeId = drEmployeeId;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Set<MedicineDetailsPatientFinal> getMedicinesNew() {
		return medicinesNew;
	}

	public void setMedicinesNew(Set<MedicineDetailsPatientFinal> medicinesNew) {
		this.medicinesNew = medicinesNew;
	}

	public Set<PatientInvestigation> getInvestigation() {
		return investigation;
	}

	public void setInvestigation(Set<PatientInvestigation> investigation) {
		this.investigation = investigation;
	}

	public PatientPrescriptionFinal() {
		super();
		// TODO Auto-generated constructor stub
	}

}
