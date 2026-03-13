package com.EhospitalApp.medicine.models;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "patient_prescription")
public class PatientPrescription {
	
	
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;

	    @Column(name = "patient_generalhealth")
	    private String patientGeneralHealth;

	    @Column(name = "patient_symptoms")
	    private String patientSymptoms;

	    @Column(name = "patient_investigation")
	    private String patientInvestigation;

	    @Column(name = "patient_id_uhid")
	    private String patientIdUHID;

	    @Column(name = "created_at")
	    private LocalDateTime createdAt;

	    @Column(name = "dr_employee_id")
	    private Long drEmployeeId;

	    // One prescription can have many medicine details
	    @OneToMany(mappedBy = "patientPrescription", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	    private List<MedicineDetailsPatient> medicineDetails;

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getPatientGeneralHealth() {
			return patientGeneralHealth;
		}

		public void setPatientGeneralHealth(String patientGeneralHealth) {
			this.patientGeneralHealth = patientGeneralHealth;
		}

		public String getPatientSymptoms() {
			return patientSymptoms;
		}

		public void setPatientSymptoms(String patientSymptoms) {
			this.patientSymptoms = patientSymptoms;
		}

		public String getPatientInvestigation() {
			return patientInvestigation;
		}

		public void setPatientInvestigation(String patientInvestigation) {
			this.patientInvestigation = patientInvestigation;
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

		public Long getDrEmployeeId() {
			return drEmployeeId;
		}

		public void setDrEmployeeId(Long drEmployeeId) {
			this.drEmployeeId = drEmployeeId;
		}

		public List<MedicineDetailsPatient> getMedicineDetails() {
			return medicineDetails;
		}

		public void setMedicineDetails(List<MedicineDetailsPatient> medicineDetails) {
			this.medicineDetails = medicineDetails;
		}
	    
	    

}
