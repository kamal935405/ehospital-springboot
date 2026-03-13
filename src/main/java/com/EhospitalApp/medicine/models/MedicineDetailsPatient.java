package com.EhospitalApp.medicine.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "medicine_details_paitent")
public class MedicineDetailsPatient {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "medicine_name")
    private String medicineName;

    @Column(name = "medicine_quantity")
    private String medicineQuantity;

    @Column(name = "medicine_perday")
    private String medicinePerDay;

    @Column(name = "medicine_remarks")
    private String medicineRemarks;

    @Column(name = "patient_id_uhid")
    private String patientIdUHID;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // Many medicines belong to one prescription
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id")
    @JsonIgnore
    private PatientPrescription patientPrescription;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMedicineName() {
		return medicineName;
	}

	public void setMedicineName(String medicineName) {
		this.medicineName = medicineName;
	}

	public String getMedicineQuantity() {
		return medicineQuantity;
	}

	public void setMedicineQuantity(String medicineQuantity) {
		this.medicineQuantity = medicineQuantity;
	}

	public String getMedicinePerDay() {
		return medicinePerDay;
	}

	public void setMedicinePerDay(String medicinePerDay) {
		this.medicinePerDay = medicinePerDay;
	}

	public String getMedicineRemarks() {
		return medicineRemarks;
	}

	public void setMedicineRemarks(String medicineRemarks) {
		this.medicineRemarks = medicineRemarks;
	}

	public String getPatientIdUHID() {
		return patientIdUHID;
	}

	public void setPatientIdUHID(String patientIdUHID) {
		this.patientIdUHID = patientIdUHID;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public PatientPrescription getPatientPrescription() {
		return patientPrescription;
	}

	public void setPatientPrescription(PatientPrescription patientPrescription) {
		this.patientPrescription = patientPrescription;
	}

    
    
}
