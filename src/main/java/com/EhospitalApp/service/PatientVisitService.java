package com.EhospitalApp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.VisitedDeptProjection;
import com.EhospitalApp.dto.VisitedDeptResponse;
import com.EhospitalApp.repo.PatientDetailsRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class PatientVisitService {

	private final PatientDetailsRepository patientDetailsRepository;

	public PatientVisitService(PatientDetailsRepository patientDetailsRepository) {
		this.patientDetailsRepository = patientDetailsRepository;
	}
	
	
	public List<VisitedDeptResponse> getVisitedDeptListNative(Integer hospitalId, String regNo) {
		List<VisitedDeptProjection> results = patientDetailsRepository.findVisitedDepartments(hospitalId,
				regNo);
		
		return results.stream()
		        .map(this::mapProjectionToResponse)
		        .collect(Collectors.toList());
		
	}
	
	
	
	private VisitedDeptResponse mapProjectionToResponse(VisitedDeptProjection projection) {
	    VisitedDeptResponse response = new VisitedDeptResponse();
	    response.setNoOfVisit(String.valueOf(projection.getNoOfVisit()));
	    response.setDeptId(projection.getDeptId());
	    response.setUnitId(projection.getUnitId());
	    response.setClinicId(projection.getClinicId());
	    response.setDoctorId(projection.getDoctorId());
	    response.setHospitalId(String.valueOf(projection.getHospitalId()));
	    response.setDeptName(projection.getDeptName());
	    response.setUnitName(projection.getUnitName());
	    response.setClinicName(projection.getClinicName());
	    response.setDocName(projection.getDocName());
	    return response;
	}

}
