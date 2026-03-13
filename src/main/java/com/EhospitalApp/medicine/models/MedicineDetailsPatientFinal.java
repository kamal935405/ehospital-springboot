package com.EhospitalApp.medicine.models;

import java.time.LocalDateTime;
import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "medicine_details_patient_final")
public class MedicineDetailsPatientFinal {
	
	
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;
	    
	 	 @Column(name = "medication_drugname")
	     private String medicationDrugname;
	     
	     @Column(name = "medication_advise")
	     private String medicationAdvise;
	     
	     @Column(name = "medication_duration")
	     private String medicationDuration;
	     
	     @Column(name = "medication_frequency")
	     private String medicationFrequency;
	     
	     @Column(name = "medication_doses")
	     private String medicationDoses;
	     
			/*
			 * @Column(name = "medication_total") private Integer medicationTotal;
			 */
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "prescription_id")
	    @JsonBackReference
	    private PatientPrescriptionFinal prescription;
	    
	    @Column(name = "created_at")
	    private LocalDateTime createdAt;

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		

		public String getMedicationDrugname() {
			return medicationDrugname;
		}

		public void setMedicationDrugname(String medicationDrugname) {
			this.medicationDrugname = medicationDrugname;
		}

		public String getMedicationAdvise() {
			return medicationAdvise;
		}

		public void setMedicationAdvise(String medicationAdvise) {
			this.medicationAdvise = medicationAdvise;
		}

		public String getMedicationDuration() {
			return medicationDuration;
		}

		public void setMedicationDuration(String medicationDuration) {
			this.medicationDuration = medicationDuration;
		}

		public String getMedicationFrequency() {
			return medicationFrequency;
		}

		public void setMedicationFrequency(String medicationFrequency) {
			this.medicationFrequency = medicationFrequency;
		}

		public String getMedicationDoses() {
			return medicationDoses;
		}

		public void setMedicationDoses(String medicationDoses) {
			this.medicationDoses = medicationDoses;
		}

		/*
		 * public Integer getMedicationTotal() { return medicationTotal; }
		 * 
		 * public void setMedicationTotal(Integer medicationTotal) {
		 * this.medicationTotal = medicationTotal; }
		 */

		public PatientPrescriptionFinal getPrescription() {
			return prescription;
		}

		public void setPrescription(PatientPrescriptionFinal prescription) {
			this.prescription = prescription;
		}

		public LocalDateTime getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}

		

		public MedicineDetailsPatientFinal(Integer id, String medicationDrugname, String medicationAdvise,
				String medicationDuration, String medicationFrequency, String medicationDoses, Integer medicationTotal,
				PatientPrescriptionFinal prescription, LocalDateTime createdAt) {
			super();
			this.id = id;
			this.medicationDrugname = medicationDrugname;
			this.medicationAdvise = medicationAdvise;
			this.medicationDuration = medicationDuration;
			this.medicationFrequency = medicationFrequency;
			this.medicationDoses = medicationDoses;
			//this.medicationTotal = medicationTotal;
			this.prescription = prescription;
			this.createdAt = createdAt;
		}

		public MedicineDetailsPatientFinal() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    
	    

}
