package com.EhospitalApp.controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.dto.FixAppointmentFollowUpResponseFinalDTO;
import com.EhospitalApp.dto.FollowUpFixRequestDTO;
import com.EhospitalApp.dto.NotVisitedDeptResponse;
import com.EhospitalApp.dto.VisitedDeptResponse;
import com.EhospitalApp.service.AppointmentFollowUpService;
import com.EhospitalApp.service.DepartmentService;
import com.EhospitalApp.service.JWTService;
import com.EhospitalApp.service.PatientFollowUpCelenderService;
import com.EhospitalApp.service.PatientVisitService;
import com.EhospitalApp.util.ApiResponse;
import com.EhospitalApp.util.EncryptionService;
import com.EhospitalApp.util.Filterchar;
import com.EhospitalApp.util.RequestDecryptor;
import com.EhospitalApp.util.ValidateTokenUtil;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("api/appointment/followup")
public class PatientAppointmentFollowupController {

	private final PatientVisitService patientVisitService;

	private final DepartmentService departmentService;

	private final PatientFollowUpCelenderService patientFollowUpCelenderService;

	private final AppointmentFollowUpService appointmentFollowUpService;

	private final Filterchar filterchar;
	
	private final JWTService jwtService;

	private EncryptionService encryptionService;

	private RequestDecryptor requestDecryptor;
	
	private ValidateTokenUtil validateTokenUtil;

	public PatientAppointmentFollowupController(PatientVisitService patientVisitService,
			DepartmentService departmentService, PatientFollowUpCelenderService patientFollowUpCelenderService,
			Filterchar filterchar, AppointmentFollowUpService appointmentFollowUpService,JWTService jwtService,EncryptionService encryptionService,RequestDecryptor requestDecryptor,ValidateTokenUtil validateTokenUtil) {
		this.patientVisitService = patientVisitService;
		this.departmentService = departmentService;
		this.patientFollowUpCelenderService = patientFollowUpCelenderService;
		this.filterchar = filterchar;
		this.appointmentFollowUpService = appointmentFollowUpService;
		this.jwtService = jwtService;
		this.encryptionService = encryptionService;
		this.requestDecryptor = requestDecryptor;
		this.validateTokenUtil=validateTokenUtil;
		
	}
	/*
	 * @GetMapping("/getvisiteddeptList") public ResponseEntity<ApiResponse<?>>
	 * getVisitedDeptList(@RequestParam String regNo) {
	 * 
	 * List<VisitedDeptResponse> visitedDeptList =
	 * patientVisitService.getVisitedDeptListNative(4, regNo);
	 * 
	 * if (visitedDeptList == null || visitedDeptList.isEmpty()) { return
	 * ResponseEntity .ok(new ApiResponse<>(false, "No visited departments found",
	 * Map.of("visiteddeptList", List.of()))); }
	 * 
	 * return ResponseEntity.ok(new ApiResponse<>(true,
	 * "Visited departments fetched successfully", Map.of("visiteddeptList",
	 * visitedDeptList))); }
	 */
	
	
	@GetMapping("/getvisiteddeptList")
	public ResponseEntity<?> getVisitedDeptList(@RequestParam("data") String encryptedData,
			HttpServletRequest request) {

		try {
			// Check Authorization header
			ResponseEntity<?> tokenValidation = validateTokenUtil.validateToken(request);
			if (tokenValidation.getStatusCode() != HttpStatus.OK) {
				return tokenValidation;
			}

			SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>) tokenValidation).getBody();


			
			Map<String, String> decryptedParams = requestDecryptor.decryptRequestData(encryptedData, request);

			
			String regNo = decryptedParams.get("regNo");
			if (regNo == null || regNo.trim().isEmpty()) {
				ApiResponse<?> errorResponse = new ApiResponse<>(false, "regNo is required", null);
				return ResponseEntity.badRequest().body(errorResponse);
			}

			// Get visited departments list
			List<VisitedDeptResponse> visitedDeptList = patientVisitService.getVisitedDeptListNative(4, regNo);

			// Prepare response data
			Map<String, Object> responseData = new HashMap<>();
			responseData.put("visiteddeptList", visitedDeptList != null ? visitedDeptList : Collections.emptyList());
			responseData.put("count", visitedDeptList != null ? visitedDeptList.size() : 0);
			responseData.put("regNo", regNo);

			
			String encryptedResponseData = encryptionService.encryptDataParam(responseData, sessionKey);

			
			if (visitedDeptList == null || visitedDeptList.isEmpty()) {
				ApiResponse<String> apiResponse = new ApiResponse<>(true, "No visited departments found",
						encryptedResponseData);
				return ResponseEntity.ok(apiResponse);
			} else {
				ApiResponse<String> apiResponse = new ApiResponse<>(true, "Visited departments fetched successfully",
						encryptedResponseData);
				return ResponseEntity.ok(apiResponse);
			}

		} catch (Exception e) {
			e.printStackTrace();
			ApiResponse<?> errorResponse = new ApiResponse<>(false,
					"Error fetching visited departments: " + e.getMessage(), null);
			return ResponseEntity.internalServerError().body(errorResponse);
		}
	}
	

	@GetMapping("/getnotvisiteddeptList")
	public ResponseEntity<ApiResponse<?>> getNotVisitedDeptList(@RequestParam String regNo) {

		Integer hospitalId = 4;

		List<NotVisitedDeptResponse> notVisitedDeptList = departmentService.getNotVisitedDepartments(hospitalId, regNo);

		if (notVisitedDeptList == null || notVisitedDeptList.isEmpty()) {
			return ResponseEntity.ok(new ApiResponse<>(false, "No departments available for new appointment",
					Map.of("notVisitedDeptList", List.of())));
		}

		return ResponseEntity.ok(new ApiResponse<>(true, "Available departments fetched successfully",
				Map.of("notVisitedDeptList", notVisitedDeptList)));
	}
	 
	
	
	/*
	 * @GetMapping("/getnotvisiteddeptList") public ResponseEntity<?>
	 * getNotVisitedDeptList(
	 * 
	 * @RequestParam("data") String encryptedData, HttpServletRequest request) {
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
	 * 
	 * String regNo = decryptedParams.get("regNo"); if (regNo == null ||
	 * regNo.trim().isEmpty()) { ApiResponse<?> errorResponse = new
	 * ApiResponse<>(false, "regNo is required", null); return
	 * ResponseEntity.badRequest().body(errorResponse); }
	 * 
	 * // Set hospital ID Integer hospitalId = 4;
	 * 
	 * // Get not visited departments list List<NotVisitedDeptResponse>
	 * notVisitedDeptList = departmentService.getNotVisitedDepartments(hospitalId,
	 * regNo);
	 * 
	 * // Prepare response data Map<String, Object> responseData = new HashMap<>();
	 * responseData.put("notVisitedDeptList", notVisitedDeptList != null ?
	 * notVisitedDeptList : Collections.emptyList()); responseData.put("count",
	 * notVisitedDeptList != null ? notVisitedDeptList.size() : 0);
	 * 
	 * 
	 * String encryptedResponseData =
	 * encryptionService.encryptDataParam(responseData, sessionKey);
	 * 
	 * // Create ApiResponse with encrypted data if (notVisitedDeptList == null ||
	 * notVisitedDeptList.isEmpty()) { ApiResponse<String> apiResponse = new
	 * ApiResponse<>(true, "No departments available for new appointment",
	 * encryptedResponseData); return ResponseEntity.ok(apiResponse); } else {
	 * ApiResponse<String> apiResponse = new ApiResponse<>(true,
	 * "Available departments fetched successfully", encryptedResponseData); return
	 * ResponseEntity.ok(apiResponse); }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); ApiResponse<?> errorResponse =
	 * new ApiResponse<>(false, "Error fetching available departments: " +
	 * e.getMessage(), null); return
	 * ResponseEntity.internalServerError().body(errorResponse); } }
	 */
	

	
	@GetMapping("/getcalenderFollowup")
	public ResponseEntity<Map<String, Object>> getCalendarFollowup(@RequestParam int hospitalId,
			@RequestParam int deptId, @RequestParam int unitId, @RequestParam int clinicId, @RequestParam int roomId,
			@RequestParam int docId, @RequestParam int calMonth, @RequestParam int appType, @RequestParam int appCat,
			@RequestParam String isAutoDoc, @RequestParam int isPAUser, @RequestParam int isPADoc) {

		if (deptId <= 0) {
			return createErrorResponse("Department Id is required");
		}

		if (clinicId <= 0) {
			return createErrorResponse("Clinic Id is required");
		}

		// Additional validation for doctor-specific case
		if (docId > 0 && "N".equalsIgnoreCase(isAutoDoc)) {
			if (docId <= 0) {
				return createErrorResponse("Doctor Id is required when isAutoDoc is N");
			}
		}

		try {
			// Auto-determine isAutoDoc if docId is 0
			String actualIsAutoDoc = (docId == 0) ? "Y" : isAutoDoc;

			Map<String, Object> calendarData = patientFollowUpCelenderService.PrepareAppointmentCalenderFollowup(
					hospitalId, deptId, unitId, clinicId, roomId, docId, appType, appCat, actualIsAutoDoc, calMonth,
					isPAUser, isPADoc);

			if (calendarData == null || calendarData.isEmpty()) {
				return createErrorResponse("No calendar data available for the given parameters");
			}

			return createSuccessResponse(calendarData);

		} catch (Exception e) {
			e.printStackTrace(); // Log the exception
			return createErrorResponse("Internal server error: " + e.getMessage());
		}

	}
	
	
	
	/*
	 * @GetMapping("/getcalenderFollowup") public ResponseEntity<?>
	 * getCalendarFollowup(
	 * 
	 * @RequestParam("data") String encryptedData, HttpServletRequest request) {
	 * 
	 * Map<String, Object> response = new HashMap<>();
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
	 * // Extract and validate parameters Map<String, Object> params =
	 * extractAndValidateCalendarFollowupParams(decryptedParams); if
	 * (params.containsKey("error")) { response.put("status", false);
	 * response.put("message", params.get("error")); return
	 * ResponseEntity.badRequest().body(response); }
	 * 
	 * // Parse parameters int hospitalId = (int) params.get("hospitalId"); int
	 * deptId = (int) params.get("deptId"); int unitId = (int) params.get("unitId");
	 * int clinicId = (int) params.get("clinicId"); int roomId = (int)
	 * params.get("roomId"); int docId = (int) params.get("docId"); int calMonth =
	 * (int) params.get("calMonth"); int appType = (int) params.get("appType"); int
	 * appCat = (int) params.get("appCat"); String isAutoDoc = (String)
	 * params.get("isAutoDoc"); int isPAUser = (int) params.get("isPAUser"); int
	 * isPADoc = (int) params.get("isPADoc");
	 * 
	 * // Validate required parameters if (deptId <= 0) { response.put("status",
	 * false); response.put("message", "Department Id is required"); return
	 * ResponseEntity.badRequest().body(response); }
	 * 
	 * if (clinicId <= 0) { response.put("status", false); response.put("message",
	 * "Clinic Id is required"); return ResponseEntity.badRequest().body(response);
	 * }
	 * 
	 * // Additional validation for doctor-specific case if (docId > 0 &&
	 * "N".equalsIgnoreCase(isAutoDoc)) { if (docId <= 0) { response.put("status",
	 * false); response.put("message", "Doctor Id is required when isAutoDoc is N");
	 * return ResponseEntity.badRequest().body(response); } }
	 * 
	 * // Auto-determine isAutoDoc if docId is 0 String actualIsAutoDoc = (docId ==
	 * 0) ? "Y" : isAutoDoc;
	 * 
	 * // Get calendar data Map<String, Object> calendarData =
	 * patientFollowUpCelenderService.PrepareAppointmentCalenderFollowup(
	 * hospitalId, deptId, unitId, clinicId, roomId, docId, appType, appCat,
	 * actualIsAutoDoc, calMonth, isPAUser, isPADoc);
	 * 
	 * // Check if calendar data is empty if (calendarData == null ||
	 * calendarData.isEmpty()) { // Encrypt empty response String encryptedEmptyData
	 * = encryptionService.encryptDataParam(Collections.emptyMap(), sessionKey);
	 * response.put("status", true); response.put("message",
	 * "No calendar data available for the given parameters"); response.put("data",
	 * encryptedEmptyData); return ResponseEntity.ok(response); }
	 * 
	 * // Encrypt the response data String encryptedResponse =
	 * encryptionService.encryptDataParam(calendarData, sessionKey);
	 * 
	 * // Build response response.put("status", true); response.put("message",
	 * "Calendar follow-up data fetched successfully"); response.put("data",
	 * encryptedResponse);
	 * 
	 * return ResponseEntity.ok(response);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); response.put("status", false);
	 * response.put("message", "Error fetching calendar follow-up data: " +
	 * e.getMessage()); return ResponseEntity.internalServerError().body(response);
	 * } }
	 */

	
	private Map<String, Object> extractAndValidateCalendarFollowupParams(Map<String, String> decryptedParams) {
	    Map<String, Object> params = new HashMap<>();
	    
	    try {
	        // List of required parameters
	        String[] requiredParams = {
	            "hospitalId", "deptId", "unitId", "clinicId", "roomId", "docId",
	            "calMonth", "appType", "appCat", "isAutoDoc", "isPAUser", "isPADoc"
	        };
	        
	        // Check if all required parameters exist
	        for (String paramName : requiredParams) {
	            String paramValue = decryptedParams.get(paramName);
	            if (paramValue == null || paramValue.isEmpty()) {
	                params.put("error", paramName + " is required");
	                return params;
	            }
	        }
	        
	        // Parse integer parameters
	        params.put("hospitalId", Integer.parseInt(decryptedParams.get("hospitalId")));
	        params.put("deptId", Integer.parseInt(decryptedParams.get("deptId")));
	        params.put("unitId", Integer.parseInt(decryptedParams.get("unitId")));
	        params.put("clinicId", Integer.parseInt(decryptedParams.get("clinicId")));
	        params.put("roomId", Integer.parseInt(decryptedParams.get("roomId")));
	        params.put("docId", Integer.parseInt(decryptedParams.get("docId")));
	        params.put("calMonth", Integer.parseInt(decryptedParams.get("calMonth")));
	        params.put("appType", Integer.parseInt(decryptedParams.get("appType")));
	        params.put("appCat", Integer.parseInt(decryptedParams.get("appCat")));
	        params.put("isAutoDoc", decryptedParams.get("isAutoDoc"));
	        params.put("isPAUser", Integer.parseInt(decryptedParams.get("isPAUser")));
	        params.put("isPADoc", Integer.parseInt(decryptedParams.get("isPADoc")));
	        
	        // Validate isAutoDoc value
	        String isAutoDoc = (String) params.get("isAutoDoc");
	        if (!isAutoDoc.equalsIgnoreCase("Y") && !isAutoDoc.equalsIgnoreCase("N")) {
	            params.put("error", "isAutoDoc must be 'Y' or 'N'");
	            return params;
	        }
	        
	        // Validate numeric ranges if needed
	        int deptId = (int) params.get("deptId");
	        int clinicId = (int) params.get("clinicId");
	        
	        if (deptId < 0) {
	            params.put("error", "Department ID cannot be negative");
	            return params;
	        }
	        
	        if (clinicId < 0) {
	            params.put("error", "Clinic ID cannot be negative");
	            return params;
	        }
	        
	        // Validate month range (1-12)
	        int calMonth = (int) params.get("calMonth");
	        if (calMonth < 1 || calMonth > 12) {
	            params.put("error", "Calendar month must be between 1 and 12");
	            return params;
	        }
	        
	    } catch (NumberFormatException e) {
	        params.put("error", "Invalid number format for one or more parameters");
	    } catch (Exception e) {
	        params.put("error", "Error parsing parameters: " + e.getMessage());
	    }
	    
	    return params;
	}
	
	
	
	
	
	/*
	 * @PostMapping("/FixAppointment_followup") public ResponseEntity<?>
	 * fixFollowUpAppointment(@RequestParam("data") String encryptedData,
	 * HttpServletRequest request) {
	 * 
	 * try {
	 * 
	 * ResponseEntity<?> tokenValidation = validateTokenUtil.validateToken(request);
	 * if (tokenValidation.getStatusCode() != HttpStatus.OK) { return
	 * tokenValidation; }
	 * 
	 * SecretKey sessionKey = (SecretKey) ((ResponseEntity<?>)
	 * tokenValidation).getBody();
	 * 
	 * Map<String, String> decryptedParams =
	 * requestDecryptor.decryptRequestData(encryptedData, request);
	 * 
	 * Map<String, Object> extractedParams =
	 * extractAndValidateFollowUpParams(decryptedParams); if
	 * (extractedParams.containsKey("error")) { Map<String, Object> errorResponse =
	 * new HashMap<>(); errorResponse.put("status", false);
	 * errorResponse.put("message", extractedParams.get("error")); return
	 * ResponseEntity.badRequest().body(errorResponse); }
	 * 
	 * FollowUpFixRequestDTO dto = createFollowUpFixRequestDTO(extractedParams);
	 * 
	 * FollowUpFixRequestDTO cleanDto = cleanFollowUpRequest(dto);
	 * 
	 * if (!validateFollowUpRequest(cleanDto)) { Map<String, Object> errorResponse =
	 * new HashMap<>(); errorResponse.put("status", false);
	 * errorResponse.put("message",
	 * "Missing or invalid required parameters after cleaning"); return
	 * ResponseEntity.badRequest().body(errorResponse); }
	 * 
	 * FixAppointmentFollowUpResponseFinalDTO serviceResponse =
	 * appointmentFollowUpService
	 * .save_fix_appointmnet_followup(cleanDto.getHospitalId(),
	 * cleanDto.getDeptId(), cleanDto.getUnitId(), cleanDto.getClinicId(),
	 * cleanDto.getRoomId(), cleanDto.getDocId(), cleanDto.getAppDate(),
	 * cleanDto.getAppType(), cleanDto.getRegNo(), cleanDto.getUid(),
	 * cleanDto.getEntSystem());
	 * 
	 * Map<String, Object> responseData = new HashMap<>();
	 * responseData.put("followUpResponse", serviceResponse);
	 * 
	 * String encryptedResponse = encryptionService.encryptDataParam(responseData,
	 * sessionKey);
	 * 
	 * Map<String, Object> finalResponse = new HashMap<>();
	 * finalResponse.put("status", true); finalResponse.put("message",
	 * "Follow-up appointment processed successfully"); finalResponse.put("data",
	 * encryptedResponse);
	 * 
	 * return ResponseEntity.ok(finalResponse);
	 * 
	 * } catch (Exception e) { e.printStackTrace(); Map<String, Object>
	 * errorResponse = new HashMap<>(); errorResponse.put("status", false);
	 * errorResponse.put("message", "Error processing follow-up appointment: " +
	 * e.getMessage()); return
	 * ResponseEntity.internalServerError().body(errorResponse); }
	 * 
	 * }
	 */
	
	private FollowUpFixRequestDTO createFollowUpFixRequestDTO(Map<String, Object> params) {
	    FollowUpFixRequestDTO dto = new FollowUpFixRequestDTO();
	    
	    dto.setAppDate((String) params.get("appDate"));
	    dto.setRegNo((String) params.get("regNo"));
	    dto.setEntSystem((String) params.get("entSystem"));
	    
	    // Parse integer values
	    try {
	        dto.setDeptId(Integer.parseInt((String) params.get("deptId")));
	        dto.setUnitId(Integer.parseInt((String) params.get("unitId")));
	        dto.setClinicId(Integer.parseInt((String) params.get("clinicId")));
	        dto.setRoomId(Integer.parseInt((String) params.get("roomId")));
	        dto.setDocId(Integer.parseInt((String) params.get("docId")));
	        dto.setUid(Integer.parseInt((String) params.get("uid")));
	        dto.setAppType(Integer.parseInt((String) params.get("appType")));
	        dto.setHospitalId(Integer.parseInt((String) params.get("hospitalId")));
	    } catch (NumberFormatException e) {
	        throw new IllegalArgumentException("Invalid number format in parameters");
	    }
	    
	    return dto;
	}
	
	private boolean validateFollowUpRequest(FollowUpFixRequestDTO dto) {
	    if (dto.getAppDate() == null || dto.getAppDate().trim().isEmpty()) {
	        return false;
	    }
	    
	    if (dto.getRegNo() == null || dto.getRegNo().trim().isEmpty()) {
	        return false;
	    }
	    
	    if (dto.getEntSystem() == null || dto.getEntSystem().trim().isEmpty()) {
	        return false;
	    }
	    
	    if (dto.getDeptId() == null || dto.getDeptId() <= 0) {
	        return false;
	    }
	    
	    if (dto.getClinicId() == null || dto.getClinicId() <= 0) {
	        return false;
	    }
	    
	    if (dto.getUid() == null || dto.getUid() <= 0) {
	        return false;
	    }
	    
	    if (dto.getHospitalId() == null || dto.getHospitalId() <= 0) {
	        return false;
	    }
	    
	    return true;
	}
	
	
	private Map<String, Object> extractAndValidateFollowUpParams(Map<String, String> decryptedParams) {
	    Map<String, Object> result = new HashMap<>();
	    
	    try {
	        // List of required parameters
	        String[] requiredParams = {
	            "appDate", "regNo", "entSystem", "deptId", "unitId", "clinicId",
	            "roomId", "docId", "uid", "appType", "hospitalId"
	        };
	        
	        // Check if all required parameters exist
	        for (String paramName : requiredParams) {
	            String paramValue = decryptedParams.get(paramName);
	            if (paramValue == null || paramValue.isEmpty()) {
	                result.put("error", paramName + " is required");
	                return result;
	            }
	        }
	        
	        // Store all parameters
	        result.putAll(decryptedParams);
	        
	        // Validate date format (optional)
	        String appDate = decryptedParams.get("appDate");
	        if (!isValidDate(appDate)) {
	            result.put("error", "Invalid date format for appDate. Expected format: yyyy-MM-dd");
	            return result;
	        }
	        
	        // Validate numeric parameters
	        try {
	            Integer.parseInt(decryptedParams.get("deptId"));
	            Integer.parseInt(decryptedParams.get("unitId"));
	            Integer.parseInt(decryptedParams.get("clinicId"));
	            Integer.parseInt(decryptedParams.get("roomId"));
	            Integer.parseInt(decryptedParams.get("docId"));
	            Integer.parseInt(decryptedParams.get("uid"));
	            Integer.parseInt(decryptedParams.get("appType"));
	            Integer.parseInt(decryptedParams.get("hospitalId"));
	        } catch (NumberFormatException e) {
	            result.put("error", "Invalid number format for one or more parameters");
	            return result;
	        }
	        
	        // Validate that IDs are positive
	        if (Integer.parseInt(decryptedParams.get("deptId")) <= 0) {
	            result.put("error", "deptId must be positive");
	            return result;
	        }
	        
	        if (Integer.parseInt(decryptedParams.get("clinicId")) <= 0) {
	            result.put("error", "clinicId must be positive");
	            return result;
	        }
	        
	        if (Integer.parseInt(decryptedParams.get("uid")) <= 0) {
	            result.put("error", "uid must be positive");
	            return result;
	        }
	        
	    } catch (Exception e) {
	        result.put("error", "Error processing parameters: " + e.getMessage());
	    }
	    
	    return result;
	}
	
	
	private boolean isValidDate(String dateStr) {
	    try {
	        LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
	        return true;
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	
	
	@PostMapping("/FixAppointment_followup")
	public ResponseEntity<FixAppointmentFollowUpResponseFinalDTO> fixFollowUpAppointment(

			@RequestParam String appDate,

			@RequestParam String regNo,

			@RequestParam String entSystem,

			@RequestParam Integer deptId,

			@RequestParam Integer unitId,

			@RequestParam Integer clinicId,

			@RequestParam Integer roomId,

			@RequestParam Integer docId,

			@RequestParam Integer uid,

			@RequestParam Integer appType,

			@RequestParam Integer hospitalId) {

		FixAppointmentFollowUpResponseFinalDTO response = appointmentFollowUpService.save_fix_appointmnet_followup(
				hospitalId, deptId, unitId, clinicId, roomId, docId, appDate, appType, regNo, uid, entSystem);

		return ResponseEntity.ok(response);
	}
	 

	public FollowUpFixRequestDTO cleanFollowUpRequest(FollowUpFixRequestDTO dto) {

		FollowUpFixRequestDTO clean = new FollowUpFixRequestDTO();

		// Sanitize string fields
		clean.setAppDate(dto.getAppDate() != null ? filterchar.killchar(dto.getAppDate()) : null);
		clean.setRegNo(dto.getRegNo() != null ? filterchar.killchar(dto.getRegNo()) : null);
		clean.setEntSystem(dto.getEntSystem() != null ? filterchar.killchar(dto.getEntSystem()) : null);

		// Sanitize + parse integer fields safely
		clean.setDeptId(parseIntSafe(dto.getDeptId()));
		clean.setUnitId(parseIntSafe(dto.getUnitId()));
		clean.setClinicId(parseIntSafe(dto.getClinicId()));
		clean.setRoomId(parseIntSafe(dto.getRoomId()));
		clean.setDocId(parseIntSafe(dto.getDocId()));
		clean.setUid(parseIntSafe(dto.getUid()));
		clean.setAppType(parseIntSafe(dto.getAppType()));
		clean.setHospitalId(parseIntSafe(dto.getHospitalId()));

		return clean;
	}

	private Integer parseIntSafe(Integer value) {
		try {
			if (value == null)
				return null;
			return Integer.parseInt(filterchar.killchar(value.toString()));
		} catch (Exception ex) {
			return null;
		}
	}

	private ResponseEntity<Map<String, Object>> createSuccessResponse(Map<String, Object> data) {
		Map<String, Object> response = new HashMap<>();
		response.put("data", data);
		response.put("status", "Y");
		return ResponseEntity.ok(response);
	}

	private ResponseEntity<Map<String, Object>> createErrorResponse(String message) {
		Map<String, Object> response = new HashMap<>();
		response.put("data", message);
		response.put("status", "N");
		return ResponseEntity.ok(response);
	}

}
