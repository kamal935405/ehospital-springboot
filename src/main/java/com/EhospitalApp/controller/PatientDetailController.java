package com.EhospitalApp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.EhospitalApp.dto.NewPatientDTO;
import com.EhospitalApp.models.NewPatient;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.models.PatientSummaryDTO;
import com.EhospitalApp.repo.NewPatientRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.PatientService;
import com.EhospitalApp.util.AddressFormatterUtil;
import com.EhospitalApp.util.ApiResponse;
import com.EhospitalApp.util.EncryptionService;
import com.EhospitalApp.util.RequestDecryptor;

@RestController
@RequestMapping("/Patient")
public class PatientDetailController {

	@Autowired
	private PatientDetailsRepository patientDetailsRepository;

	@Autowired
	private NewPatientRepository newPatientRepository;

	@Autowired
	private RequestDecryptor requestDecryptor;

	@Autowired
	private EncryptionService encryptionService;

	@Autowired
	private JWTService jwtService;
	
	@Autowired
	private AddressFormatterUtil addressFormatterUtil;

	private final PatientService patientService;

	public PatientDetailController(PatientService patientService) {
		this.patientService = patientService;
	}
	
	
	
	@GetMapping("/getByHealthId")
	public ResponseEntity<PatientSummaryDTO> getPatientByHealthId(
	        @RequestParam("healthId") String healthId) {
	    
	    List<PatientDetails> patients = patientDetailsRepository.findByNationalHealthIdNo(healthId);
	    
	    if (patients.isEmpty()) {
	        return ResponseEntity.notFound().build();
	    }
	    
	    // Assuming health ID is unique, take the first patient
	    PatientDetails patient = patients.get(0);
	    
	    // Map to DTO
	    String fullName = String.join(" ", Optional.ofNullable(patient.getFirstName()).orElse(""),
	            Optional.ofNullable(patient.getMiddleName()).orElse(""),
	            Optional.ofNullable(patient.getLastName()).orElse("")).trim().toUpperCase();
	    
	    String genderStr;
	    Integer genderCode = patient.getGender();
	    if (genderCode != null) {
	        switch (genderCode) {
	            case 1:
	                genderStr = "Male";
	                break;
	            case 2:
	                genderStr = "Female";
	                break;
	            case 4:
	                genderStr = "Other";
	                break;
	            default:
	                genderStr = "Unknown";
	        }
	    } else {
	        genderStr = "Unknown";
	    }
	    
	   
	    
	    // Process address
	    
	    
	    PatientSummaryDTO result = new PatientSummaryDTO(patient.getRegNo(), patient.getMobileNo(), 
	            fullName, addressFormatterUtil.formatAddress(patient.getAddress()), patient.getEmail(), genderStr);
	    
	    return ResponseEntity.ok(result);
	}
	

	@GetMapping("/getByMobile")
	public ResponseEntity<List<PatientSummaryDTO>> getPatientByMobile(@RequestParam("mobileNo") String mobileNo) {

		List<PatientDetails> patients = patientDetailsRepository.findByMobileNo(mobileNo);

		if (patients.isEmpty()) {
			return ResponseEntity.notFound().build();
		}

		// Map to DTOs
		List<PatientSummaryDTO> result = patients.stream().map(patient -> {
			String fullName = String.join(" ", Optional.ofNullable(patient.getFirstName()).orElse(""),
					Optional.ofNullable(patient.getMiddleName()).orElse(""),
					Optional.ofNullable(patient.getLastName()).orElse("")).trim().toUpperCase();

			String genderStr;
			Integer genderCode = patient.getGender();
			if (genderCode != null) {
				switch (genderCode) {
				case 1:
					genderStr = "Male";
					break;
				case 2:
					genderStr = "Female";
					break;
				case 4:
					genderStr = "Other";
					break;
				default:
					genderStr = "Unknown";
				}
			} else {
				genderStr = "Unknown";
			}

			// Process address
			String rawAddress = Optional.ofNullable(patient.getAddress()).orElse("");
			String cleanAddress = addressFormatterUtil.formatAddress(rawAddress);

			return new PatientSummaryDTO(patient.getRegNo(), patient.getMobileNo(), fullName, cleanAddress,
					patient.getEmail(), genderStr);
		}).collect(Collectors.toList());

		return ResponseEntity.ok(result);
	}

	@GetMapping("/getByRegNoAndMobile")
	public ResponseEntity<?> getFullPatientByRegNoAndMobile(@RequestParam("regNo") String regNo,
			@RequestParam("mobileNo") String mobileNo) {

		Optional<PatientDetails> optionalPatient = patientDetailsRepository.findByRegNoAndMobileNo(regNo, mobileNo);

		if (optionalPatient.isEmpty()) {
			Map<String, Object> response = new HashMap<>();
			response.put("status", false);
			response.put("message", "Patient not found with the given UHID and mobile number.");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		}

		PatientDetails patient = optionalPatient.get();
		patient.setFirstName(patient.getFirstName().toUpperCase());
		patient.setMiddleName(patient.getMiddleName().toUpperCase());
		patient.setLastName(patient.getLastName().toUpperCase());
		patient.setAddress(addressFormatterUtil.formatAddress(patient.getAddress()));
		
		

		// Wrap with status and message
		Map<String, Object> response = new HashMap<>();
		response.put("status", true);
		response.put("message", "Patient found successfully.");
		response.put("data", patient);

		return ResponseEntity.ok(response);
	}

	@GetMapping("/new-patient/by-mobile")
	public ResponseEntity<?> getNewPatientByMobile(@RequestParam("mobileNo") String mobileNo) {

		mobileNo = mobileNo.trim();
		NewPatient newPatient = newPatientRepository.findByMobileNo(mobileNo);

		if (newPatient != null) {
			NewPatientDTO newPatientDTO = convertToDTO(newPatient);

			ApiResponse<NewPatientDTO> response = new ApiResponse<>(true, "New patient found successfully.",
					newPatientDTO);

			return ResponseEntity.ok(response);
		}

		ApiResponse<NewPatient> response = new ApiResponse<>(false,
				"New patient not found with the given mobile number.", null);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}

	public NewPatientDTO convertToDTO(NewPatient entity) {
		NewPatientDTO dto = new NewPatientDTO();

		dto.setFirstName(entity.getFirstName());
		dto.setMiddleName(entity.getMiddleName());
		dto.setLastName(entity.getLastName());
		dto.setDateOfBirth(entity.getDateOfBirth());
		dto.setGender(entity.getGender());
		dto.setMobileNo(entity.getMobileNo());
		dto.setEmail(entity.getEmail());
		dto.setAddress(addressFormatterUtil.formatAddress(entity.getAddress()));
		dto.setState(entity.getState());
		dto.setDistrict(entity.getDistrict());
		dto.setCountry(entity.getCountry());
		dto.setPincode(entity.getPincode());
		dto.setRelation(entity.getRelation());
		dto.setGuardian(entity.getGuardian());
		dto.setStateLgdCode(entity.getStateLgdCode());
		dto.setDistrictLgdCode(entity.getDistrictLgdCode());

		return dto;
	}
	
	
	

	@GetMapping("/moblieVerify/api")
	public ResponseEntity<ApiResponse<Integer>> verifyUser(@RequestParam String mobileNo) {

		ApiResponse<Integer> response = this.verifyUserByMobile(mobileNo);
		return ResponseEntity.ok(response);
	}
	
	
	
	public ApiResponse<Integer> verifyUserByMobile(String mobileNo) {

		List<PatientDetails> patients = patientDetailsRepository.findByMobileNo(mobileNo);
		if (patients != null && !patients.isEmpty()) {
			return new ApiResponse<>(true, "User exists in main patient table", 1);
		}

		NewPatient newPatient = newPatientRepository.findByMobileNo(mobileNo);
		if (newPatient != null) {
			return new ApiResponse<>(true, "User exists in new patient table", 2);
		}

		return new ApiResponse<>(true, "User does not exist in any table", 3);
	}
	
	

	/*
	 * @GetMapping("/searchByUhid") public ResponseEntity<?>
	 * searchPatientsByRegNo(@RequestParam("regNo") String regNo) {
	 * 
	 * List<PatientSearchProjection> patients =
	 * patientService.searchPatientsByRegNo(regNo);
	 * 
	 * 
	 * if (patients == null || patients.isEmpty()) { // Create an error response
	 * when no patients are found Map<String, Object> response = new HashMap<>();
	 * response.put("status", false); response.put("message",
	 * "No patients found with the given registration number."); return
	 * ResponseEntity.status(HttpStatus.NOT_FOUND).body(response); }
	 * 
	 * 
	 * Map<String, Object> response = new HashMap<>(); response.put("status", true);
	 * response.put("message", "Patients found successfully."); response.put("data",
	 * patients);
	 * 
	 * return ResponseEntity.ok(response); }
	 */

	/*
	 * @GetMapping("/searchByUhid") public ResponseEntity<Map<String, Object>>
	 * searchPatientsByRegNo(@RequestParam("data") String data, HttpServletRequest
	 * request) { Map<String, Object> response = new HashMap<>();
	 * 
	 * try { // 🔐 Decrypt the incoming data Map<String, String> decryptedParams =
	 * requestDecryptor.decryptRequestData(data, request);
	 * 
	 * // 📦 Extract regNo from decrypted data String regNo =
	 * decryptedParams.get("regNo");
	 * 
	 * List<PatientSearchProjection> patients =
	 * patientService.searchPatientsByRegNo(regNo);
	 * 
	 * if (patients == null || patients.isEmpty()) { response.put("status", false);
	 * response.put("message",
	 * "No patients found with the given registration number."); return
	 * ResponseEntity.status(HttpStatus.NOT_FOUND).body(response); }
	 * 
	 * // 🔐 Encrypt the patient list before sending it in the response SecretKey
	 * sessionKey =
	 * jwtService.getSessionKeyFromToken(request.getHeader("Authorization").
	 * substring(7)); String encryptedData = encryptionService.encryptData(patients,
	 * sessionKey);
	 * 
	 * response.put("status", true); response.put("message",
	 * "Patients found successfully."); response.put("data", encryptedData);
	 * 
	 * return ResponseEntity.ok(response);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); response.put("status", false);
	 * response.put("message", "Error fetching patient details: " + e.getMessage());
	 * return
	 * ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response); } }
	 */

	/*
	 * @GetMapping("/searchByUhid") public ResponseEntity<?>
	 * searchPatientsByRegNo(@RequestParam("data") String data, HttpServletRequest
	 * request) { Map<String, Object> response = new HashMap<>();
	 * 
	 * try { Map<String, String> decryptedParams =
	 * requestDecryptor.decryptRequestData(data, request); String regNo =
	 * decryptedParams.get("regNo");
	 * 
	 * List<PatientSearchProjection> patients =
	 * patientService.searchPatientsByRegNo(regNo);
	 * 
	 * if (patients == null || patients.isEmpty()) { response.put("status", false);
	 * response.put("message",
	 * "No patients found with the given registration number.");
	 * response.put("data", null); return ResponseEntity.ok(response); }
	 * 
	 * SecretKey sessionKey =
	 * jwtService.getSessionKeyFromToken(request.getHeader("Authorization").
	 * substring(7)); String encryptedData = encryptionService.encryptData(patients,
	 * sessionKey);
	 * 
	 * 
	 * response.put("status", true); response.put("message",
	 * "Patients found successfully."); response.put("data", patients);
	 * 
	 * return ResponseEntity.ok(response);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); response.put("status", false);
	 * response.put("message", "Error fetching patient details: " + e.getMessage());
	 * response.put("data", null); return ResponseEntity.ok(response); } }
	 * 
	 * 
	 * 
	 * @GetMapping("/searchByMobile") public ResponseEntity<?>
	 * searchPatientsByMobileNo(@RequestParam("mobileNo") String mobileNo) {
	 * List<PatientSearchProjection> patients =
	 * patientService.searchPatientsByMobileNo(mobileNo);
	 * 
	 * 
	 * if (patients == null || patients.isEmpty()) { // Create an error response
	 * when no patients are found Map<String, Object> response = new HashMap<>();
	 * response.put("status", false); response.put("message",
	 * "No patients found with the given mobile number."); return
	 * ResponseEntity.status(HttpStatus.NOT_FOUND).body(response); }
	 * 
	 * 
	 * Map<String, Object> response = new HashMap<>(); response.put("status", true);
	 * response.put("message", "Patients found successfully."); response.put("data",
	 * patients);
	 * 
	 * return ResponseEntity.ok(response); }
	 * 
	 * 
	 * @GetMapping("/searchByMobile") public ResponseEntity<Map<String, Object>>
	 * searchPatientsByMobileNo(@RequestParam("data") String data,
	 * HttpServletRequest request) { Map<String, Object> response = new HashMap<>();
	 * 
	 * try { // 🔐 Step 1: Decrypt the incoming 'data' parameter Map<String, String>
	 * decryptedParams = requestDecryptor.decryptRequestData(data, request);
	 * 
	 * // 📱 Step 2: Extract the mobile number String mobileNo =
	 * decryptedParams.get("mobileNo");
	 * 
	 * // 🔎 Step 3: Search for patients List<PatientSearchProjection> patients =
	 * patientService.searchPatientsByMobileNo(mobileNo);
	 * 
	 * if (patients == null || patients.isEmpty()) { response.put("status", false);
	 * response.put("message", "No patients found with the given mobile number.");
	 * return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response); }
	 * 
	 * // 🔐 Step 4: Encrypt response data SecretKey sessionKey =
	 * jwtService.getSessionKeyFromToken(request.getHeader("Authorization").
	 * substring(7)); String encryptedData = encryptionService.encryptData(patients,
	 * sessionKey); // ✅ same method as you created earlier
	 * 
	 * // ✅ Step 5: Build success response response.put("status", true);
	 * response.put("message", "Patients found successfully."); response.put("data",
	 * encryptedData);
	 * 
	 * return ResponseEntity.ok(response);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); response.put("status", false);
	 * response.put("message", "Error searching patient by mobile number: " +
	 * e.getMessage()); return
	 * ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response); } }
	 */

}
