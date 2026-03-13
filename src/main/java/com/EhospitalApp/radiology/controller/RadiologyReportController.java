package com.EhospitalApp.radiology.controller;

import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.radiology.dto.RadiologyReportDTO;
import com.EhospitalApp.radiology.models.DiagnosticReportRadiology;
import com.EhospitalApp.radiology.service.RadiologyReportService;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.util.ApiResponse;
import com.EhospitalApp.util.EncryptionService;
import com.EhospitalApp.util.RequestDecryptor;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/ris")
public class RadiologyReportController {

	@Autowired
	private RadiologyReportService radiologyReportService;

	@Autowired
	private JWTService jwtService;

	@Autowired
	private EncryptionService encryptionService;
	
	@Autowired
	private RequestDecryptor requestDecryptor;

	/*
	 * @GetMapping("/reports-byUhid") public
	 * ResponseEntity<ApiResponse<List<RadiologyReportDTO>>>
	 * getReports(@RequestParam String uhid) { ApiResponse<List<RadiologyReportDTO>>
	 * response = radiologyReportService.getReportsByRegNo(uhid); return
	 * ResponseEntity.ok(response); }
	 */

	@GetMapping("/reports-byUhid")
	public ResponseEntity<Map<String, String>> getReports(@RequestParam String data, HttpServletRequest request) {
		try {
			// 1. Get JWT token from Authorization header
			String authHeader = request.getHeader("Authorization");
			if (authHeader == null || !authHeader.startsWith("Bearer ")) {
				return ResponseEntity.status(401).body(null);
			}

			// 2. Extract the token (remove "Bearer " prefix)
			String token = authHeader.substring(7);

			// 3. Extract session key from token
			SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);

			// 4. Decrypt the input 'data' parameter
			String decryptedJson = encryptionService.decryptDataParam(data, sessionKey);

			// 5. Convert decrypted JSON to Map and extract 'uhid'
			ObjectMapper objectMapper = new ObjectMapper();
			Map<String, String> decryptedParams = objectMapper.readValue(decryptedJson, Map.class);
			String uhid = decryptedParams.get("uhid");

			// 6. Fetch report data using the original service
			ApiResponse<List<RadiologyReportDTO>> response = radiologyReportService.getReportsByRegNo(uhid);

			// 7. Encrypt the full response using the session key
			String encryptedResponse = encryptionService.encryptDataParam(response, sessionKey);

			// 8. Wrap encrypted response into a map
			Map<String, String> responseMap = new HashMap<>();
			responseMap.put("data", encryptedResponse);

			// 9. Return encrypted response
			return ResponseEntity.ok(responseMap);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).build();
		}
	}

	/*
	 * @GetMapping("/get-report-pdf") public ResponseEntity<byte[]>
	 * getReportPdf(@RequestParam(required = false) Integer reportId,
	 * 
	 * @RequestParam(required = false) Integer accNo) {
	 * 
	 * String report = radiologyReportService.getRawReportByReportIdOrAccNo(4,
	 * reportId, accNo);
	 * 
	 * if (report == null) { return ResponseEntity.notFound().build(); }
	 * 
	 * try { // Decode base64 to byte array byte[] pdfBytes =
	 * java.util.Base64.getDecoder().decode(report); String filename = "report.pdf";
	 * return ResponseEntity.ok().header("Content-Type", "application/pdf")
	 * .header("Content-Disposition", "inline; filename=\"" + filename +
	 * "\"").body(pdfBytes);
	 * 
	 * } catch (IllegalArgumentException ex) { return
	 * ResponseEntity.badRequest().build(); } }
	 */
	
	
	
	@GetMapping("/get-report-pdf")
	public ResponseEntity<Map<String, String>> getReportPdf(
	        @RequestParam String data,
	        HttpServletRequest request) {

	    Map<String, String> response = new HashMap<>();

	    try {
	       
	        Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(data, request);

	        Integer hospitalId = Integer.parseInt(decryptedParams.getOrDefault("hospitalId", "4"));
	        Integer reportId = decryptedParams.containsKey("reportId") ? Integer.parseInt(decryptedParams.get("reportId")) : null;
	        Integer accNo = decryptedParams.containsKey("accNo") ? Integer.parseInt(decryptedParams.get("accNo")) : null;

	        
	        String report = radiologyReportService.getRawReportByReportIdOrAccNo(hospitalId, reportId, accNo);

	        if (report == null) {
	            response.put("status", "false");
	            response.put("message", "No report found for the given parameters.");
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	        }

	       
	        byte[] pdfBytes = Base64.getDecoder().decode(report);

	        
	        String authHeader = request.getHeader("Authorization");
	        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
	        }

	        String token = authHeader.substring(7);
	        SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);
	        String encryptedPdf = encryptionService.encryptDataBytes(pdfBytes, sessionKey);

	       
	        
	        
	        response.put("data", encryptedPdf);
	        return ResponseEntity.ok(response);
	        
			/*
			 * response.put("data", encryptedPdf); response.put("status", "true");
			 * response.put("message", "Report PDF retrieved successfully.");
			 * 
			 * return ResponseEntity.ok(response);
			 */

	    } catch (Exception e) {
	        e.printStackTrace();
	        response.put("status", "false");
	        response.put("message", "Error fetching report PDF: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	    }
	}

}
