package com.EhospitalApp.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.PatientSearchProjection;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.repo.PatientVisitDetailRepository;

@Service
public class PatientService {

	private PatientDetailsRepository patientDetailsRepository;
	
    @Autowired
    private PatientVisitDetailRepository patientVisitDetailRepository;

	public PatientService(PatientDetailsRepository patientDetailsRepository) {
		this.patientDetailsRepository = patientDetailsRepository;
	}

	/*
	 * public List<PatientSearchProjection> searchPatientsByRegNo(String regNo) {
	 * return patientDetailsRepository.searchPatientsByRegNo(regNo); }
	 * 
	 * public List<PatientSearchProjection> searchPatientsByMobileNo(String
	 * mobileNo) { return
	 * patientDetailsRepository.searchPatientsByMobileNo(mobileNo); }
	 */

	public BigDecimal getDeptNoFromUHID(String UHID, int hospitalId) {
	    if (UHID == null || UHID.isEmpty() || hospitalId <= 0) {
	        return BigDecimal.ZERO;
	    }

	    List<BigDecimal> deptNos = patientVisitDetailRepository.findDeptNoByRegNoAndHospitalIdOrderByVisitDateDesc(UHID.trim(), hospitalId);
	    return deptNos.isEmpty() ? BigDecimal.ZERO : deptNos.get(0);
	}

	
	 

}
