package com.EhospitalApp.controller;

import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.dto.CaseSheetAIIMSBean;
import com.EhospitalApp.dto.PatientAdmissionProjection;
import com.EhospitalApp.service.CaseSheetDataService;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.PatientAdmissionService;
import com.EhospitalApp.util.EncryptionService;
import com.EhospitalApp.util.RequestDecryptor;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/patient")
public class PatientAdmissionController {

	@Autowired
	private RequestDecryptor requestDecryptor;

	@Autowired
	private EncryptionService encryptionService;

	@Autowired
	private JWTService jwtService;

	private final PatientAdmissionService service;

	private final CaseSheetDataService caseSheetService;

	public PatientAdmissionController(PatientAdmissionService service, CaseSheetDataService caseSheetService) {
		this.service = service;
		this.caseSheetService = caseSheetService;
	}
	
	

	
	
	@GetMapping("/admissions")
	public ResponseEntity<?> getPatientAdmissions(@RequestParam("data") String data, HttpServletRequest request) {

		Map<String, Object> response = new HashMap<>();

		try {

			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(data, request);
			String regNo = decryptedParams.get("regNo");

			List<PatientAdmissionProjection> admissions = service.getAdmissionSlip(regNo);
			

			SecretKey sessionKey = jwtService.getSessionKeyFromToken(request.getHeader("Authorization").substring(7));

			if (admissions == null || admissions.isEmpty()) {
				String encryptedEmptyData = encryptionService.encryptDataAdmissions(Collections.emptyList(), sessionKey);
				
				response.put("status", false);
				response.put("message", "No admission records found for the given registration number.");
				 response.put("data", encryptedEmptyData); 
		            return ResponseEntity.ok(response);
			}

			
			String encryptedData = encryptionService.encryptDataAdmissions(admissions, sessionKey);

			response.put("status", true);
			response.put("message", "Patient admission records fetched successfully.");
			response.put("data", encryptedData);

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			
			e.printStackTrace();
			response.put("status", false);
			response.put("message", "Error fetching patient admission data: " + e.getMessage());
			response.put("data", null);
			return ResponseEntity.ok(response);
		}
	}
	
	
	/*
	 * @GetMapping("/admissionsTesting") public ResponseEntity<?>
	 * getPatientAdmissionsTesting(
	 * 
	 * @RequestParam("regNo") String regNo) {
	 * 
	 * Map<String, Object> response = new HashMap<>();
	 * 
	 * try {
	 * 
	 * // Direct service call (no decryption) List<PatientAdmissionProjection>
	 * admissions = service.getAdmissionSlip(regNo);
	 * 
	 * if (admissions == null || admissions.isEmpty()) {
	 * 
	 * response.put("status", false); response.put("message",
	 * "No admission records found for the given registration number.");
	 * response.put("data", Collections.emptyList());
	 * 
	 * return ResponseEntity.ok(response); }
	 * 
	 * // Return plain data (no encryption) response.put("status", true);
	 * response.put("message", "Patient admission records fetched successfully.");
	 * response.put("data", admissions);
	 * 
	 * return ResponseEntity.ok(response);
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * 
	 * response.put("status", false); response.put("message",
	 * "Error fetching patient admission data: " + e.getMessage());
	 * response.put("data", null);
	 * 
	 * return ResponseEntity.ok(response); } }
	 */

	

	/*
	 * @GetMapping("/admissions") public ResponseEntity<?>
	 * getPatientAdmissions(@RequestParam("regNo") String regNo) {
	 * 
	 * Map<String, Object> response = new HashMap<>();
	 * 
	 * try {
	 * 
	 * // Fetch admission data directly List<PatientAdmissionProjection> admissions
	 * = service.getAdmissionSlip(regNo);
	 * 
	 * if (admissions == null || admissions.isEmpty()) { response.put("status",
	 * false); response.put("message",
	 * "No admission records found for the given registration number.");
	 * response.put("data", null); return ResponseEntity.ok(response); }
	 * 
	 * response.put("status", true); response.put("message",
	 * "Patient admission records fetched successfully."); response.put("data",
	 * admissions);
	 * 
	 * return ResponseEntity.ok(response);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); response.put("status", false);
	 * response.put("message", "Error fetching patient admission data: " +
	 * e.getMessage()); response.put("data", null); return
	 * ResponseEntity.ok(response); } }
	 */
	 

	
	@SuppressWarnings("unchecked")
	@GetMapping("/facesheet/pdf")
	public ResponseEntity<Map<String, String>> getFaceSheetPdf(

			@RequestParam("data") String data, HttpServletRequest request) {
		try {

			String authHeader = request.getHeader("Authorization");
			if (authHeader == null || !authHeader.startsWith("Bearer ")) {
				return ResponseEntity.status(401).body(null);
			}

			String token = authHeader.substring(7);
			SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);

			String decryptedJson = encryptionService.decryptDataParam(data, sessionKey);

			ObjectMapper objectMapper = new ObjectMapper();
			Map<String, String> decryptedParams = objectMapper.readValue(decryptedJson, Map.class);

			String hospital_id = decryptedParams.get("hospital_id");
			String reg_no = decryptedParams.get("reg_no");
			String admission_id = decryptedParams.get("admission_id");

			// Fetch Face Sheet Data 
			CaseSheetAIIMSBean faceSheetData =
			service.getFaceSheetData(hospital_id, reg_no, admission_id);

			// Generate PDF (byte[]) 
			byte[] pdfBytes =
			caseSheetService.generateFaceSheetPdf(faceSheetData);

			// Encrypt PDF 
			String encryptedPdfBase64 =encryptionService.encryptDataBytes(pdfBytes, sessionKey);

			// Prepare Response
			Map<String, String> response = new HashMap<>();
			response.put("data", encryptedPdfBase64);

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).build();
		}
	}
	 
	 
	
	
	

	
	
	
	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @GetMapping("/facesheet/pdf") public ResponseEntity<Map<String, String>>
	 * getFaceSheetPdf(
	 * 
	 * @RequestParam("data") String data, HttpServletRequest request) { try {
	 * 
	 * String authHeader = request.getHeader("Authorization"); if (authHeader ==
	 * null || !authHeader.startsWith("Bearer ")) { return
	 * ResponseEntity.status(401).body(null); }
	 * 
	 * String token = authHeader.substring(7); SecretKey sessionKey =
	 * jwtService.getSessionKeyFromToken(token);
	 * 
	 * String decryptedJson = encryptionService.decryptDataParam(data, sessionKey);
	 * 
	 * ObjectMapper objectMapper = new ObjectMapper(); Map<String, String>
	 * decryptedParams = objectMapper.readValue(decryptedJson, Map.class);
	 * 
	 * String hospital_id = decryptedParams.get("hospital_id"); String reg_no =
	 * decryptedParams.get("reg_no"); String admission_id =
	 * decryptedParams.get("admission_id");
	 * 
	 * // Fetch Face Sheet Data CaseSheetAIIMSBean faceSheetData =
	 * service.getFaceSheetData(hospital_id, reg_no, admission_id);
	 * 
	 * // Generate PDF (byte[]) byte[] pdfBytes =
	 * caseSheetService.generateFaceSheetPdf(faceSheetData);
	 * 
	 * // Encrypt PDF String encryptedPdfBase64
	 * =encryptionService.encryptDataBytes(pdfBytes, sessionKey);
	 * 
	 * // Prepare Response Map<String, String> response = new HashMap<>();
	 * response.put("data", encryptedPdfBase64);
	 * 
	 * return ResponseEntity.ok(response);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); return
	 * ResponseEntity.status(500).build(); } }
	 */
	 

	
	


}
