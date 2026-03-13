package com.EhospitalApp.controller;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.EhospitalApp.corelab.service.CoreLabResultService;
import com.EhospitalApp.dto.LabReportDTO;
import com.EhospitalApp.dto.LabReportMainDTO;
import com.EhospitalApp.dto.LabReportPdfRequest;
import com.EhospitalApp.dto.analyzerReportBean;
import com.EhospitalApp.models.LabObservationEntryMain;
import com.EhospitalApp.models.MasLabReportConfiguration;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.LabReportService;
import com.EhospitalApp.util.ApiResponse;
import com.EhospitalApp.util.EncryptionService;
import com.EhospitalApp.util.PdfGeneratorUtil;
import com.EhospitalApp.util.RequestDecryptor;

import io.jsonwebtoken.lang.Collections;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/lab-reports")
public class LabControllerMain {

	@Autowired
	private LabReportService service;

	@Autowired
	private CoreLabResultService coreLabResultService;

	@Autowired
	private RequestDecryptor requestDecryptor;

	@Autowired
	private EncryptionService encryptionService;

	@Autowired
	private JWTService jwtService;

	private TemplateEngine templateEngine;

	public LabControllerMain(TemplateEngine templateEngine) {
		this.templateEngine = templateEngine;
	}

	@GetMapping("/patient")
	public ResponseEntity<Map<String, String>> getReportsByRegNoAndHospitalId(

			@RequestParam String data, HttpServletRequest request) {

		try {
			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(data, request);
			String regNo = decryptedParams.get("regNo");
			int hospitalId = Integer.parseInt(decryptedParams.get("hospitalId"));

			List<LabReportDTO> reports = service.fetchSampleDetailsByRegNoAndHospitalId(regNo, hospitalId);

			ApiResponse<List<LabReportDTO>> apiResponse = reports.isEmpty()
					? new ApiResponse<>(true, "No reports found", Collections.emptyList())
					: new ApiResponse<>(true, "Data fetched successfully", reports);

			SecretKey sessionKey = requestDecryptor.getSessionKeyFromRequest(request);
			String encrypted = encryptionService.encryptDataParam(apiResponse, sessionKey);

			Map<String, String> response = new HashMap<>();
			response.put("data", encrypted);

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}

	}

	//@GetMapping("/by-regno")
	public ResponseEntity<?> getReportsByRegNo(@RequestParam("" + "") String regNo) {
		List<LabObservationEntryMain> reports = service.getReportsByRegNo(regNo);

		Map<String, Object> response = new HashMap<>();
		if (reports.isEmpty()) {
			response.put("status", false);
			response.put("message", "No lab reports found for the given registration number.");
			response.put("data", Collections.emptyList());
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		}

		response.put("status", true);
		response.put("message", "Lab reports found successfully.");
		response.put("data", reports);
		return ResponseEntity.ok(response);
	}

	// this method is used for generating lab report
	//@GetMapping("/lab/html")
	public ResponseEntity<String> getLabReportHtml(@RequestParam Long reportId, @RequestParam Integer reportYear,
			@RequestParam Integer hospitalId, @RequestParam Integer labCenterId) throws Exception {
		// fetch report header and footer from this
		MasLabReportConfiguration config = service.getConfig(hospitalId, labCenterId).orElse(null);

		Map<String, Object> model = new HashMap<>();

		if (config != null) {
			List<String> header1Lines = service.safeSplit(config.getHeader1());
			List<String> header2Lines = service.safeSplit(config.getHeader2());
			List<String> header3Lines = service.safeSplit(config.getHeader3());

			model.put("header1Lines", header1Lines);
			model.put("header2Lines", header2Lines);
			model.put("header3Lines", header3Lines);
			model.put("logoScr1", service.toBase64DataUri("src/main/resources/static" + config.getLogoSrc(), "jpg"));
			model.put("leftFooter", config.getLeftFooter());
			model.put("middleFooter", config.getMiddleFooter());
			model.put("rightFooter", config.getRightFooter());
			model.put("bottomInfo1", config.getBottomInfo1());
			model.put("bottomInfo2", config.getBottomInfo2());
			model.put("bottomInfo3", config.getBottomInfo3());
			model.put("logoScr", service.toBase64DataUri("src/main/resources/static" + config.getLogoSrc(), "jpg"));
		}

		model.put("hospitalName", "AIIMS Hospital");
		model.put("hospitalAddress1", "Some Address");
		model.put("labCentreName", "Central Lab");
		model.put("uhid", "123456");
		model.put("regDate", "2025-05-29");
		model.put("patName", "John Doe");
		model.put("testResults", List.of(/* your test results as objects */));
		model.put("disclaimerDescStr", "Report disclaimer text");

		Context context = new Context();
		context.setVariables(model);
		String htmlContent = templateEngine.process("report-template.html", context);

		// Return as HTML response
		return ResponseEntity.ok().contentType(MediaType.TEXT_HTML).body(htmlContent);
	}

	

	
	@GetMapping("/lab/pdf")
	public ResponseEntity<Map<String, String>> getLabReportPdf(@RequestParam String data, HttpServletRequest request) {
		Map<String, String> response = new HashMap<>();

		String reportGenaratedFrom = "L001";

		try {

			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(data, request);

			// 🔍 Extract parameters from decrypted map BigDecimal reportId = new
			BigDecimal reportId = new BigDecimal(decryptedParams.get("reportId"));
			Integer reportYear = Integer.parseInt(decryptedParams.get("reportYear"));
			Integer hospitalId = Integer.parseInt(decryptedParams.get("hospitalId"));
			Integer labCenterId = Integer.parseInt(decryptedParams.get("labCenterId"));
			//Integer isLIS = Integer.parseInt(decryptedParams.get("isLIS"));
			//Integer coreLab = Integer.parseInt(decryptedParams.get("coreLab"));
			String labName = decryptedParams.get("labName");
			String dailySampleNoStr=decryptedParams.get("dailySampleNoStr");
			String Uhid=decryptedParams.get("regNo");

			byte[] pdfBytes = null;

			if (labName.equals("Smart New OPD Lab")) {
				Optional<String> reportPdf = coreLabResultService.getReportPdf(reportId, reportYear, hospitalId);
				pdfBytes = Base64.getDecoder()
						.decode(reportPdf.orElseThrow(() -> new RuntimeException("Core lab report not found")));
			} else if (labName.equals("Microbiology")) {
			    pdfBytes = service.uploadLabManualReportPDF(reportId.toString(), reportYear, hospitalId, Uhid,
						dailySampleNoStr);
				
				new UnsupportedOperationException("LIS report PDF generation not implemented");
			} else {
				pdfBytes = service.generateLabReportPdf(reportId, reportYear, hospitalId, labCenterId);
			}

			if (pdfBytes == null || pdfBytes.length == 0) {
				response.put("status", "false");
				response.put("message", "No PDF generated for the given parameters.");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
			}

			// ✅ Encrypt PDF content and return as Base64 string SecretKey sessionKey =
			SecretKey sessionKey = jwtService.getSessionKeyFromToken(request.getHeader("Authorization").substring(7));
			String encryptedPdf = encryptionService.encryptDataBytes(pdfBytes, sessionKey);
			response.put("data", encryptedPdf);

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			e.printStackTrace();
			response.put("status", "false");
			response.put("message", "Error generating PDF: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}
	}
	 

	//@GetMapping("/pdf")
	public ResponseEntity<?> generateLabReportPdf(@RequestParam("hospitalId") int hospitalId,
			@RequestParam("labCentreId") int labCentreId, @RequestParam(defaultValue = "false") boolean asBase64) {

		return service.getConfig(hospitalId, labCentreId).map(config -> {
			try {
				byte[] pdfBytes = PdfGeneratorUtil.generateLabReportPdf(config);
				if (asBase64) {
					String base64 = Base64.getEncoder().encodeToString(pdfBytes);
					return ResponseEntity.ok().body(base64);
				} else {
					// Save to file system
					Path path = Paths.get("lab_report_" + hospitalId + "_" + labCentreId + ".pdf");
					Files.write(path, pdfBytes);
					return ResponseEntity.ok("PDF saved at: " + path.toAbsolutePath());
				}
			} catch (Exception e) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
						.body("PDF generation failed: " + e.getMessage());
			}
		}).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Configuration not found"));
	}

	// *****************************************************************************************************************

	
	//@PostMapping("/generate-pdf-base64")
	public ResponseEntity<byte[]> generatePdfBase64(@RequestBody LabReportPdfRequest request) {
		String base64 = service.getLabPDFBase64FromLIS(request.getReportId(), request.getReportYear(),
				request.getUhid(), request.getHospitalId());
		if (base64 == null)
			return ResponseEntity.notFound().build();
		byte[] pdfBytes = Base64.getDecoder().decode(base64);
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_PDF);
		headers.setContentDisposition(ContentDisposition.inline().filename("report.pdf").build());
		return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
	}

	// this api fetch data from three tables

	
	//@GetMapping("/patient_all_reports")
	public ApiResponse<List<LabReportDTO>> getReportsByRegNoAndHospitalId(@RequestParam("regNo") String regNo) {
		try {
			// List<LabReportDTO> reports = // //
			List<LabReportDTO> reports = service.fetchSampleDetailsByRegNoAndHospitalIdTesting(regNo, 4);

			//List<LabReportMainDTO> reports = service.getLabReports(regNo);

			if (reports == null || reports.isEmpty()) {
				return new ApiResponse<>(false, "No reports found for the given regNo", null);
			}
			return new ApiResponse<>(true, "Data fetched successfully", reports);
		} catch (Exception e) {
			return new ApiResponse<>(false, "An error occurred: " + e.getMessage(), null);
		}
	}
	 

	//@GetMapping("/download_report")
	public ResponseEntity<byte[]> downloadReport(@RequestParam String reportId, @RequestParam Integer reportYear,

			@RequestParam Integer hospitalId, @RequestParam String uhid, @RequestParam String dailySampleNoStr) {

		try {
			byte[] pdfBytes = service.uploadLISReportPDF(reportId, reportYear, hospitalId, uhid,
					dailySampleNoStr);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_PDF);

			String fileName = "LabReport_" + reportId + ".pdf";
			headers.setContentDispositionFormData("attachment", fileName);

			return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}
	 

	

}
