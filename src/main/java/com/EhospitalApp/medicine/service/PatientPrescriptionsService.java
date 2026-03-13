package com.EhospitalApp.medicine.service;

import com.EhospitalApp.medicine.dto.InvestigationDTO;
import com.EhospitalApp.medicine.dto.MedicineDTO;
import com.EhospitalApp.medicine.dto.PatientPrescriptionResponseDTO;
import com.EhospitalApp.medicine.models.PatientPrescription;
import com.EhospitalApp.medicine.models.PatientPrescriptionFinal;
import com.EhospitalApp.medicine.repo.PatientPrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PatientPrescriptionsService {

	@Autowired
    private PatientPrescriptionRepository repository;
	
	

	@Transactional(readOnly = true)
	public List<PatientPrescriptionResponseDTO> getByPatientUHID(String uhid) {

	    List<PatientPrescriptionFinal> prescriptions =
	            repository.findByPatientIdUHIDWithDetails(uhid);

	    return prescriptions.stream().map(p -> {

	        PatientPrescriptionResponseDTO dto =
	                new PatientPrescriptionResponseDTO();

	        dto.setId(p.getId());
	        dto.setPatientGeneralContentNote(p.getPatientGeneralContentNote());
	        dto.setPatientDiagnosis(p.getPatientDiagnosis());
	        dto.setPatientAdvise(p.getPatientAdvise());
	        dto.setPatientIdUHID(p.getPatientIdUHID());
	        dto.setCreatedAt(p.getCreatedAt());

	        // ✅ Medicines mapping
	        List<MedicineDTO> medicineDTOs = p.getMedicinesNew()
	                .stream()
	                .map(m -> {
	                    MedicineDTO md = new MedicineDTO();
	                    md.setMedicationDrugname(m.getMedicationDrugname());
	                    md.setMedicationDoses(m.getMedicationDoses());
	                    md.setMedicationFrequency(m.getMedicationFrequency());
	                    md.setMedicationDuration(m.getMedicationDuration());
	                    return md;
	                })
	                .toList();

	        dto.setMedicinesNew(medicineDTOs);

	        List<InvestigationDTO> investigationDTOs = p.getInvestigation()
	                .stream()
	                .map(i -> {
	                    InvestigationDTO idto = new InvestigationDTO();

	                    idto.setId(i.getId());
	                   // idto.setInvestTestname(i.getInvestTestname());
	                    idto.setInvestSubtestname(i.getInvestSubtestname());
	                    idto.setPrescriptionId(p.getId());

	                    return idto;
	                })
	                .toList();


	        dto.setInvestigation(investigationDTOs);

	        return dto;
	    }).toList();
	}

    
    public Optional<PatientPrescriptionFinal> getByUhidAndPrescriptionId(String patientIdUHID, Integer prescriptionId) {
        return repository.findByIdAndPatientIdUHID(prescriptionId, patientIdUHID);
    }

	
}
