package com.EhospitalApp.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.dto.NewPatientDTO;
import com.EhospitalApp.models.NewPatient;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.repo.NewPatientRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.service.OtpService;
import com.EhospitalApp.util.AddressFormatterUtil;
import com.EhospitalApp.util.AgeCalculator;
import com.EhospitalApp.util.ApiResponse;

@RestController
@RequestMapping("/new-patient")
public class NewPatientController {

	@Autowired
	private NewPatientRepository newPatientRepository;

	@Autowired
	private PatientDetailsRepository patientDetailsRepository;

	@Autowired
	private OtpService otpService;
	
	@Autowired
	private AddressFormatterUtil addressFormatterUtil;

	@PostMapping("/register")
	public ResponseEntity<Map<String, Object>> registerNewPatient(@RequestBody NewPatientDTO newPatientDTO) {

		List<PatientDetails> existingOldPatients = patientDetailsRepository.findByMobileNo(newPatientDTO.getMobileNo());

		if (existingOldPatients != null && !existingOldPatients.isEmpty()) {

			return ResponseEntity.ok(Map.of("status", false, "message",
					"A patient with this mobile number already exists in the main patient record."));
		}

		// 2. Check in NEW_PATIENT table
		NewPatient existingNewPat = newPatientRepository.findByMobileNo(newPatientDTO.getMobileNo());
		if (existingNewPat != null) {

			return ResponseEntity
					.ok(Map.of("status", false, "message", "A patient with this mobile number already exists."));
		}

		try {
			NewPatient entity = convertNewPatientDtotoEntity(newPatientDTO);

			NewPatient savedPatient = newPatientRepository.save(entity);

			return ResponseEntity.ok(Map.of("status", true, "message", "Patient registered successfully."));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("status", false, "message",
					"Failed to register patient. Please try again.", "error", e.getMessage() 
			));
		}
	}
	
	
	

	public NewPatient convertNewPatientDtotoEntity(NewPatientDTO dto) {

		if (dto == null) {
			return null;
		}
		
		String formattedAddress = addressFormatterUtil.formatAddress(dto.getAddress());

		NewPatient entity = new NewPatient();

		entity.setFirstName(dto.getFirstName());
		entity.setMiddleName(dto.getMiddleName());
		entity.setLastName(dto.getLastName());
		entity.setDateOfBirth(dto.getDateOfBirth());
		entity.setGender(dto.getGender());
		entity.setMobileNo(dto.getMobileNo());
		entity.setEmail(dto.getEmail());
		entity.setAddress(dto.getAddress());
		entity.setState(dto.getState());
		entity.setDistrict(dto.getDistrict());
		entity.setCountry(dto.getCountry());
		entity.setPincode(dto.getPincode());
		entity.setRelation(dto.getRelation());
		entity.setGuardian(dto.getGuardian());
		entity.setStateLgdCode(dto.getStateLgdCode());
		entity.setDistrictLgdCode(dto.getDistrictLgdCode());
		/*
		 * entity.setFathersName(dto.getFathersName());
		 * entity.setMotherName(dto.getMotherName());
		 */

		// Calculate age in required format e.g. "32 years 11 months 9 days"
		if (dto.getDateOfBirth() != null) {
			String ageStr = AgeCalculator.calculateAge(dto.getDateOfBirth());
			entity.setPatientAge(ageStr);
		}

		// Set system generated createdAt timestamp
		entity.setCreatedAt(LocalDateTime.now());

		return entity;
	}

	@GetMapping
	public List<NewPatient> getAllNewPatients() {
		return newPatientRepository.findAll();
	}

	@PostMapping("/send-otp")
	public ResponseEntity<Map<String, Object>> sendOtpToNewPatient(@RequestParam("mobileNumber") String mobileNumber) {
		Map<String, Object> response = new HashMap<>();

		NewPatient patient = newPatientRepository.findByMobileNo(mobileNumber);

		if (patient == null) {
			response.put("message", "Mobile number not registered.");
			response.put("otp", null);
			response.put("status", false);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		}

		String otp = otpService.generateOtp(mobileNumber);

		response.put("message", "OTP sent to your registered mobile number.");
		response.put("otp", otp);
		response.put("status", true);

		return ResponseEntity.ok(response);
	}
	
	
	
	
	


	
	

}
