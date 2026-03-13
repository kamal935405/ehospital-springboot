package com.EhospitalApp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.models.NewPatient;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.models.Users;
import com.EhospitalApp.repo.NewPatientRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.service.OtpService;
import com.EhospitalApp.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@Tag(name = "User Verfication Apis", description = "Operations related to Users")
class UserController {

	@Autowired
	private UserService service;
	
	@Autowired
	private NewPatientRepository newPatientRepository;

	@Autowired
	private OtpService otpService;

	@Autowired
	private PatientDetailsRepository patientRepo;


	@PostMapping("/send-otp/mobile")
	@Operation(
		    summary = "Send OTP to Mobile Number",
		    description = "Generates and sends an OTP to the provided mobile number if registered."
		)
		@ApiResponses(value = {
		    @ApiResponse(responseCode = "200", description = "OTP sent successfully."),
		    @ApiResponse(responseCode = "404", description = "Mobile number not registered.")
		})
	public ResponseEntity<Map<String, Object>> sendOtpToMobile(
			@Parameter(description = "Mobile number of the user", required = true, example = "9876543210")
			@RequestParam("mobileNumber") String mobileNumber) {

	    Map<String, Object> response = new HashMap<>();

        List<PatientDetails> oldPatients = patientRepo.findByMobileNo(mobileNumber);
	    
	    if (!oldPatients.isEmpty()) {
	        response.put("message", "You are already registered. Please login using Mobile Number and UHID.");
	        response.put("otp", null);
	        response.put("status", false);
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	    }
	    
	    NewPatient newPatient = newPatientRepository.findByMobileNo(mobileNumber);
	    
	    if (newPatient == null) {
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
	
	
	
	@PostMapping("/send-otp/uhid")
	@Operation(
		    summary = "Send OTP by UHID",
		    description = "Generates and sends an OTP to the mobile number associated with the provided UHID (unique hospital ID) if found."
		)
		@ApiResponses(value = {
		    @ApiResponse(responseCode = "200", description = "OTP sent successfully to the registered mobile number."),
		    @ApiResponse(responseCode = "404", description = "UHID not found.")
		})
	public ResponseEntity<Map<String, Object>> sendOtpByUhid(
			@Parameter(description = "UHID (Unique Hospital ID) of the patient", required = true)
			@RequestParam("uhid") String uhid) {

	    Map<String, Object> response = new HashMap<>();
	    PatientDetails patient = patientRepo.findByRegNo(uhid);

	    if (patient == null) {
	        response.put("status", false);
	        response.put("message", "UHID not found.");
	        response.put("otp", null);
	        response.put("mobile", null);
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	    }

	    String mobileNumber = patient.getMobileNo();
	    String otp = otpService.generateOtp(mobileNumber);

	    response.put("status", true);
	    response.put("message", "OTP sent to the mobile number linked with UHID.");
	    response.put("otp", otp);
	    response.put("mobile", patient.getMobileNo());

	    return ResponseEntity.ok(response);
	}


	
	@PostMapping("/send-otp/mobile-uhid")
	@Operation(
	        summary = "Send OTP using both Mobile Number and UHID",
	        description = "Validates that the UHID and Mobile Number belong to the same patient and sends OTP."
	)
	@ApiResponses(value = {
	        @ApiResponse(responseCode = "200", description = "OTP sent successfully."),
	        @ApiResponse(responseCode = "404", description = "Patient not found or mismatch."),
	        @ApiResponse(responseCode = "400", description = "UHID and Mobile Number mismatch.")
	})
	public ResponseEntity<Map<String, Object>> sendOtpByMobileAndUhid(
	        @RequestParam("mobileNumber") String mobileNumber,
	        @RequestParam("uhid") String uhid) {

	    Map<String, Object> response = new HashMap<>();
	    
	    
	    List<PatientDetails> patientByMobile = patientRepo.findByMobileNo(mobileNumber);

	    if (patientByMobile.isEmpty()) {
	        // Mobile number does not exist in DB
	        response.put("status", false);
	        response.put("message", "Entered mobile number is not registered.");
	        response.put("otp", null);
	        response.put("mobile", null);
	        response.put("uhid", null);
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	    }

	    // --- Step 1: Check UHID exists ---
	    PatientDetails patientByUhid = patientRepo.findByRegNo(uhid);

	    if (patientByUhid == null) {
	        // UHID not found in DB
	        response.put("status", false);
	        response.put("message", "Entered UHID is not registered.");
	        response.put("otp", null);
	        response.put("mobile", null);
	        response.put("uhid", null);
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	    }

	    // --- Step 2: Check if mobile exists independently ---
	  

	    // --- Step 3: Now verify they belong to same patient ---
	    if (!patientByUhid.getMobileNo().equals(mobileNumber)) {

	        // Case A: Mobile is correct but UHID is wrong for this mobile
	        boolean mobileExistsButUhidWrong = patientByMobile.stream()
	                .noneMatch(p -> p.getRegNo().equals(uhid));

	        if (mobileExistsButUhidWrong) {
	            response.put("status", false);
	            response.put("message", "This UHID is not linked with this mobile number.");
	            response.put("otp", null);
	            response.put("mobile", null);
	            response.put("uhid", null);
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	        }

	        // Case B: UHID is correct but mobile number does not belong to this UHID
	        response.put("status", false);
	        response.put("message", "This mobile number is not linked with this UHID.");
	        response.put("otp", null);
	        response.put("mobile", null);
	        response.put("uhid", null);
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	    }

	    // --- Step 4: All good, generate OTP ---
	    String otp = otpService.generateOtp(mobileNumber);

	    response.put("status", true);
	    response.put("message", "OTP sent successfully.");
	    response.put("otp", otp);
	    response.put("mobile", mobileNumber);
	    response.put("uhid", uhid);

	    return ResponseEntity.ok(response);
	}
	
	
	@PostMapping("/send-otp-existing")
	public ResponseEntity<Map<String, Object>> sendOtpToExistingPatient(
	        @RequestParam("mobileNumber") String mobileNumber) {

	    Map<String, Object> response = new HashMap<>();

	    
	    List<PatientDetails> patients = patientRepo.findByMobileNo(mobileNumber);

	   
	    if (patients == null || patients.isEmpty()) {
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
