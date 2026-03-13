package com.EhospitalApp.medicine.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.EhospitalApp.medicine.models.PatientPrescriptionFinal;

public class PatientPrescriptionResponseDTO {
	
	private Integer id;
    private String patientGeneralContentNote;
    private String patientDiagnosis;
    private String patientAdvise;
    private String patientIdUHID;
    private LocalDateTime createdAt;
    private List<MedicineDTO> medicinesNew;
    private List<InvestigationDTO> investigation;
    
    // Constructor using PatientPrescriptionFinal entity
    public PatientPrescriptionResponseDTO(PatientPrescriptionFinal prescription) {
        this.id = prescription.getId();
        this.patientGeneralContentNote = prescription.getPatientGeneralContentNote();
        this.patientDiagnosis = prescription.getPatientDiagnosis();
        this.patientAdvise = prescription.getPatientAdvise();
        this.patientIdUHID = prescription.getPatientIdUHID();
        this.createdAt = prescription.getCreatedAt();
        
        this.medicinesNew = prescription.getMedicinesNew().stream()
            .map(MedicineDTO::new)
            .collect(Collectors.toList());
            
        this.investigation = prescription.getInvestigation().stream()
            .map(InvestigationDTO::new)
            .collect(Collectors.toList());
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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public List<MedicineDTO> getMedicinesNew() {
		return medicinesNew;
	}

	public void setMedicinesNew(List<MedicineDTO> medicinesNew) {
		this.medicinesNew = medicinesNew;
	}

	public List<InvestigationDTO> getInvestigation() {
		return investigation;
	}

	public void setInvestigation(List<InvestigationDTO> investigation) {
		this.investigation = investigation;
	}

	public PatientPrescriptionResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    

}
