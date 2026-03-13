package com.EhospitalApp.controller;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.dto.BillDetailsProjection;
import com.EhospitalApp.dto.InvestigationChargeDTO;
import com.EhospitalApp.dto.ReceiptCoreProjection;
import com.EhospitalApp.dto.ReceiptData;
import com.EhospitalApp.dto.ReceiptRequest;
import com.EhospitalApp.medicine.models.PatientInvestigation;
import com.EhospitalApp.medicine.models.PatientPrescriptionFinal;
import com.EhospitalApp.medicine.repo.PatientPrescriptionRepository;
import com.EhospitalApp.models.PatientBillProjection;
import com.EhospitalApp.repo.BillDetailsRepository;
import com.EhospitalApp.service.BillingService;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.MasSubtestChargeService;
import com.EhospitalApp.service.ReceiptMapper;
import com.EhospitalApp.util.ApiResponse;
import com.EhospitalApp.util.EncryptionService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/billing")
public class BillingController {

	@Autowired
	private BillingService billingService;
	
	@Autowired
	private  MasSubtestChargeService  masSubtestChargeService;

	@Autowired
	private BillDetailsRepository billDetailsRepository;

	@Autowired
	private ReceiptMapper receiptMapper;

	@Autowired
	private JWTService jwtService;

	@Autowired
	private EncryptionService encryptionService;
	
	@Autowired
	private PatientPrescriptionRepository patientPrescriptionRepository;

	/*
	 * @GetMapping("/patient-bills") public
	 * ResponseEntity<ApiResponse<List<PatientBillProjection>>>
	 * getPatientBills(@RequestParam("uhid") String uhid) { Long hospitalId = 4L; //
	 * static hospital ID try { List<PatientBillProjection> bills =
	 * billingService.getPatientBills(uhid, hospitalId);
	 * 
	 * if (bills.isEmpty()) { return ResponseEntity .ok(new ApiResponse<>(true,
	 * "No bills found for this patient", Collections.emptyList())); }
	 * 
	 * return ResponseEntity.ok(new ApiResponse<>(true,
	 * "Patient bills retrieved successfully", bills));
	 * 
	 * } catch (Exception e) {
	 * 
	 * return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR) .body(new
	 * ApiResponse<>(false, "Failed to retrieve patient bills: " + e.getMessage(),
	 * null)); } }
	 */

	@GetMapping("/patient-bills")
	public ResponseEntity<Map<String, String>> getPatientBills(@RequestParam String data, HttpServletRequest request) {

		try {

			String authHeader = request.getHeader("Authorization");
			if (authHeader == null || !authHeader.startsWith("Bearer ")) {
				return ResponseEntity.status(401).body(null);
			}
			String token = authHeader.substring(7);

			SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);

			String decryptedJson = encryptionService.decryptDataParam(data, sessionKey);

			ObjectMapper objectMapper = new ObjectMapper();
			Map<String, Object> params = objectMapper.readValue(decryptedJson, Map.class);
			String uhid = params.get("uhid").toString();
			Long hospitalId = 4L;

			List<PatientBillProjection> bills = billingService.getPatientBills(uhid, hospitalId);

			ApiResponse<List<PatientBillProjection>> apiResponse = new ApiResponse<>(true,
					bills.isEmpty() ? "No bills found for this patient" : "Patient bills retrieved successfully",
					bills);

			String encryptedResponse = encryptionService.encryptDataParam(apiResponse, sessionKey);

			// Step 7: Return encrypted response
			Map<String, String> encryptedMap = new HashMap<>();
			encryptedMap.put("data", encryptedResponse);
			return ResponseEntity.ok(encryptedMap);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	/*
	 * @GetMapping("/pdf") public ResponseEntity<byte[]>
	 * generateReceiptPdf(@RequestParam BigDecimal receiptNo, @RequestParam Integer
	 * receiptYear,
	 * 
	 * @RequestParam String cashBook) {
	 */

	@GetMapping("/pdf")
	public ResponseEntity<Map<String, String>> generateReceiptPdf(@RequestParam String data,
			HttpServletRequest request) {

		try {

			String authHeader = request.getHeader("Authorization");
			if (authHeader == null || !authHeader.startsWith("Bearer ")) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
			}

			String token = authHeader.substring(7);

			SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);
			String decryptedJson = encryptionService.decryptDataParam(data, sessionKey);

			ObjectMapper objectMapper = new ObjectMapper();
			JsonNode node = objectMapper.readTree(decryptedJson);

			BigDecimal receiptNo = new BigDecimal(node.get("receiptNo").asText());
			Integer receiptYear = node.get("receiptYear").asInt();
			String cashBook = node.get("cashBook").asText();

			ReceiptRequest receiptRequest = new ReceiptRequest();
			receiptRequest.setReceiptNo(receiptNo);
			receiptRequest.setReceiptYear(receiptYear);
			receiptRequest.setHospitalId(4);
			receiptRequest.setCashBook(cashBook);

			ReceiptCoreProjection receipt = billingService.findReceiptDetails(receiptRequest);

			List<BillDetailsProjection> billDetails = billDetailsRepository.findBillDetailsByReceipt(receiptNo,
					receiptYear, 4, cashBook);

			if (receipt == null) {
				return ResponseEntity.notFound().build();
			}

			ReceiptData mapToReceiptData = receiptMapper.mapToReceiptData(receipt, billDetails);


			byte[] pdfBytes = billingService.generateReceiptPdf(mapToReceiptData);
			
			String base64Pdf = Base64.getEncoder().encodeToString(pdfBytes);


			ApiResponse<String> apiResponse1 = new ApiResponse<>(true, "Receipt PDF generated successfully", base64Pdf);

			String encryptedResponse = encryptionService.encryptDataParam(apiResponse1, sessionKey);

			Map<String, String> responseMap = new HashMap<>();
			responseMap.put("data", encryptedResponse);
			return ResponseEntity.ok(responseMap);

			

		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}

	}
	
	
	
	@GetMapping("/getDueBill")
	public ApiResponse<List<InvestigationChargeDTO>> getDueBill(@RequestParam String regNo) {

		try {

			List<InvestigationChargeDTO> result = new ArrayList<>();

			List<PatientPrescriptionFinal> list = patientPrescriptionRepository.findByPatientIdUHIDWithDetails(regNo);

			if (list == null || list.isEmpty()) {
				return new ApiResponse<>(false, "No prescription found for this UHID", null);
			}

			Set<PatientInvestigation> investigations = list.get(0).getInvestigation();

			if (investigations != null && !investigations.isEmpty()) {

				for (PatientInvestigation inv : investigations) {

					InvestigationChargeDTO dto = masSubtestChargeService.getSubtestCharge(regNo, inv.getTestId(),
							inv.getSubtestId());

					if (dto != null) {
						result.add(dto);
					}
				}
			}

			return new ApiResponse<>(true, "Due bill fetched successfully", result);

		} catch (NumberFormatException e) {

			return new ApiResponse<>(false, "Invalid UHID format", null);

		} catch (RuntimeException e) {

			return new ApiResponse<>(false, e.getMessage(), null);

		} catch (Exception e) {

			return new ApiResponse<>(false, "Something went wrong while fetching due bill", null);
		}
	}
	
}
