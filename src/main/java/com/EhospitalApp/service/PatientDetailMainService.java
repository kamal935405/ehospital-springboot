package com.EhospitalApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.EhospitalApp.models.PatientDetailMain;
import com.EhospitalApp.repo.PatientDetailMainRepository;

@Service
public class PatientDetailMainService {
	
	
	private final PatientDetailMainRepository patientDetailMainRepository;
	
	
	public PatientDetailMainService(PatientDetailMainRepository patientDetailMainRepository) {
        this.patientDetailMainRepository = patientDetailMainRepository;
    }


	public List<PatientDetailMain> findByRegNoAndMobileNo(String regNo, String pMobileNo) {
		List<PatientDetailMain> findByRegNoAndPMobileNoNative = patientDetailMainRepository.findByRegNoAndPMobileNoNative(regNo, pMobileNo);
		
		return patientDetailMainRepository.findByRegNoAndPMobileNo(regNo, pMobileNo);
	}
	
	
	

}
