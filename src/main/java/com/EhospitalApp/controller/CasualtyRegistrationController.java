package com.EhospitalApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.dto.CasualtyPatientDTO;
import com.EhospitalApp.models.CasualtyRegistration;
import com.EhospitalApp.repo.DepartmentsRepository;
import com.EhospitalApp.service.CasualtyRegistrationService;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.util.ApiResponse;
import com.EhospitalApp.util.EncryptionService;
import com.EhospitalApp.util.RequestDecryptor;
import com.EhospitalApp.util.ValidateTokenUtil;

@RestController
@RequestMapping("/api/casualty")
public class CasualtyRegistrationController {

	@Autowired
	private CasualtyRegistrationService service;
	
	@Autowired
	private  DepartmentsRepository departmentsRepository;
	
	@Autowired
	private JWTService jwtService;

	@Autowired
	private EncryptionService encryptionService;

	@Autowired
	private RequestDecryptor requestDecryptor;
	
	
	@Autowired
	private ValidateTokenUtil validateTokenUtil;

	@GetMapping("/patient")
	public ResponseEntity<ApiResponse<?>> getPatientByRegNo(@RequestParam String regNo) {

		List<CasualtyRegistration> patients = service.getPatientByRegNo(regNo);

		if (patients == null || patients.isEmpty()) {
	        ApiResponse<?> response = new ApiResponse<>(
	                false,
	                "No patient found with reg_no: " + regNo,
	                null
	        );
	        return ResponseEntity.status(404).body(response);
	    }

		 List<CasualtyPatientDTO> dtoList = patients.stream()
		            .map(this::convertToDTO)
		            .toList();

		    ApiResponse<List<CasualtyPatientDTO>> response = new ApiResponse<>(
		            true,
		            "Emergency visit history fetched successfully",
		            dtoList
		    );

	    return ResponseEntity.ok(response);
	}

	
	
	public CasualtyPatientDTO convertToDTO(CasualtyRegistration entity) {

        CasualtyPatientDTO dto = new CasualtyPatientDTO();

        dto.setMlc(entity.getMlc());
        dto.setMlcNo(entity.getMlcNo());
        dto.setDeptId(entity.getDeptId());
        String deptName = departmentsRepository.getDeptName(4,entity.getDeptId());
        dto.setDeptName(deptName);

        if (entity.getRegDate() != null) {
            dto.setVisitDate(entity.getRegDate().toString());
        }

        if (entity.getRegTime() != null) {
            dto.setVisitTime(entity.getRegTime().toLocalTime().toString());
        }

        return dto;
    }

}
