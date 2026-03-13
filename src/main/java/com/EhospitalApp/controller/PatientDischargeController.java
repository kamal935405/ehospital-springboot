package com.EhospitalApp.controller;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.itextpdf.text.pdf.draw.VerticalPositionMark;
import javax.crypto.SecretKey;
import java.util.Iterator;
import java.util.Map.Entry;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.time.Period;
import java.time.ZoneId;

import com.EhospitalApp.dto.DischargeDetailDto;
import com.EhospitalApp.dto.DischargeTemplateDto;
import com.EhospitalApp.dto.PatientDischargeDTO;
import com.EhospitalApp.models.IpdPatientBasicDetailDto;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.service.DischargeTemplateService;
import com.EhospitalApp.service.IpdPatientBasicDetailService;
import com.EhospitalApp.service.IpdPatientDischargeDetailService;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.PatientDischargeService;
import com.EhospitalApp.service.PatientService;
import com.EhospitalApp.util.AddressFormatter;
import com.EhospitalApp.util.AddressFormatterUtil;
import com.EhospitalApp.util.ApiResponse;
import com.EhospitalApp.util.CommonTreatmentFunctions;
import com.EhospitalApp.util.DischargeDetailMapper;
import com.EhospitalApp.util.EncryptionService;
import com.EhospitalApp.util.MyFooter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import org.apache.commons.lang.WordUtils;
import io.jsonwebtoken.io.IOException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.time.LocalDate;
import org.springframework.util.ResourceUtils;

@RestController
@RequestMapping("/patient-discharge")
public class PatientDischargeController {

	private final PatientDischargeService service;

	private final PatientService patientService;

	private final IpdPatientBasicDetailService ipdPatientBasicDetailService;

	private final DischargeTemplateService dischargeTemplateService;

	private final IpdPatientDischargeDetailService ipdPatientDischargeDetailService;

	private final JWTService jwtService;

	private TemplateEngine templateEngine;

	private EncryptionService encryptionService;

	private PatientDetailsRepository patientDetailsRepository;

	private AddressFormatterUtil addressFormatter;

	public PatientDischargeController(PatientDischargeService service, TemplateEngine templateEngine,
			PatientService patientService, DischargeTemplateService dischargeTemplateService,
			IpdPatientDischargeDetailService ipdPatientDischargeDetailService,
			IpdPatientBasicDetailService ipdPatientBasicDetailService, JWTService jwtService,
			EncryptionService encryptionService, PatientDetailsRepository patientDetailsRepository,
			AddressFormatterUtil addressFormatter) {
		this.service = service;
		this.templateEngine = templateEngine;
		this.patientService = patientService;
		this.dischargeTemplateService = dischargeTemplateService;
		this.ipdPatientDischargeDetailService = ipdPatientDischargeDetailService;
		this.ipdPatientBasicDetailService = ipdPatientBasicDetailService;
		this.jwtService = jwtService;
		this.encryptionService = encryptionService;
		this.patientDetailsRepository = patientDetailsRepository;
		this.addressFormatter = addressFormatter;

	}

	/*
	 * @GetMapping("/getPatientDischargeList") public
	 * ResponseEntity<ApiResponse<List<PatientDischargeDTO>>> getDischargeData(
	 * 
	 * @RequestParam Integer hospitalId,
	 * 
	 * @RequestParam String regNo) {
	 * 
	 * try { // Fetch discharge list directly List<PatientDischargeDTO>
	 * dischargeList = service.getDischargedPatients(hospitalId, regNo);
	 * 
	 * ApiResponse<List<PatientDischargeDTO>> apiResponse = new ApiResponse<>(true,
	 * dischargeList.isEmpty() ? "No discharge records found." :
	 * "Discharge records fetched successfully.", dischargeList);
	 * 
	 * return ResponseEntity.ok(apiResponse);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); return
	 * ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); } }
	 */

	@GetMapping("/getPatientDischargeList")
	public ResponseEntity<Map<String, String>> getDischargeData(@RequestParam String data, HttpServletRequest request) {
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

			Integer hospitalId = Integer.parseInt(params.get("hospitalId").toString());

			String regNo = (String) params.get("regNo");

			List<PatientDischargeDTO> dischargeList = service.getDischargedPatients(hospitalId, regNo);

			ApiResponse<List<PatientDischargeDTO>> apiResponse = new ApiResponse<>(true,
					dischargeList.isEmpty() ? "No discharge records found." : "Discharge records fetched successfully.",
					dischargeList);

			String jsonResponse = objectMapper.writeValueAsString(apiResponse);
			String encryptedResponse = encryptionService.encryptData(jsonResponse, sessionKey);

			Map<String, String> response = new HashMap<>();
			response.put("data", encryptedResponse);

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).build();
		}
	}

	/*
	 * @GetMapping("/get-discharge-report") public ResponseEntity<byte[]>
	 * getDischargeReportPdf(@RequestParam String uhid, @RequestParam int
	 * admissionId, HttpServletRequest request) throws IOException,
	 * java.io.IOException {
	 * 
	 * // Get discharge details List<Object[]> results = List<Object[]> results =
	 * ipdPatientDischargeDetailService.getDischargeDetails(uhid,
	 * BigDecimal.valueOf(admissionId), 4);
	 * 
	 * List<DischargeDetailDto> dischargeDetails =
	 * DischargeDetailMapper.mapToDtoList(results);
	 * 
	 * if (dischargeDetails.get(0).getIsTempId().equals(0)) {
	 * IpdPatientBasicDetailDto ipdPatientDetial =
	 * ipdPatientBasicDetailService.ipdPatientDetial(uhid,
	 * String.valueOf(admissionId)); }
	 * 
	 * // Get discharge template configuration DischargeTemplateDto
	 * DischargeTemplateDto dischargeTemplate =
	 * dischargeTemplateService.getDischargeTemplate(4,
	 * dischargeDetails.get(0).getIsTempId());
	 * 
	 * Map<String, Object> model = new HashMap<>();
	 * 
	 * model.put("templateHeader", dischargeTemplate.getTemplateHeader());
	 * model.put("templateSubheader", dischargeTemplate.getTemplateSubheader());
	 * model.put("isPrintLogo", dischargeTemplate.getIsPrintLogo());
	 * model.put("isPrintHospitalDet", dischargeTemplate.getIsPrintHospitalDet());
	 * model.put("isPrintTempHeader", dischargeTemplate.getIsPrintTempHeader());
	 * model.put("isPrintTempSubHeader",
	 * dischargeTemplate.getIsPrintTempSubHeader()); model.put("templateFooter",
	 * dischargeTemplate.getTemplateFooter());
	 * 
	 * if (!dischargeDetails.isEmpty()) { DischargeDetailDto firstRecord =
	 * dischargeDetails.get(0); model.put("patientName",
	 * firstRecord.getPatientName()); model.put("admissionDate",
	 * firstRecord.getAdmissionDate()); model.put("dischargeTime",
	 * firstRecord.getDischargeTime()); model.put("entryTime",
	 * firstRecord.getEntryTime()); model.put("todayDate",
	 * firstRecord.getTodayDate()); model.put("userIdNotify",
	 * firstRecord.getUserIdNotify()); model.put("userId", firstRecord.getUserId());
	 * model.put("regNo", firstRecord.getRegNo()); model.put("disMoName",
	 * firstRecord.getDisMoName()); model.put("releaseCause",
	 * firstRecord.getReleaseCause()); model.put("ipdAdmissionIdByGroup",
	 * firstRecord.getIpdAdmissionIdByGroup()); model.put("patientName",
	 * firstRecord.getPatientName()); model.put("deptName",
	 * firstRecord.getDeptName()); model.put("sexName", firstRecord.getSexName());
	 * model.put("patientAge", firstRecord.getPatientAge()); model.put("unitName",
	 * firstRecord.getUnitName()); model.put("wardName", firstRecord.getWardName());
	 * model.put("address", firstRecord.getAddress()); model.put("dischargeTime",
	 * firstRecord.getDischargeTime()); model.put("admissionDate",
	 * firstRecord.getAdmissionDate()); model.put("mobileNo",
	 * firstRecord.getMobileNo()); model.put("notifyDoctorName",
	 * firstRecord.getNotifyDoctorName());
	 * 
	 * }
	 * 
	 * String renderDischargeTemplate =
	 * dischargeTemplateService.renderDischargeTemplate(0, uhid,
	 * String.valueOf(admissionId), 4, dischargeDetails.get(0).getIsTempId(),
	 * "dis");
	 * 
	 * model.put("templateHtml", renderDischargeTemplate);
	 * 
	 * model.put("logoScr",
	 * toBase64DataUri("static/images/AIIMS_CLINICAL_CHEMISTRY.jpg", "jpg"));
	 * 
	 * model.put("swatchBharatLogo",
	 * toBase64DataUri("static/images/Swach-Bharat_Preview.png", "png"));
	 * 
	 * model.put("leftFooterLogo", toBase64DataUri("static/images/pm-jay.png",
	 * "png"));
	 * 
	 * model.put("rightFooterLogo",
	 * toBase64DataUri("static/images/meraashpatal.png", "png"));
	 * 
	 * model.put("watermarkLogo",
	 * toBase64DataUri("static/images/aiims_watermark_15%.png", "png"));
	 * 
	 * 
	 * try { Context context = new Context(); context.setVariables(model);
	 * 
	 * // Render Thymeleaf HTML String htmlContent =
	 * templateEngine.process("discharge-report.html", context);
	 * 
	 * ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
	 * 
	 * // Generate PDF using Flying Saucer PdfRendererBuilder builder = new
	 * PdfRendererBuilder(); builder.useFastMode();
	 * builder.withHtmlContent(htmlContent, null); builder.toStream(outputStream);
	 * builder.run();
	 * 
	 * byte[] pdfBytes = outputStream.toByteArray();
	 * 
	 * return ResponseEntity.ok().header("Content-Type", "application/pdf")
	 * .header("Content-Disposition",
	 * "inline; filename=\"discharge-report.pdf\"").body(pdfBytes);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); return
	 * ResponseEntity.status(500).build(); } }
	 */

	// data encrypted method

	@GetMapping("/get-discharge-report")
	public ResponseEntity<Map<String, String>> getDischargeReportPdf(@RequestParam String data,
			HttpServletRequest request) throws IOException {

		try {
			// -------------------- AUTH VALIDATION --------------------
			String authHeader = request.getHeader("Authorization");
			if (authHeader == null || !authHeader.startsWith("Bearer ")) {
				return ResponseEntity.status(401).body(null);
			}
			String token = authHeader.substring(7);

			// -------------------- GET SESSION KEY --------------------
			SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);

			// -------------------- DECRYPT REQUEST PARAM --------------------
			String decryptedJson = encryptionService.decryptDataParam(data, sessionKey);

			ObjectMapper objectMapper = new ObjectMapper();
			Map<String, String> decryptedParams = objectMapper.readValue(decryptedJson, Map.class);

			String uhid = decryptedParams.get("uhid");
			int admissionId = Integer.parseInt(decryptedParams.get("admissionId"));

			// find new discharge summary data

			// -------------------- FETCH DISCHARGE DETAILS --------------------
			/*
			 * List<Object[]> results =
			 * ipdPatientDischargeDetailService.getDischargeDetails(uhid,
			 * BigDecimal.valueOf(admissionId), 4);
			 * 
			 * List<DischargeDetailDto> dischargeDetails =
			 * DischargeDetailMapper.mapToDtoList(results);
			 * 
			 * if (dischargeDetails.get(0).getIsTempId().equals(0)) {
			 * ipdPatientBasicDetailService.ipdPatientDetial(uhid,
			 * String.valueOf(admissionId)); }
			 * 
			 * // -------------------- FETCH TEMPLATE CONFIG --------------------
			 * DischargeTemplateDto dischargeTemplate =
			 * dischargeTemplateService.getDischargeTemplate(4,
			 * dischargeDetails.get(0).getIsTempId());
			 * 
			 * Map<String, Object> model = new HashMap<>(); model.put("templateHeader",
			 * dischargeTemplate.getTemplateHeader()); model.put("templateSubheader",
			 * dischargeTemplate.getTemplateSubheader()); model.put("isPrintLogo",
			 * dischargeTemplate.getIsPrintLogo()); model.put("isPrintHospitalDet",
			 * dischargeTemplate.getIsPrintHospitalDet()); model.put("isPrintTempHeader",
			 * dischargeTemplate.getIsPrintTempHeader()); model.put("isPrintTempSubHeader",
			 * dischargeTemplate.getIsPrintTempSubHeader()); model.put("templateFooter",
			 * dischargeTemplate.getTemplateFooter());
			 * 
			 * // -------------------- MAP PATIENT DETAILS -------------------- if
			 * (!dischargeDetails.isEmpty()) { DischargeDetailDto first =
			 * dischargeDetails.get(0);
			 * 
			 * model.put("patientName", first.getPatientName()); model.put("admissionDate",
			 * first.getAdmissionDate()); model.put("dischargeTime",
			 * first.getDischargeTime()); model.put("entryTime", first.getEntryTime());
			 * model.put("todayDate", first.getTodayDate()); model.put("userIdNotify",
			 * first.getUserIdNotify()); model.put("userId", first.getUserId());
			 * model.put("regNo", first.getRegNo()); model.put("disMoName",
			 * first.getDisMoName()); model.put("releaseCause", first.getReleaseCause());
			 * model.put("ipdAdmissionIdByGroup", first.getIpdAdmissionIdByGroup());
			 * model.put("deptName", first.getDeptName()); model.put("sexName",
			 * first.getSexName()); model.put("patientAge", first.getPatientAge());
			 * model.put("unitName", first.getUnitName()); model.put("wardName",
			 * first.getWardName()); model.put("address", first.getAddress());
			 * model.put("mobileNo", first.getMobileNo()); model.put("notifyDoctorName",
			 * first.getNotifyDoctorName()); }
			 * 
			 * // -------------------- TEMPLATE HTML -------------------- String
			 * renderDischargeTemplate = dischargeTemplateService.renderDischargeTemplate(0,
			 * uhid, String.valueOf(admissionId), 4, dischargeDetails.get(0).getIsTempId(),
			 * "dis");
			 * 
			 * model.put("templateHtml", renderDischargeTemplate);
			 * 
			 * // -------------------- IMAGES (CLASSPATH SAFE) --------------------
			 * model.put("logoScr",
			 * toBase64DataUri("static/images/AIIMS_CLINICAL_CHEMISTRY.jpg", "jpg"));
			 * model.put("swatchBharatLogo",
			 * toBase64DataUri("static/images/Swach-Bharat_Preview.png", "png"));
			 * model.put("leftFooterLogo", toBase64DataUri("static/images/pm-jay.png",
			 * "png")); model.put("rightFooterLogo",
			 * toBase64DataUri("static/images/meraashpatal.png", "png"));
			 * model.put("watermarkLogo",
			 * toBase64DataUri("static/images/aiims_watermark_15%.png", "png"));
			 * 
			 * // -------------------- RENDER HTML USING THYMELEAF --------------------
			 * Context context = new Context(); context.setVariables(model);
			 * 
			 * String htmlContent = templateEngine.process("discharge-report.html",
			 * context);
			 * 
			 * // -------------------- GENERATE PDF --------------------
			 * ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
			 * 
			 * PdfRendererBuilder builder = new PdfRendererBuilder(); builder.useFastMode();
			 * builder.withHtmlContent(htmlContent, null); builder.toStream(outputStream);
			 * builder.run();
			 */

			byte[] pdfBytes = getSummary(4, uhid, admissionId);
			// byte[] pdfBytes = outputStream.toByteArray();

			// -------------------- ENCRYPT PDF BEFORE SENDING --------------------
			String encryptedPdfBase64 = encryptionService.encryptDataBytes(pdfBytes, sessionKey);

			Map<String, String> response = new HashMap<>();
			response.put("data", encryptedPdfBase64);

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(500).build();
		}
	}

	//@GetMapping("/get-discharge-report-new")
	public ResponseEntity<byte[]> getDischargeReportPdfNew(@RequestParam String uhid, @RequestParam int admissionId) {

		System.out.println("=== PDF Download Request Started ===");
		System.out.println("UHID: " + uhid + ", Admission ID: " + admissionId);

		try {
			System.out.println("Calling getSummary() method...");
			byte[] pdfBytes = getSummary(4, uhid, admissionId);

			// Debug 1: Check if pdfBytes is null
			if (pdfBytes == null) {
				System.out.println("ERROR: getSummary() returned NULL pdfBytes!");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}

			// Debug 2: Check pdfBytes length
			System.out.println("PDF bytes length: " + pdfBytes.length + " bytes (" + (pdfBytes.length / 1024) + " KB)");

			// Debug 3: Check if bytes are empty
			if (pdfBytes.length == 0) {
				System.out.println("ERROR: pdfBytes is empty (0 bytes)!");
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			}

			// Debug 4: Check first few bytes to verify it's a PDF
			if (pdfBytes.length > 0) {
				// Get first 10 bytes as hex
				StringBuilder hexBuilder = new StringBuilder();
				for (int i = 0; i < Math.min(10, pdfBytes.length); i++) {
					hexBuilder.append(String.format("%02X ", pdfBytes[i]));
				}
				System.out.println("First 10 bytes (hex): " + hexBuilder.toString());

				// Get first 10 bytes as string
				String firstBytes = new String(pdfBytes, 0, Math.min(10, pdfBytes.length));
				System.out.println("First 10 bytes (string): '" + firstBytes + "'");

				// Check if it starts with PDF header
				if (pdfBytes.length >= 4) {
					String pdfHeader = new String(pdfBytes, 0, 4);
					boolean isPdf = pdfHeader.equals("%PDF");
					System.out.println("PDF header check: '" + pdfHeader + "' - Is valid PDF: " + isPdf);

					if (!isPdf) {
						// Check what we actually got
						String first100 = new String(pdfBytes, 0, Math.min(100, pdfBytes.length));
						System.out.println("WARNING: Not a valid PDF. First 100 bytes: " + first100);

						// Check for common error patterns
						if (first100.contains("<html") || first100.contains("<!DOCTYPE")) {
							System.out.println("ERROR: Got HTML instead of PDF!");
						} else if (first100.contains("{") || first100.contains("error")) {
							System.out.println("ERROR: Got JSON/error message instead of PDF!");
						} else if (first100.contains("insure")) {
							System.out.println("ERROR: Got 'insure' in response - likely an error message!");
						}
					}
				}
			}

			// Debug 5: Print response headers
			System.out.println("Setting response headers...");
			System.out.println("Content-Type: application/pdf");
			System.out.println("Filename: discharge_report_" + uhid + ".pdf");

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_PDF);

			headers.setContentDisposition(ContentDisposition.attachment()
					.filename("discharge_report_" + uhid + ".pdf", StandardCharsets.UTF_8).build());

			headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");

			System.out.println("Returning PDF with " + pdfBytes.length + " bytes");
			System.out.println("=== PDF Download Request Completed Successfully ===");

			return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);

		} catch (Exception e) {
			System.out.println("ERROR: Exception occurred!");
			System.out.println("Exception message: " + e.getMessage());
			System.out.println("Exception type: " + e.getClass().getName());
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	public byte[] getSummary(int hospitalId, String regNo, int admissionId) {

		try {

			
			  JSONObject mainObject =
			  ipdPatientDischargeDetailService.getDischargeSummaryNewPdf(regNo,
			  admissionId);
			 

			/*
			 * String jsonStr = """ { "version": 1, "status": 2, "hospital_details": {
			 * "hospital_name": "ALL INDIA INSTITUTE OF MEDICAL SCIENCES (AIIMS)",
			 * "address1": "New Delhi", "address2": null, "logo_src":
			 * "/images/aiims-blue-logo.jpg" }, "patient_details": { "billing_type":
			 * "General", "religion": "Unknown", "caste": "Unknown", "ration_card_type":
			 * null, "ration_card_no": "", "monthly_income": "0", "p_dob": "1993-01-01" },
			 * "temp_current_json": null, "total_transfer": 0, "discharge_extra_details": {
			 * "patient_indications": null, "patient_clinical_history": "testing",
			 * "patient_investigations": null, "physical_findings": null, "bondsigned": null
			 * }, "patient_basic_details": { "guardian_name": "R L SAXENA",
			 * "guardian_relation": "W/O" }, "admission_details": { "admission_date":
			 * "29 NOV 2024 03:24 PM", "add_date": "2024-11-29 15:24", "policecase": "N",
			 * "isnewbornbaby": "N", "treating_doctor": null, "admitting_dcotor": null,
			 * "admission_type": 1, "doctor_team_name": null, "ipd_admission_id":
			 * 2024316889, "adm_dept_id": 9, "adm_unit_id": 16, "adm_ward_id": 15,
			 * "dept_name": "ENT", "unit_name": "Unit-III", "ward_name": "AB6", "bed": 4,
			 * "recommended_by_name": "Dr. VIMMI  GAUTAM" }, "discharge_details": {
			 * "p_initial": null, "p_fname": null, "p_mname": null, "p_lname": null,
			 * "p_age": null, "dis_p_dob": null, "p_mobile_no": null, "sex_name": null,
			 * "address": null, "ward_id": 15, "ward_name": "AB6", "date": "29 NOV 2024",
			 * "time": "03:27 PM", "dis_date": "2024-11-29 15:27", "disease":
			 * "Tuberculosis of eye", "releaseby": "Mr.IPD  COUNTER", "icd": "A18.5" } }
			 * """;
			 * 
			 * JSONObject mainObject = new JSONObject(jsonStr);
			 * System.out.println("Discharge Summary JSON: " + mainObject.toString(2));
			 * 
			 * System.out.println("Discharge Summary JSON: " + mainObject.toString());
			 */

			switch (mainObject.getInt("status")) {
			case 0:
				return Base64.getDecoder().decode(Base64.getEncoder().encodeToString("No data Available".getBytes()));

			case 1:
				return Base64.getDecoder().decode(this.getObjectData(mainObject, "report").getBytes());

			case 2:
				ByteArrayOutputStream baos = this.gen_pdf(mainObject, regNo);
				return baos.toByteArray();

			default:
				return Base64.getDecoder()
						.decode(Base64.getEncoder().encodeToString("Something went wrong! Try again later".getBytes()));

			}
		} catch (Exception e) {
			return Base64.getDecoder().decode(Base64.getEncoder().encodeToString("No data Available".getBytes()));
		}

	}

	private ByteArrayOutputStream gen_pdf(JSONObject mainObject, String regNo)
			throws DocumentException, java.io.IOException {
		String output = "";
		CommonTreatmentFunctions ctf = new CommonTreatmentFunctions();

		BaseFont baseFontRegular;
		BaseFont baseFontSemiBold;
		BaseFont baseFontBold;
		PatientDetails pd = patientDetailsRepository.findByRegNo(regNo);

		String nunitoRegular = ResourceUtils.getFile("classpath:fonts/Nunito-Regular.ttf").getAbsolutePath();
		String nunitoSemiBold = ResourceUtils.getFile("classpath:fonts/Nunito-SemiBold.ttf").getAbsolutePath();
		String nunitoBold = ResourceUtils.getFile("classpath:fonts/Nunito-Bold.ttf").getAbsolutePath();

		try {
			baseFontRegular = BaseFont.createFont(nunitoRegular, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
			baseFontSemiBold = BaseFont.createFont(nunitoSemiBold, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
			baseFontBold = BaseFont.createFont(nunitoBold, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);

		} catch (Exception ex) {
			baseFontRegular = BaseFont.createFont("Helvetica", BaseFont.CP1252, BaseFont.NOT_EMBEDDED);
			baseFontBold = BaseFont.createFont("Helvetica-Bold", BaseFont.CP1252, BaseFont.NOT_EMBEDDED);
			baseFontSemiBold = BaseFont.createFont("Helvetica", BaseFont.CP1252, BaseFont.NOT_EMBEDDED);
		}

		Font fontBold16 = new Font(baseFontBold, 16.0F, 1, BaseColor.BLACK);
		Font fontBold14 = new Font(baseFontBold, 14.0F, 1, BaseColor.BLACK);
		new Font(baseFontBold, 12.0F, 1, BaseColor.BLACK);
		Font fontBold10 = new Font(baseFontBold, 10.0F, 1, BaseColor.BLACK);
		Font fontBold9 = new Font(baseFontBold, 9.0F, 1, BaseColor.BLACK);
		new Font(baseFontBold, 8.0F, 1, BaseColor.BLACK);
		new Font(baseFontBold, 12.0F, 5, BaseColor.BLACK);
		Font fontBoldUnderline10 = new Font(baseFontBold, 10.0F, 5, BaseColor.BLACK);
		Font fontSemiBold14 = new Font(baseFontSemiBold, 14.0F, 0, BaseColor.BLACK);
		Font fontSemiBold12 = new Font(baseFontSemiBold, 12.0F, 0, BaseColor.BLACK);
		Font fontSemiBold10 = new Font(baseFontSemiBold, 10.0F, 0, BaseColor.BLACK);
		Font fontSemiBold9 = new Font(baseFontSemiBold, 9.0F, 0, BaseColor.BLACK);
		Font fontSemiBold8 = new Font(baseFontSemiBold, 8.0F, 0, BaseColor.BLACK);
		Font font16 = new Font(baseFontRegular, 16.0F, 0, BaseColor.BLACK);
		new Font(baseFontRegular, 12.0F, 0, BaseColor.BLACK);
		new Font(baseFontRegular, 10.0F, 0, BaseColor.BLACK);
		Font font9 = new Font(baseFontRegular, 9.0F, 0, BaseColor.BLACK);
		Font font8 = new Font(baseFontRegular, 8.0F, 0, BaseColor.BLACK);
		Font font7 = new Font(baseFontRegular, 7.0F, 0, BaseColor.BLACK);
		ByteArrayOutputStream baos = new ByteArrayOutputStream();

		String error;
		Document doc;
		Paragraph p3;
		byte[] pdf;
		try {
			JSONObject patientDetails = mainObject.has("patient_details")
					&& !mainObject.get("patient_details").equals("null") && !mainObject.isNull("patient_details")
							? mainObject.getJSONObject("patient_details")
							: new JSONObject();
			JSONObject hospitalDetails = mainObject.has("hospital_details")
					&& !mainObject.get("hospital_details").equals("null") && !mainObject.isNull("hospital_details")
							? mainObject.getJSONObject("hospital_details")
							: new JSONObject();
			JSONObject basicDetails = mainObject.has("patient_basic_details")
					&& !mainObject.get("patient_basic_details").equals("null")
					&& !mainObject.isNull("patient_basic_details") ? mainObject.getJSONObject("patient_basic_details")
							: new JSONObject();
			JSONObject dischargeDetails = mainObject.has("discharge_details")
					&& !mainObject.get("discharge_details").equals("null") && !mainObject.isNull("discharge_details")
							? mainObject.getJSONObject("discharge_details")
							: new JSONObject();
			JSONObject admissionDetails = mainObject.has("admission_details")
					&& !mainObject.get("admission_details").equals("null") && !mainObject.isNull("admission_details")
							? mainObject.getJSONObject("admission_details")
							: new JSONObject();
			if (mainObject.has("temp_current_json") && !mainObject.get("temp_current_json").equals("null")
					&& !mainObject.isNull("temp_current_json")) {
				mainObject.getJSONObject("temp_current_json");
			} else {
				new JSONObject();
			}

			JSONObject admittedFor = mainObject.has("admitted_for") && !mainObject.get("admitted_for").equals("null")
					&& !mainObject.isNull("admitted_for") ? mainObject.getJSONObject("admitted_for") : new JSONObject();
			JSONObject currentCondition = mainObject.has("condition") && !mainObject.get("condition").equals("null")
					&& !mainObject.isNull("condition") ? mainObject.getJSONObject("condition") : new JSONObject();
			JSONObject additionalBedDetails = mainObject.has("additional_bed_details")
					&& !mainObject.get("additional_bed_details").equals("null")
					&& !mainObject.isNull("additional_bed_details") ? mainObject.getJSONObject("additional_bed_details")
							: new JSONObject();

			new SimpleDateFormat("E, dd MMM yyyy HH:mm:ss a");

			doc = new Document();
			PdfPTable admissionDetailTable3 = new PdfPTable(15);
			admissionDetailTable3.setWidthPercentage(100.0F);
			PdfWriter writer = PdfWriter.getInstance(doc, baos);
			MyFooter event = new MyFooter();

			writer.setPageEvent(event);
			doc.addAuthor("ehospital");
			doc.addCreationDate();
			doc.addProducer();
			doc.addCreator("ehospital");
			doc.addTitle("E-Hospital Receipt");
			doc.setPageSize(PageSize.A4);
			doc.open();

			try {
				String logoPath = mainObject.optString("hospitalLogo");
				Image img = null;
				Image watermarkImg=null;
				if (logoPath != null && !logoPath.trim().isEmpty()) {
					try {
						byte[] decodedBytes = Base64.getDecoder().decode(logoPath);
						img = Image.getInstance(decodedBytes);
					} catch (Exception e) {
						img = null;
					}
				}

				if (img == null) {
					URL logoUrl = getClass().getResource("/static/images/aiims_logo.png");
					if (logoUrl != null) {

						img = Image.getInstance(logoUrl);
					}
				}

				doc.add(this.getImagelogo(img));
				
				URL logoUrl = getClass().getResource("/static/images/aiims_watermark_7%.png");
				if (logoUrl != null) {

					watermarkImg = Image.getInstance(logoUrl);
					watermarkImg.scaleToFit(400, 400); // adjust size as needed

			        // Get the center coordinates
			        float x = (PageSize.A4.getWidth() - watermarkImg.getScaledWidth()) / 2;
			        float y = (PageSize.A4.getHeight() - watermarkImg.getScaledHeight()) / 2;

			        // Set absolute position
			        watermarkImg.setAbsolutePosition(x, y);
				}
				doc.add(watermarkImg);
				
			} catch (Exception var80) {

			}
			
			

			Paragraph p2 = new Paragraph(this.getObjectData(hospitalDetails, "hospital_name"), fontBold14);
			p2.setAlignment(1);
			doc.add(p2);
			Paragraph p1 = new Paragraph(this.getObjectData(hospitalDetails, "address1"), fontSemiBold12);
			p1.setAlignment(1);
			doc.add(p1);
			Paragraph p4 = new Paragraph(this.getObjectData(hospitalDetails, "address2"), fontSemiBold12);
			p4.setAlignment(1);
			doc.add(p4);
			p3 = new Paragraph("Discharge Summary", fontBold16);
			p3.setAlignment(1);
			p3.setSpacingAfter(10f); 
			doc.add(p3);
			
			
			
			Paragraph dischargeType = new Paragraph(this.getObjectData(dischargeDetails, "release_cause_label"),
					fontSemiBold14);
			dischargeType.setAlignment(1);
			dischargeType.setSpacingAfter(7.0F);
			doc.add(dischargeType);
			doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, 1.0F));
			doc.add(this.getBorderCell("Demographic Details", fontSemiBold12));
			PdfPTable demoGraphicTable = new PdfPTable(15);
			demoGraphicTable.setWidthPercentage(100.0F);
			demoGraphicTable.addCell(this.getCell("UHID", regNo, 7, fontBold9, font9, 8));

			String gender = this.getObjectData(dischargeDetails, "sex_name");

			if (gender.isEmpty() || gender.equals("-")) {
				if (pd != null && pd.getGender() != null) {
					gender = mapGender(pd.getGender());
				}
			}

			demoGraphicTable.addCell(this.getCell("Gender", gender, 7, fontBold9, font9, 7));

			String patientName = this.getObjectData(dischargeDetails, "p_initial") + " "
					+ this.getObjectData(dischargeDetails, "p_fname") + " "
					+ (this.getObjectData(dischargeDetails, "p_mname").length() > 0
							? this.getObjectData(dischargeDetails, "p_mname") + " "
							: "")
					+ this.getObjectData(dischargeDetails, "p_lname");

			if (patientName == null || patientName.trim().isEmpty()) {
				if (pd != null) {
					patientName = (pd.getInitial() == null ? "" : pd.getInitial() + " ")
							+ (pd.getFirstName() == null ? "" : pd.getFirstName() + " ")
							+ (pd.getMiddleName() == null ? "" : pd.getMiddleName() + " ")
							+ (pd.getLastName() == null ? "" : pd.getLastName());

					patientName = WordUtils.capitalizeFully(patientName.trim());
				}
			}

			demoGraphicTable.addCell(this.getCell("Name", patientName, 0, fontBold9, font9, 8));
			String patientAge = "";

			try {
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
				LocalDate patientDOB = formatter.parse(patientDetails.optString("p_dob", "")).toInstant()
						.atZone(ZoneId.systemDefault()).toLocalDate();
				LocalDate dischargeDate = formatter.parse(dischargeDetails.optString("date_age", "")).toInstant()
						.atZone(ZoneId.systemDefault()).toLocalDate();
				Period period = Period.between(patientDOB, dischargeDate);
				if (period.getYears() > 0) {
					patientAge = patientAge + period.getYears() + " years ";
				}

				if (period.getMonths() > 0) {
					patientAge = patientAge + period.getMonths() + " mons ";
				}

				if (period.getDays() > 0) {
					patientAge = patientAge + period.getDays() + " days ";
				}
			} catch (Exception var77) {
				patientAge = this.getObjectData(dischargeDetails, "p_age");

			}

			demoGraphicTable.addCell(this.getCell("Age", patientAge, 7, fontBold9, font9, 7));

			String mobileNo = this.getObjectData(dischargeDetails, "p_mobile_no");

			if (mobileNo == null || mobileNo.trim().isEmpty()) {
				if (pd != null && pd.getMobileNo() != null) {
					mobileNo = pd.getMobileNo();
				}
			}

			String maskedMobileNo = mobileNo != null && mobileNo.length() == 10 ? mobileNo.replaceAll(".(?=.{4})", "*")
					: (mobileNo == null ? "" : mobileNo);

			demoGraphicTable.addCell(this.getCell("Mobile No", maskedMobileNo, 0, fontBold10, font9, 8));

			// demoGraphicTable.addCell(this.getCell("Mobile No",
			// this.getObjectData(dischargeDetails, "p_mobile_no").length() == 10 ?
			// this.getObjectData(dischargeDetails, "p_mobile_no").replaceAll(".(?=.{4})",
			// "*") : this.getObjectData(dischargeDetails, "p_mobile_no"), 0, fontBold10,
			// font9, 8));
			demoGraphicTable.addCell(this.getCell("Billing Type", this.getObjectData(patientDetails, "billing_type"), 7,
					fontBold9, font9, 7));

			String address = this.getObjectData(dischargeDetails, "address");

			
			
			if (address == null || address.trim().isEmpty()) {
				if (pd != null && pd.getAddress() != null) {
					address = pd.getAddress();
				}
			}

			String formattedAddress = addressFormatter.formatAddress(address);

			// Add to table
			demoGraphicTable.addCell(this.getCell("Address", formattedAddress, 7, fontBold9, font9, 15));

			// demoGraphicTable.addCell(this.getCell("Address",
			// WordUtils.capitalizeFully(this.getObjectData(dischargeDetails,
			// "address").replace(",,", ",")), 7, fontBold9, font9, 15));
			demoGraphicTable.addCell(this.getCell("Guardian",
					this.getObjectData(basicDetails, "guardian_relation") + " "
							+ WordUtils.capitalizeFully(this.getObjectData(basicDetails, "guardian_name")),
					7, fontBold9, font9, 15));
			demoGraphicTable.setSpacingAfter(8.0F);
			doc.add(demoGraphicTable);
			doc.add(this.getBorderCell("Admission Details", fontSemiBold12));
			PdfPTable admissionDetailTable = new PdfPTable(15);
			admissionDetailTable.setWidthPercentage(100.0F);
			String bed = "";
			bed = this.getObjectData(admissionDetails, "bed").length() > 0
					&& !this.getObjectData(admissionDetails, "bed").trim().equals("null")
					&& !this.getObjectData(admissionDetails, "bed").trim().equals("")
							? this.getObjectData(admissionDetails, "bed")
							: "Floor";

			String mlcCase = "NON-MLC Case";
			if (this.getObjectData(admissionDetails, "policecase").equals("Y")) {
				if (this.getObjectData(mainObject, "temp_first_mlc_no").trim().length() > 0
						&& !this.getObjectData(mainObject, "temp_first_mlc_no").trim().equals("")) {
					mlcCase = "MLC Case - " + this.getObjectData(mainObject, "temp_first_mlc_no");
				} else {
					mlcCase = "MLC Case";
				}
			}

			String admittingDoctor = this.getObjectData(admissionDetails, "recommended_by_name");

			try {
				String[] adDoc = admittingDoctor.split("\\^");
				if (adDoc.length == 6) {
					admittingDoctor = adDoc[0] + " " + adDoc[1] + " "
							+ (adDoc[2].trim().length() > 0 ? adDoc[2] + " " : "") + adDoc[3];
				}
			} catch (Exception var76) {

			}

			admissionDetailTable.addCell(this.getCell("Admission Date",
					this.getObjectData(admissionDetails, "admission_date"), 0, fontBold9, fontSemiBold10, 8));
			
			long ipdId = admissionDetails.optLong("ipd_admission_id", 0);
			
			admissionDetailTable.addCell(this.getCell("IPD No",
					String.valueOf(ipdId), 0, fontBold9, font9, 7));
			admissionDetailTable
					.addCell(
							this.getCell("Department/Unit",
									this.getObjectData(admissionDetails, "dept_name") + " / "
											+ this.getObjectData(admissionDetails, "unit_name"),
									0, fontBold9, font9, 15));
			admissionDetailTable.addCell(this.getCell("Ward/Bed",
					this.getObjectData(admissionDetails, "ward_name") + " / " + bed, 0, fontBold9, font9, 15));
			admissionDetailTable.addCell(this.getCell("Admitted Under", admittingDoctor, 0, fontBold9, font9, 8));
			admissionDetailTable.addCell(this.getCell("MLC Patient", mlcCase, 0, fontBold9, font9, 7));
			admissionDetailTable.setSpacingAfter(8.0F);
			doc.add(admissionDetailTable);
			doc.add(this.getBorderCell("Discharge Details", fontSemiBold12));
			Paragraph countryParagraph1 = new Paragraph();
			doc.add(countryParagraph1);
			PdfPTable dischargeDetailTable = new PdfPTable(15);
			dischargeDetailTable.setWidthPercentage(100.0F);
			if (this.getObjectData(dischargeDetails, "bedno").length() > 0
					&& !this.getObjectData(dischargeDetails, "bedno").trim().equals("null")
					&& !this.getObjectData(dischargeDetails, "bedno").trim().equals("-1")
					&& !this.getObjectData(dischargeDetails, "bedno").trim().equals("")) {
				this.getObjectData(dischargeDetails, "bedno");
			} else {
				String var10000 = "Floor";
			}

			dischargeDetailTable.addCell(this.getCell("Discharge Date and Time",
					this.getObjectData(dischargeDetails, "date") + " " + this.getObjectData(dischargeDetails, "time"),
					0, fontBold9, fontSemiBold10, 8));
			String lengthOfStay = "";

			LocalDate hist;
			try {
				SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				hist = formatter.parse(admissionDetails.optString("add_date", "")).toInstant()
						.atZone(ZoneId.systemDefault()).toLocalDate();
				LocalDate dischargeDate = formatter.parse(dischargeDetails.optString("dis_date", "")).toInstant()
						.atZone(ZoneId.systemDefault()).toLocalDate();
				Period period = Period.between(hist, dischargeDate);
				if (period.getYears() > 0) {
					lengthOfStay = lengthOfStay + (period.getYears() < 10 ? "0" + period.getYears() : period.getYears())
							+ " years ";
				}

				if (period.getMonths() > 0) {
					lengthOfStay = lengthOfStay
							+ (period.getMonths() < 10 ? "0" + period.getMonths() : period.getMonths()) + " mons ";
				}

				if (period.getDays() > 0) {
					lengthOfStay = lengthOfStay + (period.getDays() < 10 ? "0" + period.getDays() : period.getDays())
							+ " days ";
				}
			} catch (Exception var75) {
				lengthOfStay = this.getObjectData(dischargeDetails, "length");

			}

			dischargeDetailTable.addCell(this.getCell("Length of stay", lengthOfStay, 0, fontBold9, font9, 7));
			if (this.getObjectData(dischargeDetails, "short_normal_discharge").equals("ND")) {
				dischargeDetailTable.addCell(this.getCell("Treating Doctor",
						this.getObjectData(dischargeDetails, "treating_doc_name").replaceAll(",", ", "), 3, fontBold9,
						font9, 15));
				dischargeDetailTable.addCell(this.getCell("Doctors Team",
						this.getObjectData(admissionDetails, "doctor_team_name").replaceAll(",", ", "), 3, fontBold9,
						font9, 15));
			}

			dischargeDetailTable.setSpacingAfter(8.0F);
			doc.add(dischargeDetailTable);
			doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, 1.0F));
			String onsetData = "";

			try {
				if (admittedFor.has("onset")) {
					onsetData = ctf.getOnsetSingleValue(Integer.valueOf(this.getObjectData(admittedFor, "onset")));
				}
			} catch (Exception var74) {

			}

			if (this.getObjectData(dischargeDetails, "short_normal_discharge").equals("ND")) {
				JSONArray admittedForArray = (new JSONArray())
						.put((new JSONObject()).put("label", "Reason").put("value",
								this.getObjectData(admittedFor, "entry_text").trim()))
						.put((new JSONObject()).put("label", "Severity").put("value",
								this.getObjectData(admittedFor, "severity").trim()))
						.put((new JSONObject()).put("label", "Onset").put("value", onsetData.trim()))
						.put((new JSONObject()).put("label", "Duration")
								.put("value", this.getObjectData(admittedFor, "duration").trim())
								.put("isNewLineRequired", true))
						.put((new JSONObject()).put("label", "Remarks").put("value",
								this.getObjectData(admittedFor, "remarks").trim()));
				if (this.getObjectData(admittedFor, "entry_text").trim().length() > 1) {
					doc.add(this.Test(8, 1, 7, new Paragraph("Admitted For:", fontBold9), 4,
							this.getParagraphADmittedForAndCondition(admittedForArray, font8, font9)));
				} else {
					doc.add(this.Test(8, 1, 7, new Paragraph("Admitted For:", fontBold9), 4,
							this.getParagraphADmittedForAndCondition(new JSONArray(), font8, font9)));
				}
			}

			doc.add(this.Test(6, 1, 5, new Paragraph("Disease/Diagnosis:", fontBold9), 4,
					this.getParagraphSingleTextWithSpaceAfter(
							this.getObjectData(dischargeDetails, "sometct_diagnosis").replaceAll(",", ", "), font9,
							3.0F, 3)));
			doc.add(this.Test(6, 1, 5, new Paragraph("Diagnosis Remarks:", fontBold9), 5,
					this.getParagraphSingleTextWithSpaceAfter(
							this.getObjectData(dischargeDetails, "diagnosis_remarks").replaceAll(",", ", "), font9,
							3.0F, 3)));
			if (this.getObjectData(dischargeDetails, "short_normal_discharge").equals("ND")) {
				doc.add(this.Test(11, 1, 10, new Paragraph("Findings:", fontBold9), 5,
						this.getParagraphSingleTextWithSpaceAfter(
								this.getObjectData(dischargeDetails, "operative_finding").replaceAll(",", ", "), font9,
								3.0F, 3)));
			}

			doc.add(this.Test(11, 1, 10, new Paragraph("ICD Code:", fontBold9), 4,
					this.getParagraphSingleTextWithSpaceAfter(
							this.getObjectData(dischargeDetails, "icd").replaceAll(",", ", "), font9, 3.0F, 3)));
			if (this.getObjectData(dischargeDetails, "short_normal_discharge").equals("ND")) {
				String[] var118 = new String[] { "Current Condition", "Since", "Onset", "Remarks" };

				try {
					if (currentCondition.has("onset")) {
						onsetData = ctf
								.getOnsetSingleValue(Integer.valueOf(this.getObjectData(currentCondition, "onset")));
					}
				} catch (Exception var73) {

				}

				JSONArray conditionForArray = (new JSONArray())
						.put((new JSONObject()).put("value", this.getObjectData(currentCondition, "entry_text").trim()))
						.put((new JSONObject()).put("label", "Onset").put("value", onsetData.trim()))
						.put((new JSONObject()).put("label", "Since").put("value",
								this.getObjectData(currentCondition, "duration").trim()))
						.put((new JSONObject()).put("label", "Remarks").put("value",
								this.getObjectData(currentCondition, "remarks").trim()));
				if (this.getObjectData(currentCondition, "entry_text").trim().length() > 1) {
					doc.add(this.Test(6, 1, 5, new Paragraph("Current Condition:", fontBold9), 4,
							this.getParagraphADmittedForAndCondition(conditionForArray, font8, font9)));
				} else {
					doc.add(this.Test(6, 1, 5, new Paragraph("Current Condition:", fontBold9), 4,
							this.getParagraphADmittedForAndCondition(new JSONArray(), font8, font9)));
				}

				doc.add(this.Test(6, 1, 5, new Paragraph("Addiction(if any):", fontBold9), 4,
						this.getParagraphSingleTextWithSpaceAfter(
								this.getObjectData(dischargeDetails, "addiction").replaceAll(",", ", "), font9, 10.0F,
								3)));
				doc.add(this.Test(6, 1, 5, new Paragraph("Condition During Discharge:", fontBold9), 5,
						this.getParagraphSingleTextWithSpaceAfter(
								this.getObjectData(dischargeDetails, "patient_cond_on_discharge").replaceAll(",", ", "),
								font9, 10.0F, 3)));
			}

			doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, 1.0F));
			hist = null;
			JSONObject dischargeOp;
			JSONArray labResults;
			if (this.getObjectData(dischargeDetails, "short_normal_discharge").equals("SD")
					&& dischargeDetails.has("discharge_options")
					&& dischargeDetails.getJSONObject("discharge_options").has("vitals")) {
				dischargeOp = dischargeDetails.getJSONObject("discharge_options").getJSONObject("vitals");
				if (dischargeOp.optBoolean("print")) {
					labResults = dischargeOp.getJSONArray("values");
					Map<Integer, String> mapping = new HashMap();

					for (int i = 0; i < labResults.length(); ++i) {
						JSONObject obj = labResults.getJSONObject(i);
						mapping.put(obj.getInt("id"), obj.toString());
					}

					JSONArray vitalsArray = new JSONArray();
					String[] vitalResult = new String[] { "", " F", " mm Hg", " mm Hg", " bpm", " bpm", " bpm", " cm",
							" kg", "", " %", "", " lpm", "", "", "" };
					if (mapping.containsKey(7) || mapping.containsKey(8) || mapping.containsKey(9)) {
						if (mapping.containsKey(7)) {
							vitalsArray.put((new JSONObject())
									.put("label", (new JSONObject((String) mapping.get(7))).getString("label"))
									.put("value", (new JSONObject((String) mapping.get(7))).getString("data")
											+ vitalResult[7]));
						}

						if (mapping.containsKey(8)) {
							vitalsArray.put((new JSONObject())
									.put("label", (new JSONObject((String) mapping.get(8))).getString("label"))
									.put("value", (new JSONObject((String) mapping.get(8))).getString("data")
											+ vitalResult[8]));
						}

						if (mapping.containsKey(9)) {
							vitalsArray.put((new JSONObject())
									.put("label", (new JSONObject((String) mapping.get(9))).getString("label"))
									.put("value", (new JSONObject((String) mapping.get(9))).getString("data")
											+ vitalResult[9]));
						}

						vitalsArray.getJSONObject(vitalsArray.length() - 1).put("isNewLineRequired", true);
					}

					Iterator var69 = mapping.entrySet().iterator();

					while (var69.hasNext()) {
						Entry<Integer, String> it = (Entry) var69.next();
						if ((Integer) it.getKey() != 7 && (Integer) it.getKey() != 8 && (Integer) it.getKey() != 9) {
							vitalsArray.put((new JSONObject())
									.put("label", (new JSONObject((String) it.getValue())).getString("label"))
									.put("value", (new JSONObject((String) it.getValue())).getString("data")
											+ vitalResult[(Integer) it.getKey()]));
						}
					}

					doc.add(this.Test(6, 1, 5, new Paragraph("Vitals During Discharge:", fontBold9), 4,
							this.getParagraphADmittedForAndCondition(vitalsArray, font8, font9)));
				}
			}

			doc.add(this.Test(6, 1, 5, new Paragraph("Brief Summary of the Case:", fontBold9), 5,
					this.getParagraphSingleTextWithSpaceAfter(
							this.getObjectData(dischargeDetails, "summary").replaceAll(",", ", "), font9, 10.0F, 3)));
			if (this.getObjectData(dischargeDetails, "short_normal_discharge").equals("ND")) {
				doc.add(this.getParagraphSingleTextWithSpaceAfter("Treatment Given: ", fontBoldUnderline10, 7.0F, 0));
				String[] procedureColumns;
				String[] procedureObjects;
				int[] alignments;
				if (mainObject.has("medicine_details") && !mainObject.get("medicine_details").equals("null")
						&& !mainObject.isNull("medicine_details")
						&& mainObject.getJSONArray("medicine_details").length() > 0) {
					doc.add(this.getParagraphSingleTextWithSpaceAfter("Medicines Given", fontBold9, 4.0F, 0));
					procedureColumns = new String[] { "Medicine", "Advise", "Duration", "Quantity", "Date", "Remarks" };
					procedureObjects = new String[] { "medicine_name", "advice_note", "precribed_dose", "qtn", "date",
							"doc_note" };
					alignments = new int[] { 0, 1, 1, 1, 1, 1, 1 };
					doc.add(this.getTreamtentsTable(mainObject.getJSONArray("medicine_details"), procedureColumns,
							procedureObjects, new int[] { 8, 4, 2, 2, 3, 3 }, fontSemiBold8, font7, alignments));
				}

				if (mainObject.has("procedure_details") && !mainObject.get("procedure_details").equals("null")
						&& !mainObject.isNull("procedure_details")
						&& mainObject.getJSONArray("procedure_details").length() > 0) {
					doc.add(this.getParagraphSingleTextWithSpaceAfter("Procedure", fontBold9, 4.0F, 0));
					procedureColumns = new String[] { "Surgery Name", "Surgeon", "Addl Surgeon", "Date", "Remarks" };
					procedureObjects = new String[] { "sub_test_name", "surgeon_name", "additional_surgeon_name",
							"operation_date", "remarks" };
					alignments = new int[] { 0, 1, 1, 1, 1 };
					doc.add(this.getTreamtentsTable(mainObject.getJSONArray("procedure_details"), procedureColumns,
							procedureObjects, new int[] { 2, 2, 2, 1, 2 }, fontSemiBold8, font7, alignments));
				}

				if (dischargeDetails.has("treatment_given")
						&& !dischargeDetails.get("treatment_given").equals("null")) {
					try {
						dischargeOp = new JSONObject(dischargeDetails.optString("treatment_given", "{}"));
						labResults = dischargeOp.has("labResults") ? dischargeOp.getJSONArray("labResults")
								: new JSONArray();
						if (labResults.length() > 0) {
							doc.add(this.getParagraphSingleTextWithSpaceAfter("Laboratory Results", fontBold9, 4.0F,
									0));
							procedureColumns = new String[] { "Test", "Result", "Date" };
							procedureObjects = new String[] { "tn", "str", "rd" };
							alignments = new int[] { 0, 1, 1, 1 };
							doc.add(this.getTreamtentsTable(labResults, procedureColumns, procedureObjects,
									new int[] { 4, 1, 2 }, fontSemiBold8, font7, alignments));
						}
					} catch (Exception var72) {
					}
				}

				doc.add(this.Test(9, 1, 8, new Paragraph("Advice on Discharge:", fontBold9), 5,
						this.getParagraphSingleTextWithSpaceAfter(
								this.getObjectData(dischargeDetails, "advice_on_discharge").replaceAll(",", ", "),
								font9, 10.0F, 3)));
			}

			doc.add(new LineSeparator(1.0F, 100.0F, BaseColor.BLACK, 0, 1.0F));
			if (this.getObjectData(dischargeDetails, "short_normal_discharge").equals("ND")) {
				doc.add(this.getParagraph("**To come For follow up in Routine OPD on & Time",
						this.getObjectData(dischargeDetails, "opd_next_visit_date"), fontSemiBold9, font8, true, 5.0F));
				doc.add(this.getParagraph("**In specialist Clinics on & Time",
						this.getObjectData(dischargeDetails, "spl_clinic_next_visit_date"), fontSemiBold9, font8, true,
						5.0F));
				doc.add(this.getParagraph("**Senior Resident", this.getObjectData(dischargeDetails, "senior_resident"),
						fontSemiBold9, font8, true, 5.0F));
			} else if (dischargeDetails.has("discharge_options")) {
				try {
					dischargeOp = dischargeDetails.getJSONObject("discharge_options");
					if (dischargeOp.has("hypertension")) {
						doc.add(this.getParagraph("**Hypertension", this.getObjectData(dischargeOp, "hypertension"),
								fontSemiBold9, font8, true, 5.0F));
					}

					if (dischargeOp.has("tb")) {
						doc.add(this.getParagraph("**TB", this.getObjectData(dischargeOp, "tb"), fontSemiBold9, font8,
								true, 5.0F));
					}

					if (dischargeOp.has("diabetes")) {
						doc.add(this.getParagraph("**Diabetes", this.getObjectData(dischargeOp, "diabetes"),
								fontSemiBold9, font8, true, 5.0F));
					}
				} catch (Exception var71) {
				}
			}
			doc.add(this.getChunkParagraph("Signature Discharging Doctor", font8));
			new Chunk(new VerticalPositionMark());
			String disdt = "";
			String distime = "";
			String docname = this.getObjectData(dischargeDetails, "dis_mo_name");
			disdt = this.getObjectData(dischargeDetails, "date");
			distime = this.getObjectData(dischargeDetails, "time");
			doc.add(this.getChunkParagraph(docname, fontSemiBold8));
			doc.add(this.getChunkParagraph(disdt + " " + distime, font8));
			doc.close();
			pdf = baos.toByteArray();
			String encoded = Base64.getEncoder().encodeToString(pdf);

		} catch (DocumentException var82) {
			error = "Something went wrong! Try again later";

			doc = new Document();
			PdfWriter.getInstance(doc, baos);
			doc.setPageSize(PageSize.A4);
			doc.open();
			p3 = new Paragraph(error, font16);
			p3.setAlignment(0);
			doc.add(p3);
			doc.close();
			pdf = baos.toByteArray();
		} catch (Exception var83) {

			error = "Something went wrong! Try again later";
			doc = new Document();
			PdfWriter.getInstance(doc, baos);
			doc.setPageSize(PageSize.A4);
			doc.open();
			p3 = new Paragraph(error, font16);
			p3.setAlignment(0);
			doc.add(p3);
			doc.close();
			pdf = baos.toByteArray();
		}

		return baos;

	}

	private Element getImagelogo(Image img) {
		img.scaleToFit(70, 70);
		float x = 35f; // margin from left edge
		float y = PageSize.A4.getHeight() - img.getScaledHeight() - 35f; 

		img.setAbsolutePosition(x, y);

		return img;
	}

	public PdfPTable getTreamtentsTable(JSONArray data, String[] columns, String[] objects, int[] medicineColSpans,
			Font HeaderFont, Font dataFont, int[] alignments) throws JSONException {
		PdfPTable tablesData = new PdfPTable(Arrays.stream(medicineColSpans).sum());
		tablesData.setWidthPercentage(100.0F);
		tablesData.setHeaderRows(1);

		int i;
		for (i = 0; i < columns.length; ++i) {
			PdfPCell cell = new PdfPCell(new Paragraph(columns[i], HeaderFont));
			cell.setColspan(medicineColSpans[i]);
			cell.setHorizontalAlignment(1);
			cell.setVerticalAlignment(5);
			tablesData.addCell(cell);
		}

		for (i = 0; i < data.length(); ++i) {
			for (int j = 0; j < columns.length; ++j) {
				String s = data.getJSONObject(i).has(objects[j]) ? (data.getJSONObject(i).getString(objects[j]) != null
						&& !data.getJSONObject(i).getString(objects[j]).trim().equals("null")
						&& data.getJSONObject(i).getString(objects[j]).trim().length() > 0
								? data.getJSONObject(i).getString(objects[j]).trim()
								: "")
						: "";
				PdfPCell cell = new PdfPCell(new Paragraph(s, dataFont));
				cell.setColspan(medicineColSpans[j]);
				cell.setHorizontalAlignment(alignments[j]);
				cell.setVerticalAlignment(5);
				tablesData.addCell(cell);
			}
		}

		tablesData.setSpacingAfter(5.0F);
		return tablesData;
	}

	public String getObjectData(JSONObject mainObject, String label) throws JSONException {
		try {
			return mainObject.has(label) && !mainObject.get(label).equals("null") && !mainObject.isNull(label)
					&& !mainObject.getString(label).trim().equals("null")
					&& mainObject.getString(label).trim().length() > 0 ? mainObject.getString(label).trim() : "";
		} catch (Exception var4) {

			return "";
		}
	}

	public Paragraph getChunkParagraph(String label, Font font) {
		Chunk glue = new Chunk(new VerticalPositionMark());
		Paragraph p = new Paragraph("", font);
		p.add(new Chunk(glue));
		p.add(label);
		return p;
	}

	public Image getImage(Image image) {
		image.scaleToFit(75.0F, 75.0F);
		image.setAbsolutePosition(40.0F, 730.0F);
		return image;
	}

	public PdfPCell getCell(String label, String value, Integer alignment, Font fontLabel, Font fontValue,
			Integer colspan) {
		PdfPCell cell = new PdfPCell(this.getParagraph(label, value, fontLabel, fontValue, false, 0.0F));
		cell.setColspan(colspan);
		cell.setBorder(0);
		cell.setHorizontalAlignment(alignment);
		return cell;
	}

	public PdfPTable getBorderCell(String label, Font fontLabel) {
		PdfPTable admissionTable = new PdfPTable(1);
		admissionTable.setWidthPercentage(100.0F);
		PdfPCell cellAdmission = new PdfPCell(new Paragraph(label, fontLabel));
		cellAdmission.setHorizontalAlignment(1);
		cellAdmission.setGrayFill(0.8F);
		cellAdmission.setBorder(0);
		cellAdmission.setPadding(4.0F);
		admissionTable.addCell(cellAdmission);
		return admissionTable;
	}

	public Paragraph getParagraphADmittedForAndCondition(JSONArray dataArray, Font fontLabel, Font fontValue)
			throws JSONException {
		Paragraph paragraph = new Paragraph();

		for (int i = 0; i < dataArray.length(); ++i) {
			JSONObject dataObject = dataArray.getJSONObject(i);
			if (dataObject.has("label") || dataObject.has("value")) {
				if (dataObject.has("label")) {
					paragraph.add(new Chunk(dataObject.getString("label") + " : ", fontLabel));
				}

				String comma = ", ";
				if (i == dataArray.length() - 1 || dataObject.optBoolean("isNewLineRequired")) {
					comma = "";
				}

				paragraph.add(new Chunk(dataObject.getString("value") + comma, fontValue));
				if (dataObject.optBoolean("isNewLineRequired")) {
					paragraph.add("\n");
				}
			}
		}

		return paragraph;
	}

	public Paragraph getParagraphSingleTextWithSpaceAfter(String label, Font fontLabel, float spaceAfter,
			int alignment) {
		Paragraph paragraph = new Paragraph(label, fontLabel);
		paragraph.setIndentationLeft(0.0F);
		paragraph.setAlignment(alignment);
		paragraph.setSpacingAfter(spaceAfter);
		return paragraph;
	}

	public Paragraph getParagraph(String label, String value, Font fontLabel, Font fontValue, boolean isSpaceRequired,
			float space) {
		Paragraph p = new Paragraph();
		p.add(new Chunk(label, fontLabel));
		p.add(new Chunk(": ", fontLabel));
		p.add(new Chunk(value, fontValue));
		p.setIndentationLeft(0.0F);
		p.setLeading(0.0F, 1.0F);
		p.setAlignment(3);
		if (isSpaceRequired) {
			p.setSpacingAfter(space);
		}

		return p;
	}

	public PdfPTable Test(int total, int first, int last, Paragraph label, int ELementV, Paragraph data)
			throws JSONException {
		PdfPTable tablesData = new PdfPTable(total);
		tablesData.setWidthPercentage(100.0F);
		PdfPCell cell = new PdfPCell(label);
		cell.setColspan(first);
		cell.setHorizontalAlignment(5);
		cell.setVerticalAlignment(ELementV);
		cell.setBorder(0);
		tablesData.addCell(cell);
		cell = new PdfPCell(data);
		cell.setColspan(last);
		cell.setHorizontalAlignment(5);
		cell.setVerticalAlignment(5);
		cell.setBorder(0);
		tablesData.addCell(cell);
		tablesData.setSpacingAfter(5.0F);
		return tablesData;
	}

	public String toBase64DataUri(String resourcePath, String type) throws IOException, java.io.IOException {
		if (resourcePath == null || resourcePath.isBlank()) {
			return "";
		}

		ClassPathResource resource = new ClassPathResource(resourcePath);

		try (InputStream inputStream = resource.getInputStream()) {
			byte[] imageBytes = inputStream.readAllBytes();
			String base64 = Base64.getEncoder().encodeToString(imageBytes);
			return "data:image/" + type + ";base64," + base64;
		}
	}

	private String mapGender(Integer genderCode) {
		if (genderCode == null)
			return "";

		switch (genderCode) {
		case 1:
			return "Male";
		case 2:
			return "Female";
		case 3:
			return "Others";
		default:
			return "";
		}
	}

}
