package com.EhospitalApp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.CaseSheetAIIMSBean;
import com.EhospitalApp.dto.PatientAdmissionProjection;
import com.EhospitalApp.repo.PatientAdmissionRepository;

@Service
public class PatientAdmissionService {

	private final PatientAdmissionRepository repository;
	
	private final CaseSheetDataService caseSheetDataService;

	public PatientAdmissionService(PatientAdmissionRepository repository,CaseSheetDataService caseSheetDataService) {
		this.repository = repository;
		this.caseSheetDataService=caseSheetDataService;
	}

	public List<PatientAdmissionProjection> getAdmissionSlip(String regNo) {
		return repository.findActiveAdmissionsByRegNo(regNo).stream().filter(p -> p.getIpdAdmissionId() != null)
				.toList();
	}

	public CaseSheetAIIMSBean getFaceSheetData(String hospital_id, String reg_no, String admission_id) {
		return caseSheetDataService.setCaseSheetData(hospital_id, reg_no, admission_id);
	}

}
