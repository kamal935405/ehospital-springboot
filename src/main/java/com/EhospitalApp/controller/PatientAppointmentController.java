package com.EhospitalApp.controller;

import java.io.ByteArrayInputStream;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import javax.crypto.SecretKey;

import com.EhospitalApp.dto.AppointmentHistoryDTO;
import com.EhospitalApp.dto.AppointmentRequestDTO;
import com.EhospitalApp.dto.FixAppointmentRequestDTO;
import com.EhospitalApp.dto.FixAppointmentResponseDTO;
import com.EhospitalApp.dto.PatientAppointmentRequestDTO;
import com.EhospitalApp.dto.UpcomingAppointmentsDTO;
import com.EhospitalApp.models.AppointmentRequest;
import com.EhospitalApp.models.AppointmentRequestMainTable;
import com.EhospitalApp.repo.AppointmentRequestMainTableRepository;
import com.EhospitalApp.repo.DepartmentsRepository;
import com.EhospitalApp.repo.MasClinicRepository;
import com.EhospitalApp.repo.MasDepartmentClinicRepository;
import com.EhospitalApp.service.AppointmentPdfService;
import com.EhospitalApp.service.AppointmentService;
import com.EhospitalApp.service.CalendarService;
import com.EhospitalApp.service.DepartmentService;
import com.EhospitalApp.service.DepartmentsService;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.MasClinicService;
import com.EhospitalApp.service.MasHospitalCentreService;
import com.EhospitalApp.util.ApiResponse;
import com.EhospitalApp.util.BarcodeQrUtil;
import com.EhospitalApp.util.EncryptionService;
import com.EhospitalApp.util.RequestDecryptor;
import com.EhospitalApp.util.ValidateTokenUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/appointment")
public class PatientAppointmentController {

	private final AppointmentService appointmentsService;

	private final MasHospitalCentreService masHospitalService;

	private final DepartmentService departmentService;

	private final MasClinicService masClinicService;

	private final CalendarService calendarService;

	private final AppointmentRequestMainTableRepository appointmentRequestMainTableRepository;

	private final AppointmentPdfService appointmentPdfService;

	private final DepartmentsRepository departmentsRepository;

	private final MasDepartmentClinicRepository masDepartmentClinicRepository;

	private final BarcodeQrUtil barcodeQrUtil;

	private final JWTService jwtService;

	private EncryptionService encryptionService;

	private RequestDecryptor requestDecryptor;
	
	private ValidateTokenUtil validateTokenUtil;

	public PatientAppointmentController(MasHospitalCentreService masHospitalService,
			DepartmentService departmentService, MasClinicService masClinicService,
			AppointmentService appointmentsService, CalendarService calendarService,
			AppointmentRequestMainTableRepository appointmentRequestMainTableRepository,
			AppointmentPdfService appointmentPdfService, BarcodeQrUtil barcodeQrUtil,
			DepartmentsRepository departmentsRepository, MasClinicRepository masClinicRepository,
			MasDepartmentClinicRepository masDepartmentClinicRepository, JWTService jwtService,
			EncryptionService encryptionService, RequestDecryptor requestDecryptor,ValidateTokenUtil validateTokenUtil) {
		this.masHospitalService = masHospitalService;
		this.departmentService = departmentService;
		this.masClinicService = masClinicService;
		this.appointmentsService = appointmentsService;
		this.calendarService = calendarService;
		this.appointmentRequestMainTableRepository = appointmentRequestMainTableRepository;
		this.appointmentPdfService = appointmentPdfService;
		this.barcodeQrUtil = barcodeQrUtil;
		this.departmentsRepository = departmentsRepository;
		this.masDepartmentClinicRepository = masDepartmentClinicRepository;
		this.jwtService = jwtService;
		this.encryptionService = encryptionService;
		this.requestDecryptor = requestDecryptor;
		this.validateTokenUtil=validateTokenUtil;
	}

	/*
	 * @GetMapping("/getcentresList") public Map<String, ?> getAllCentres() { return
	 * masHospitalService.getAllCentres(); }
	 */

	@GetMapping("/getcentresList")
	public ResponseEntity<?> getAllCentres(HttpServletRequest request) {

		Map<String, Object> response = new HashMap<>();

		try {

			ResponseEntity<?> tokenValidation = validateTokenUtil.validateToken(request);
			if (tokenValidation.getStatusCode() != HttpStatus.OK) {
				return tokenValidation;
			}

			SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>) tokenValidation).getBody();

			Object centresData = masHospitalService.getAllCentres();

			if (centresData == null || (centresData instanceof Collection && ((Collection<?>) centresData).isEmpty())
					|| (centresData instanceof Map && ((Map<?, ?>) centresData).isEmpty())) {

				// Encrypt empty response
				String encryptedEmptyData = encryptionService.encryptDataParam(Collections.emptyList(), sessionKey);
				response.put("status", true);
				response.put("message", "No centres found");
				response.put("data", encryptedEmptyData);
				return ResponseEntity.ok(response);
			}

			String encryptedResponse = encryptionService.encryptDataParam(centresData, sessionKey);

			response.put("status", true);
			response.put("message", "Centres fetched successfully");
			response.put("data", encryptedResponse);

			return ResponseEntity.ok(response);

		} catch (io.jsonwebtoken.ExpiredJwtException e) {
			response.put("status", false);
			response.put("message", "Token has expired. Please login again.");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
		} catch (Exception e) {
			e.printStackTrace();
			response.put("status", false);
			response.put("message", "Error fetching centres: " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}
	}

	/*
	 * @GetMapping("/getdepartmentList") public Map<String, ?>
	 * getDepartmentsByCentre(@RequestParam("centreId") Integer centreId) { return
	 * departmentService.getDepartmentsByCentreId(centreId); }
	 */

	@GetMapping("/getdepartmentList")
	public ResponseEntity<?> getDepartmentsByCentre(@RequestParam("data") String encryptedData,
			HttpServletRequest request) {

		Map<String, Object> response = new HashMap<>();

		try {
			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(encryptedData, request);

			String centreIdStr = decryptedParams.get("centreId");
			if (centreIdStr == null || centreIdStr.isEmpty()) {
				response.put("status", false);
				response.put("message", "centreId is required");
				return ResponseEntity.badRequest().body(response);
			}

			Integer centreId = Integer.parseInt(centreIdStr);

			ResponseEntity<?> tokenValidation = validateTokenUtil.validateToken(request);
			if (tokenValidation.getStatusCode() != HttpStatus.OK) {
				return tokenValidation;
			}

			SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>) tokenValidation).getBody();

			Map<String, ?> departments = departmentService.getDepartmentsByCentreId(centreId);

			String encryptedResponse = encryptionService.encryptDataParam(departments, sessionKey);

			response.put("status", true);
			response.put("message", "Departments fetched successfully");
			response.put("data", encryptedResponse);

			return ResponseEntity.ok(response);

		} catch (NumberFormatException e) {
			response.put("status", false);
			response.put("message", "Invalid centreId format");
			return ResponseEntity.badRequest().body(response);
		} catch (Exception e) {
			e.printStackTrace();
			response.put("status", false);
			response.put("message", "Error fetching departments: " + e.getMessage());
			return ResponseEntity.internalServerError().body(response);
		}
	}

	/*
	 * @GetMapping("/getclinicList") public Map<String, ?>
	 * getClinicsByDepartment(@RequestParam("deptId") Integer deptId) { return
	 * masClinicService.getClinicsByDepartmentId(deptId); }
	 */

	@GetMapping("/getclinicList")
	public ResponseEntity<?> getClinicsByDepartment(@RequestParam("data") String encryptedData,
			HttpServletRequest request) {

		Map<String, Object> response = new HashMap<>();

		try {
			// Check Authorization header
			ResponseEntity<?> tokenValidation = validateTokenUtil.validateToken(request);
			if (tokenValidation.getStatusCode() != HttpStatus.OK) {
				return tokenValidation;
			}

			SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>) tokenValidation).getBody();

			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(encryptedData, request);

			String deptIdStr = decryptedParams.get("deptId");
			if (deptIdStr == null || deptIdStr.isEmpty()) {
				response.put("status", false);
				response.put("message", "deptId is required");
				return ResponseEntity.badRequest().body(response);
			}

			Integer deptId = Integer.parseInt(deptIdStr);

			Map<String, ?> clinics = masClinicService.getClinicsByDepartmentId(deptId);

			if (clinics == null || clinics.isEmpty()) {
				String encryptedEmptyData = encryptionService.encryptDataParam(Collections.emptyMap(), sessionKey);
				response.put("status", true);
				response.put("message", "No clinics found for the given department");
				response.put("data", encryptedEmptyData);
				return ResponseEntity.ok(response);
			}

			String encryptedResponse = encryptionService.encryptDataParam(clinics, sessionKey);

			response.put("status", true);
			response.put("message", "Clinics fetched successfully");
			response.put("data", encryptedResponse);

			return ResponseEntity.ok(response);

		} catch (NumberFormatException e) {
			response.put("status", false);
			response.put("message", "Invalid deptId format");
			return ResponseEntity.badRequest().body(response);
		} catch (Exception e) {
			e.printStackTrace();
			response.put("status", false);
			response.put("message", "Error fetching clinics: " + e.getMessage());
			return ResponseEntity.internalServerError().body(response);
		}
	}

	
	/*
	 * @GetMapping("/getcalender") public ResponseEntity<Map<String, Object>>
	 * getCalendar(@RequestParam int hospitalId, @RequestParam int deptId,
	 * 
	 * @RequestParam int unitId, @RequestParam int clinicId, @RequestParam int
	 * roomId, @RequestParam int docId,
	 * 
	 * @RequestParam int appType, @RequestParam int appCat, @RequestParam String
	 * isAutoDoc,
	 * 
	 * @RequestParam int calMonth, @RequestParam int isPAUser, @RequestParam int
	 * isPADoc) { Map<String, Object> responseJsonString =
	 * calendarService.prepareAppointmentCalendar(hospitalId, deptId, unitId,
	 * clinicId, roomId, docId, appType, appCat, isAutoDoc, calMonth, isPAUser,
	 * isPADoc);
	 * 
	 * Map<String, Object> finalResponse = new HashMap<>();
	 * finalResponse.put("data", responseJsonString); finalResponse.put("status",
	 * "Y"); return ResponseEntity.ok(finalResponse); }
	 */
	 
	 

	
	
	@GetMapping("/getcalender")
	public ResponseEntity<?> getCalendar(@RequestParam("data") String encryptedData, HttpServletRequest request) {

		Map<String, Object> response = new HashMap<>();

		try { // Check Authorization header
			ResponseEntity<?> tokenValidation = validateTokenUtil.validateToken(request);
			if (tokenValidation.getStatusCode() != HttpStatus.OK) {
				return tokenValidation;
			}

			SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>) tokenValidation).getBody();

			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(encryptedData, request);

			Map<String, Object> params = extractAndValidateCalendarParams(decryptedParams);
			if (params.containsKey("error")) {
				response.put("status", false);
				response.put("message", params.get("error"));
				return ResponseEntity.badRequest().body(response);
			}

			// Parse parameters
			int hospitalId = (int) params.get("hospitalId");
			int deptId = (int) params.get("deptId");
			int unitId = (int) params.get("unitId");
			int clinicId = (int) params.get("clinicId");
			int roomId = (int) params.get("roomId");
			int docId = (int) params.get("docId");
			int appType = (int) params.get("appType");
			int appCat = (int) params.get("appCat");
			String isAutoDoc = (String) params.get("isAutoDoc");
			int calMonth = (int) params.get("calMonth");
			int isPAUser = (int) params.get("isPAUser");
			int isPADoc = (int) params.get("isPADoc");

			// Call service to get calendar data
			Map<String, Object> calendarData = calendarService.prepareAppointmentCalendar(hospitalId, deptId, unitId,
					clinicId, roomId, docId, appType, appCat, isAutoDoc, calMonth, isPAUser, isPADoc);

			// Check if calendar data is empty
			if (calendarData == null || calendarData.isEmpty()) { // Encrypt empty response
				String encryptedEmptyData = encryptionService.encryptDataParam(Collections.emptyMap(), sessionKey);
				response.put("status", true);
				response.put("message", "No calendar data found for the given parameters");
				response.put("data", encryptedEmptyData);
				return ResponseEntity.ok(response);
			}

			// Encrypt the response data
			String encryptedResponse = encryptionService.encryptDataParam(calendarData, sessionKey);

			// Build response
			response.put("status", true);
			response.put("message", "Calendar data fetched successfully");
			response.put("data", encryptedResponse);

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			e.printStackTrace();
			response.put("status", false);
			response.put("message", "Error fetching calendar data: " + e.getMessage());
			return ResponseEntity.internalServerError().body(response);
		}
	}
	 
	 

	// Helper method to extract and validate parameters
	private Map<String, Object> extractAndValidateCalendarParams(Map<String, String> decryptedParams) {
		Map<String, Object> params = new HashMap<>();

		try {

			String[] requiredParams = { "hospitalId", "deptId", "unitId", "clinicId", "roomId", "docId", "appType",
					"appCat", "isAutoDoc", "calMonth", "isPAUser", "isPADoc" };

			for (String paramName : requiredParams) {
				String paramValue = decryptedParams.get(paramName);
				if (paramValue == null || paramValue.isEmpty()) {
					params.put("error", paramName + " is required");
					return params;
				}
			}

			params.put("hospitalId", Integer.parseInt(decryptedParams.get("hospitalId")));
			params.put("deptId", Integer.parseInt(decryptedParams.get("deptId")));
			params.put("unitId", Integer.parseInt(decryptedParams.get("unitId")));
			params.put("clinicId", Integer.parseInt(decryptedParams.get("clinicId")));
			params.put("roomId", Integer.parseInt(decryptedParams.get("roomId")));
			params.put("docId", Integer.parseInt(decryptedParams.get("docId")));
			params.put("appType", Integer.parseInt(decryptedParams.get("appType")));
			params.put("appCat", Integer.parseInt(decryptedParams.get("appCat")));
			params.put("isAutoDoc", decryptedParams.get("isAutoDoc"));
			params.put("calMonth", Integer.parseInt(decryptedParams.get("calMonth")));
			params.put("isPAUser", Integer.parseInt(decryptedParams.get("isPAUser")));
			params.put("isPADoc", Integer.parseInt(decryptedParams.get("isPADoc")));

		} catch (NumberFormatException e) {
			params.put("error", "Invalid number format for one or more parameters");
		} catch (Exception e) {
			params.put("error", "Error parsing parameters: " + e.getMessage());
		}

		return params;
	}

	@PostMapping("/FixAppointment_new")
	public ResponseEntity<FixAppointmentResponseDTO> fixAppointmentNew(@RequestBody FixAppointmentRequestDTO dto,
			HttpServletRequest request) {

		try {// clean the data before processing
			FixAppointmentRequestDTO data = appointmentsService.processAppointment(dto);

			// Adjust appointment category if needed
			appointmentsService.adjustAppointmentCategory(data);

			if (data.getFlag_tp() != 0 && data.getFlag_tp() != 1) {
				return ResponseEntity.ok(new FixAppointmentResponseDTO(2, "Invalid flag_tp value"));
			}

			BigDecimal appointment_id = appointmentsService.save_temporary_data(data);
			if (appointment_id != null && appointment_id != new BigDecimal("0")) {

				data.setTmp_app_id(String.valueOf(appointment_id));
				if (data.getIn_aadhaarImg() == null || data.getIn_aadhaarImg().trim().equalsIgnoreCase("")) {
					data.setIn_aadhaarImg(" ");
				}
				String outputText = appointmentsService.save_fix_appointmnet_with_aadhar(data);

				FixAppointmentResponseDTO response = new FixAppointmentResponseDTO();
				response.setError_code(0);
				response.setError_string("Success");
				response.setAppointment_id(String.valueOf(appointment_id));
				response.setOutput_text(outputText);

				return ResponseEntity.ok(response);
			} else {
				return ResponseEntity.ok(new FixAppointmentResponseDTO(2, "Please try again."));
			}
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.ok(new FixAppointmentResponseDTO(3, "Please try again....."));
		}
	}
	
	
	
	/*
	 * @PostMapping("/FixAppointment_new") public ResponseEntity<?>
	 * fixAppointmentNew(@RequestParam("data") String encryptedData,
	 * HttpServletRequest request) {
	 * 
	 * try { ResponseEntity<?> tokenValidation =
	 * validateTokenUtil.validateToken(request); if (tokenValidation.getStatusCode()
	 * != HttpStatus.OK) { return tokenValidation; }
	 * 
	 * SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>)
	 * tokenValidation).getBody();
	 * 
	 * 
	 * Map<String, String> decryptedParams =
	 * requestDecryptor.decryptRequestData(encryptedData, request);
	 * 
	 * if (!validateRequiredParams(decryptedParams)) { Map<String, Object>
	 * errorResponse = new HashMap<>(); errorResponse.put("status", false);
	 * errorResponse.put("message", "Missing required parameters"); return
	 * ResponseEntity.badRequest().body(errorResponse); }
	 * 
	 * // Extract and parse parameters String patientName =
	 * decryptedParams.get("patientName"); String mobileNo =
	 * decryptedParams.get("mobileNo"); String email =
	 * decryptedParams.getOrDefault("email", ""); String age =
	 * decryptedParams.get("age"); String gender = decryptedParams.get("gender");
	 * Integer deptId = Integer.parseInt(decryptedParams.get("deptId")); Integer
	 * clinicId = Integer.parseInt(decryptedParams.get("clinicId")); Integer
	 * doctorId = Integer.parseInt(decryptedParams.get("doctorId")); String
	 * appointmentDate = decryptedParams.get("appointmentDate"); String
	 * appointmentTime = decryptedParams.get("appointmentTime"); Integer flag_tp =
	 * Integer.parseInt(decryptedParams.get("flag_tp")); String in_aadhaarImg =
	 * decryptedParams.getOrDefault("in_aadhaarImg", " ");
	 * 
	 * 
	 * if (flag_tp != 0 && flag_tp != 1) { Map<String, Object> errorResponse = new
	 * HashMap<>(); errorResponse.put("status", false); errorResponse.put("message",
	 * "Invalid flag_tp value. Must be 0 or 1."); return
	 * ResponseEntity.badRequest().body(errorResponse); }
	 * 
	 * 
	 * 
	 * 
	 * 
	 * } catch (Exception e) { e.printStackTrace();
	 * 
	 * Map<String, Object> errorResponse = new HashMap<>();
	 * errorResponse.put("status", false); errorResponse.put("message",
	 * "Failed to fix appointment. Please try again."); errorResponse.put("error",
	 * e.getMessage());
	 * 
	 * return ResponseEntity.ok(errorResponse); } }
	 */
	
	
	/*
	 * private boolean validateRequiredParams(Map<String, String> params) { String[]
	 * requiredParams = { "patientName", "mobileNo", "deptId", "clinicId",
	 * "doctorId", "appointmentDate", "appointmentTime", "flag_tp" };
	 * 
	 * for (String param : requiredParams) { if (!params.containsKey(param) ||
	 * params.get(param) == null || params.get(param).trim().isEmpty()) { return
	 * false; } } return true; }
	 */

	/*
	 * @GetMapping("/history") public ResponseEntity<ApiResponse<?>>
	 * getAppointmentHistory(@RequestParam String regNo) {
	 * 
	 * List<AppointmentHistoryDTO> history =
	 * appointmentsService.getAppointmentHistoryByRegNo(regNo);
	 * 
	 * if (history == null || history.isEmpty()) { return ResponseEntity.ok(new
	 * ApiResponse<>(false, "No appointment history found", Map.of("historyCount",
	 * 0, "data", List.of()))); }
	 * 
	 * return ResponseEntity.ok(new ApiResponse<>(true,
	 * "Appointment history fetched successfully", Map.of("historyCount",
	 * history.size(), "data", history))); }
	 */

	@GetMapping("/history")
	public ResponseEntity<?> getAppointmentHistory(@RequestParam("data") String encryptedData,
			HttpServletRequest request) {

		Map<String, Object> response = new HashMap<>();

		try {
			// Check Authorization header
			ResponseEntity<?> tokenValidation = validateTokenUtil.validateToken(request);
			if (tokenValidation.getStatusCode() != HttpStatus.OK) {
				return tokenValidation;
			}

			SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>) tokenValidation).getBody();

			// Decrypt the request data
			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(encryptedData, request);

			// Extract regNo from decrypted parameters
			String regNo = decryptedParams.get("regNo");
			if (regNo == null || regNo.isEmpty()) {
				response.put("status", false);
				response.put("message", "regNo is required");
				return ResponseEntity.badRequest().body(response);
			}

			// Get appointment history
			List<AppointmentHistoryDTO> history = appointmentsService.getAppointmentHistoryByRegNo(regNo);

			// Prepare response data
			Map<String, Object> responseData = new HashMap<>();
			responseData.put("historyCount", (history != null) ? history.size() : 0);
			responseData.put("data", (history != null) ? history : Collections.emptyList());

			// Check if history is empty
			if (history == null || history.isEmpty()) {
				// Encrypt empty response
				String encryptedEmptyData = encryptionService.encryptDataParam(responseData, sessionKey);
				response.put("status", true);
				response.put("message", "No appointment history found");
				response.put("data", encryptedEmptyData);
				return ResponseEntity.ok(response);
			}

			// Encrypt the response data
			String encryptedResponse = encryptionService.encryptDataParam(responseData, sessionKey);

			// Build response
			response.put("status", true);
			response.put("message", "Appointment history fetched successfully");
			response.put("data", encryptedResponse);

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			e.printStackTrace();
			response.put("status", false);
			response.put("message", "Error fetching appointment history: " + e.getMessage());
			return ResponseEntity.internalServerError().body(response);
		}
	}

	/*
	 * @GetMapping("/upcoming") public
	 * ResponseEntity<ApiResponse<List<UpcomingAppointmentsDTO>>>
	 * getUpcomingAppointments(
	 * 
	 * @RequestParam String regNo) {
	 * 
	 * List<AppointmentRequest> appointments =
	 * appointmentsService.getUpcomingAppointmentByRegNo(regNo);
	 * List<UpcomingAppointmentsDTO> dtoList = new ArrayList<>();
	 * 
	 * for (AppointmentRequest appt : appointments) {
	 * 
	 * // Fetch department name safely String deptName = ""; try { deptName =
	 * departmentsRepository.getDeptName(4, appt.getDeptId().intValue()); } catch
	 * (Exception e) { deptName = ""; }
	 * 
	 * // Fetch clinic list List<Map<String, Object>> clinicList =
	 * masDepartmentClinicRepository.findClinicsByDeptAndHospital(4,
	 * appt.getDeptId().intValue());
	 * 
	 * // Extract clinic name safely String clinicName = ""; if (clinicList != null
	 * && !clinicList.isEmpty()) { Object nameObj =
	 * clinicList.get(0).get("clinic_name"); clinicName = nameObj != null ?
	 * nameObj.toString() : ""; }
	 * 
	 * // Add DTO dtoList.add(toUpcomingAppointmentsDTO(appt, deptName,
	 * clinicName)); }
	 * 
	 * // Prepare response ApiResponse<List<UpcomingAppointmentsDTO>> response = new
	 * ApiResponse<>(true, "Upcoming appointments fetched", dtoList);
	 * 
	 * return ResponseEntity.ok(response); }
	 */

	@GetMapping("/upcoming")
	public ResponseEntity<?> getUpcomingAppointments(@RequestParam("data") String encryptedData,
			HttpServletRequest request) {

		try {

			ResponseEntity<?> tokenValidation = validateTokenUtil.validateToken(request);
			if (tokenValidation.getStatusCode() != HttpStatus.OK) {
				return tokenValidation;
			}

			SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>) tokenValidation).getBody();

			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(encryptedData, request);

			String regNo = decryptedParams.get("regNo");
			if (regNo == null || regNo.isEmpty()) {
				ApiResponse<?> errorResponse = new ApiResponse<>(false, "regNo is required", null);
				return ResponseEntity.badRequest().body(errorResponse);
			}

			// Get appointments from service
			List<AppointmentRequest> appointments = appointmentsService.getUpcomingAppointmentByRegNo(regNo);
			List<UpcomingAppointmentsDTO> dtoList = new ArrayList<>();

			if (appointments != null && !appointments.isEmpty()) {
				for (AppointmentRequest appt : appointments) {

					String deptName = "";
					try {
						deptName = departmentsRepository.getDeptName(4, appt.getDeptId().intValue());
					} catch (Exception e) {
						deptName = "";
					}

					// Fetch clinic list
					List<Map<String, Object>> clinicList = masDepartmentClinicRepository.findClinicsByDeptAndHospital(4,
							appt.getDeptId().intValue());

					// Extract clinic name safely
					String clinicName = "";
					if (clinicList != null && !clinicList.isEmpty()) {
						Object nameObj = clinicList.get(0).get("clinic_name");
						clinicName = nameObj != null ? nameObj.toString() : "";
					}

					// Add DTO
					dtoList.add(toUpcomingAppointmentsDTO(appt, deptName, clinicName));
				}
			}

			// Prepare response data
			Map<String, Object> responseData = new HashMap<>();
			responseData.put("appointmentsCount", dtoList.size());
			responseData.put("data", dtoList);

			String encryptedResponseData = encryptionService.encryptDataParam(responseData, sessionKey);

			if (dtoList.isEmpty()) {
				ApiResponse<String> apiResponse = new ApiResponse<>(true, "No upcoming appointments found",
						encryptedResponseData);
				return ResponseEntity.ok(apiResponse);
			} else {
				ApiResponse<String> apiResponse = new ApiResponse<>(true, "Upcoming appointments fetched successfully",
						encryptedResponseData);
				return ResponseEntity.ok(apiResponse);
			}

		} catch (Exception e) {
			e.printStackTrace();
			ApiResponse<?> errorResponse = new ApiResponse<>(false,
					"Error fetching upcoming appointments: " + e.getMessage(), null);
			return ResponseEntity.internalServerError().body(errorResponse);
		}
	}

	public UpcomingAppointmentsDTO toUpcomingAppointmentsDTO(AppointmentRequest a, String departmentName,
			String clinicName) {

		String formattedDate = null;
		if (a.getReqDate() != null) {
			formattedDate = new java.text.SimpleDateFormat("dd/MM/yyyy").format(a.getReqDate());
		}

		String formattedAppDate = null;
		if (a.getAppDate() != null) {
			formattedAppDate = new java.text.SimpleDateFormat("dd/MM/yyyy").format(a.getAppDate());
		}

		String formattedTime = a.getAppTimeStr() != null ? a.getAppTimeStr() : "";

		return new UpcomingAppointmentsDTO(a.getAppointmentId() != null ? a.getAppointmentId().longValue() : null,
				a.getRegNo(), a.getPatientName().replace("^", " "), a.getMobileNo(), departmentName,
				clinicName != null ? clinicName : "", a.getDoctorName().replace("^", " "), formattedDate, formattedTime,
				formattedAppDate, a.getAppStatus());
	}
	
	

	/*
	 * @GetMapping("/pdf") public ResponseEntity<InputStreamResource>
	 * downloadPdf(@RequestParam("appointmentId") BigDecimal appointmentId) {
	 * 
	 * AppointmentRequestMainTable req =
	 * appointmentRequestMainTableRepository.findById(appointmentId) .orElseThrow(()
	 * -> new RuntimeException("Appointment not found"));
	 * 
	 * ByteArrayInputStream pdfStream = appointmentPdfService.generatePdf(req);
	 * 
	 * HttpHeaders headers = new HttpHeaders(); headers.add("Content-Disposition",
	 * "inline; filename=appointment_" + appointmentId + ".pdf");
	 * 
	 * return
	 * ResponseEntity.ok().headers(headers).contentType(MediaType.APPLICATION_PDF)
	 * .body(new InputStreamResource(pdfStream)); }
	 */
	
	
	
	@GetMapping("/pdf")
	public ResponseEntity<?> downloadPdf(@RequestParam("data") String encryptedData, HttpServletRequest request) {

		Map<String, Object> response = new HashMap<>();

		try {
			ResponseEntity<?> tokenValidation = validateTokenUtil.validateToken(request);
			if (tokenValidation.getStatusCode() != HttpStatus.OK) {
				return tokenValidation;
			}

			SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>) tokenValidation).getBody();

			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(encryptedData, request);

			String appointmentIdStr = decryptedParams.get("appointmentId");
			if (appointmentIdStr == null || appointmentIdStr.isEmpty()) {
				Map<String, Object> errorResponse = new HashMap<>();
				errorResponse.put("status", false);
				errorResponse.put("message", "appointmentId is required");
				return ResponseEntity.badRequest().body(errorResponse);
			}

			BigDecimal appointmentId;
			try {
				appointmentId = new BigDecimal(appointmentIdStr);
			} catch (NumberFormatException e) {
				response.put("status", false);
				response.put("message", "Invalid appointmentId format");
				return ResponseEntity.badRequest().body(response);
			}

			AppointmentRequestMainTable req = appointmentRequestMainTableRepository.findById(appointmentId)
					.orElseThrow(() -> new RuntimeException("Appointment not found"));

			ByteArrayInputStream pdfStream = appointmentPdfService.generatePdf(req);
			byte[] pdfBytes = pdfStream.readAllBytes();

			String encryptedPdfBase64 = encryptionService.encryptDataBytes(pdfBytes, sessionKey);

			Map<String, Object> encryptedResponse = new HashMap<>();
			encryptedResponse.put("appointmentId", appointmentId.toString());
			encryptedResponse.put("fileName", "appointment_" + appointmentId + ".pdf");
			encryptedResponse.put("encryptedPdf", encryptedPdfBase64);
			encryptedResponse.put("fileSize", pdfBytes.length);
			encryptedResponse.put("mimeType", "application/pdf");
			encryptedResponse.put("encryptionTimestamp", LocalDateTime.now().toString());

			response.put("status", true);
			response.put("message", "PDF generated and encrypted successfully");
			response.put("data", encryptedResponse);

			return ResponseEntity.ok(response);

		} catch (RuntimeException e) {
			Map<String, Object> errorResponse = new HashMap<>();
			errorResponse.put("status", false);
			errorResponse.put("message", e.getMessage());
			return ResponseEntity.badRequest().body(errorResponse);
		} catch (Exception e) {
			e.printStackTrace();
			Map<String, Object> errorResponse = new HashMap<>();
			errorResponse.put("status", false);
			errorResponse.put("message", "Error generating PDF: " + e.getMessage());
			return ResponseEntity.internalServerError().body(errorResponse);
		}

	}
	
	
	
	
	
	
	
	

	
	@PostMapping("/cancel_appointment")
	public ResponseEntity<Map<String, Object>> cancelAppointment(@RequestParam BigDecimal appNo,
			@RequestParam Integer uid, @RequestParam String entrySystem) {

		Object result = appointmentsService.cancelAppointment(4, appNo, uid, entrySystem);

		boolean isCancelled = "1".equals(result != null ? result.toString() : null);

		if (isCancelled) {
			return ResponseEntity.ok(Map.of("status", true, "message", "Appointment cancelled successfully"));
		} else {
			return ResponseEntity
					.ok(Map.of("status", false, "message", "Appointment not cancelled. Please try again later."));
		}
	}
	 
	
	
	
	
	/*
	 * @PostMapping("/cancel_appointment") public ResponseEntity<?>
	 * cancelAppointment(@RequestParam("data") String encryptedData,
	 * HttpServletRequest request) {
	 * 
	 * Map<String, Object> response = new HashMap<>();
	 * 
	 * try {
	 * 
	 * String authHeader = request.getHeader("Authorization"); if (authHeader ==
	 * null || !authHeader.startsWith("Bearer ")) { response.put("status", false);
	 * response.put("message", "Authorization header is missing or invalid"); return
	 * ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response); }
	 * 
	 * String token = authHeader.substring(7);
	 * 
	 * if (jwtService.isTokenExpired(token)) { response.put("status", false);
	 * response.put("message", "Token has expired. Please login again."); return
	 * ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response); }
	 * 
	 * SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);
	 * 
	 * Map<String, String> decryptedParams =
	 * requestDecryptor.decryptRequestData(encryptedData, request);
	 * 
	 * String appNoStr = decryptedParams.get("appNo"); String uidStr =
	 * decryptedParams.get("uid"); String entrySystem =
	 * decryptedParams.get("entrySystem");
	 * 
	 * // Validate required parameters if (appNoStr == null || appNoStr.isEmpty()) {
	 * response.put("status", false); response.put("message", "appNo is required");
	 * return ResponseEntity.badRequest().body(response); }
	 * 
	 * if (uidStr == null || uidStr.isEmpty()) { response.put("status", false);
	 * response.put("message", "uid is required"); return
	 * ResponseEntity.badRequest().body(response); }
	 * 
	 * if (entrySystem == null || entrySystem.isEmpty()) { response.put("status",
	 * false); response.put("message", "entrySystem is required"); return
	 * ResponseEntity.badRequest().body(response); }
	 * 
	 * BigDecimal appNo; Integer uid; try { appNo = new BigDecimal(appNoStr); uid =
	 * Integer.parseInt(uidStr); } catch (NumberFormatException e) {
	 * response.put("status", false); response.put("message",
	 * "Invalid number format for appNo or uid"); return
	 * ResponseEntity.badRequest().body(response); }
	 * 
	 * if (uid <= 0) { response.put("status", false); response.put("message",
	 * "Invalid user ID"); return ResponseEntity.badRequest().body(response); }
	 * 
	 * Object result = appointmentsService.cancelAppointment(4, appNo, uid,
	 * entrySystem);
	 * 
	 * boolean isCancelled = "1".equals(result != null ? result.toString() : null);
	 * 
	 * if (isCancelled) { Map<String, Object> responseData = new HashMap<>();
	 * responseData.put("appNo", appNo.toString()); responseData.put("cancelledAt",
	 * LocalDateTime.now().toString()); responseData.put("cancelledBy", uid);
	 * 
	 * // Encrypt the response data String encryptedResponse =
	 * encryptionService.encryptDataParam(responseData, sessionKey);
	 * 
	 * response.put("status", true); response.put("message",
	 * "Appointment cancelled successfully"); response.put("data",
	 * encryptedResponse);
	 * 
	 * return ResponseEntity.ok(response); } else { response.put("status", false);
	 * response.put("message",
	 * "Appointment not cancelled. Please try again later."); return
	 * ResponseEntity.ok(response); }
	 * 
	 * } catch (
	 * 
	 * Exception e) { e.printStackTrace(); response.put("status", false);
	 * response.put("message", "Error cancelling appointment: " + e.getMessage());
	 * return ResponseEntity.internalServerError().body(response); } }
	 */


	/*
	 * @GetMapping("/upcoming_newpatient") public
	 * ResponseEntity<ApiResponse<List<UpcomingAppointmentsDTO>>>
	 * getUpcomingAppointmentsByMobile(
	 * 
	 * @RequestParam String mobileNo) {
	 * 
	 * List<AppointmentRequest> appointments =
	 * appointmentsService.getUpcomingAppointmentByMobile(mobileNo);
	 * 
	 * List<UpcomingAppointmentsDTO> dtoList = new ArrayList<>();
	 * 
	 * for (AppointmentRequest appt : appointments) {
	 * 
	 * // Fetch department name String deptName = ""; try { deptName =
	 * departmentsRepository.getDeptName(4, appt.getDeptId().intValue()); } catch
	 * (Exception e) { deptName = ""; }
	 * 
	 * // Fetch clinic list List<Map<String, Object>> clinicList =
	 * masDepartmentClinicRepository.findClinicsByDeptAndHospital(4,
	 * appt.getDeptId().intValue());
	 * 
	 * // Extract clinic name String clinicName = ""; if (clinicList != null &&
	 * !clinicList.isEmpty()) { Object nameObj =
	 * clinicList.get(0).get("clinic_name"); clinicName = nameObj != null ?
	 * nameObj.toString() : ""; }
	 * 
	 * // Convert to DTO dtoList.add(toUpcomingAppointmentsDTO(appt, deptName,
	 * clinicName)); }
	 * 
	 * ApiResponse<List<UpcomingAppointmentsDTO>> response = new ApiResponse<>(true,
	 * "Upcoming appointments fetched by mobile number", dtoList);
	 * 
	 * return ResponseEntity.ok(response); }
	 */

	@GetMapping("/upcoming_newpatient")
	public ResponseEntity<?> getUpcomingAppointmentsByMobile(@RequestParam("data") String encryptedData,
			HttpServletRequest request) {

		try {

			String authHeader = request.getHeader("Authorization");
			if (authHeader == null || !authHeader.startsWith("Bearer ")) {
				ApiResponse<?> errorResponse = new ApiResponse<>(false, "Authorization header is missing or invalid",
						null);
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
			}

			String token = authHeader.substring(7);

			if (jwtService.isTokenExpired(token)) {
				ApiResponse<?> errorResponse = new ApiResponse<>(false, "Token has expired. Please login again.", null);
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
			}
			SecretKey sessionKey = jwtService.getSessionKeyFromToken(token);

			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(encryptedData, request);

			String mobileNo = decryptedParams.get("mobileNo");
			if (mobileNo == null || mobileNo.isEmpty()) {
				ApiResponse<?> errorResponse = new ApiResponse<>(false, "mobileNo is required", null);
				return ResponseEntity.badRequest().body(errorResponse);
			}

			// Validate mobile number format
			if (!isValidMobileNumber(mobileNo)) {
				ApiResponse<?> errorResponse = new ApiResponse<>(false, "Invalid mobile number format", null);
				return ResponseEntity.badRequest().body(errorResponse);
			}

			List<AppointmentRequest> appointments = appointmentsService.getUpcomingAppointmentByMobile(mobileNo);
			List<UpcomingAppointmentsDTO> dtoList = new ArrayList<>();

			if (appointments != null && !appointments.isEmpty()) {
				// Use caching for better performance
				Map<Integer, String> deptNameCache = new HashMap<>();
				Map<Integer, String> clinicNameCache = new HashMap<>();

				for (AppointmentRequest appt : appointments) {
					Integer deptId = appt.getDeptId().intValue();

					// Fetch department name with caching
					String deptName = deptNameCache.computeIfAbsent(deptId, id -> {
						try {
							return departmentsRepository.getDeptName(4, id);
						} catch (Exception e) {
							return "";
						}
					});

					// Fetch clinic name with caching
					String clinicName = clinicNameCache.computeIfAbsent(deptId, id -> {
						List<Map<String, Object>> clinicList = masDepartmentClinicRepository
								.findClinicsByDeptAndHospital(4, id);

						if (clinicList != null && !clinicList.isEmpty()) {
							Object nameObj = clinicList.get(0).get("clinic_name");
							return nameObj != null ? nameObj.toString() : "";
						}
						return "";
					});

					// Convert to DTO
					dtoList.add(toUpcomingAppointmentsDTO(appt, deptName, clinicName));
				}
			}

			// Prepare response data
			Map<String, Object> responseData = new HashMap<>();
			responseData.put("appointmentsCount", dtoList.size());
			responseData.put("data", dtoList);
			
			// Encrypt the response data
			String encryptedResponseData = encryptionService.encryptDataParam(responseData, sessionKey);

			
			if (dtoList.isEmpty()) {
				ApiResponse<String> apiResponse = new ApiResponse<>(true,
						"No upcoming appointments found for this mobile number", encryptedResponseData);
				return ResponseEntity.ok(apiResponse);
			} else {
				ApiResponse<String> apiResponse = new ApiResponse<>(true,
						"Successfully retrieved " + dtoList.size() + " upcoming appointments", encryptedResponseData);
				return ResponseEntity.ok(apiResponse);
			}

		} catch (Exception e) {
			e.printStackTrace();
			ApiResponse<?> errorResponse = new ApiResponse<>(false,
					"Error fetching upcoming appointments: " + e.getMessage(), null);
			return ResponseEntity.internalServerError().body(errorResponse);
		}

	}

	private boolean isValidMobileNumber(String mobileNo) {
		if (mobileNo == null || mobileNo.trim().isEmpty()) {
			return false;
		}

		
		String cleanedNumber = mobileNo.replaceAll("[^0-9]", "");

		
		return cleanedNumber.length() >= 10 && cleanedNumber.matches("\\d{10,}");
	}

}
