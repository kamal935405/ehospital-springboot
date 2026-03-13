package com.EhospitalApp.service;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.*;

import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.AppointmentHistoryDTO;
import com.EhospitalApp.dto.AppointmentRequestDTO;
import com.EhospitalApp.dto.AppointmentResponseDto;
import com.EhospitalApp.dto.FixAppointmentRequestDTO;
import com.EhospitalApp.dto.FixAppointmentResponseFinalDTO;
import com.EhospitalApp.dto.FixAppointmentResult;
import com.EhospitalApp.dto.UpcomingAppointmentsDTO;
import com.EhospitalApp.models.AppointmentRequest;
import com.EhospitalApp.models.ArchivedAppointmentRequest;
import com.EhospitalApp.models.Department;
import com.EhospitalApp.models.MasClinic;
import com.EhospitalApp.repo.AppointmentFunctionRepository;
import com.EhospitalApp.repo.AppointmentRepository;
import com.EhospitalApp.repo.AppointmentRequestMainTableRepository;
import com.EhospitalApp.repo.AppointmentRequestRepository;
import com.EhospitalApp.repo.AppointmentTempRepository;
import com.EhospitalApp.repo.ArchivedAppointmentRequestRepository;
import com.EhospitalApp.repo.FixAppointmentRepository;
import com.EhospitalApp.repo.MasClinicRepository;
import com.EhospitalApp.repo.MasDepartmentRepository;
import com.EhospitalApp.util.Filterchar;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class AppointmentService {

	private final AppointmentFunctionRepository appointmentFunctionRepository;

	private final AppointmentTempRepository appointmentTempRepository;

	private final AppointmentRepository appointmentRepository;

	private final FixAppointmentRepository fixAppointmentRepository;

	private final Filterchar filterchar;

	private final FixAppointmentService fixAppointmentService;

	private final AppointmentRequestRepository appointmentRequestRepository;

	private final ArchivedAppointmentRequestRepository archiveRepoAppointmentRequestRepository;

	private final MasClinicRepository masClinicRepository;

	private final MasDepartmentRepository masDepartmentRepository;
	
	private final AppointmentRequestMainTableRepository appointmentMainTableRepo;

	public AppointmentService(AppointmentFunctionRepository appointmentFunctionRepository, Filterchar filterchar,
			FixAppointmentRepository fixAppointmentRepository, AppointmentRepository appointmentRepository,
			AppointmentTempRepository appointmentTempRepository, FixAppointmentService fixAppointmentService,
			AppointmentRequestRepository appointmentRequestRepository,
			ArchivedAppointmentRequestRepository archiveRepoAppointmentRequestRepository,
			MasClinicRepository masClinicRepository, MasDepartmentRepository masDepartmentRepository,AppointmentRequestMainTableRepository appointmentMainTableRepo) {
		this.appointmentFunctionRepository = appointmentFunctionRepository;
		this.filterchar = filterchar;
		this.fixAppointmentRepository = fixAppointmentRepository;
		this.appointmentRepository = appointmentRepository;
		this.appointmentTempRepository = appointmentTempRepository;
		this.fixAppointmentService = fixAppointmentService;
		this.appointmentRequestRepository = appointmentRequestRepository;
		this.archiveRepoAppointmentRequestRepository = archiveRepoAppointmentRequestRepository;
		this.masClinicRepository = masClinicRepository;
		this.masDepartmentRepository = masDepartmentRepository;
		this.appointmentMainTableRepo=appointmentMainTableRepo;
	}

	public BigDecimal createAppointment(AppointmentRequestDTO dto) throws SQLException {
		validateAppointmentRequest(dto);
		return appointmentFunctionRepository.saveAppointment(dto);
	}

	private void validateAppointmentRequest(AppointmentRequestDTO dto) {
		if (dto.getMobileNo() == null || !dto.getMobileNo().matches("\\d{10}")) {
			throw new IllegalArgumentException("Invalid mobile number. It must be 10 digits.");
		}
		if (dto.getDob() == null) {
			throw new IllegalArgumentException("Date of birth cannot be null.");
		}
	}

	public FixAppointmentRequestDTO processAppointment(FixAppointmentRequestDTO dto) {

		FixAppointmentRequestDTO clean = new FixAppointmentRequestDTO();

		clean.setHealth_id(dto.getHealth_id() != null ? filterchar.killchar(dto.getHealth_id()) : null);

		clean.setHealth_no(dto.getHealth_no() != null ? filterchar.killchar(dto.getHealth_no()) : null);

		clean.setIn_fathername(filterchar.killchar(dto.getIn_fathername()));
		clean.setIn_mothername(filterchar.killchar(dto.getIn_mothername()));
		clean.setIn_pat_rel_str(filterchar.killchar(dto.getIn_pat_rel_str()));
		clean.setIn_bpl_verified_by(filterchar.killchar(dto.getIn_bpl_verified_by()));
		clean.setIn_others_details(filterchar.killchar(dto.getIn_others_details()));
		clean.setIn_jail_details(filterchar.killchar(dto.getIn_jail_details()));
		clean.setIn_cghscardno(filterchar.killchar(dto.getIn_cghscardno()));
		clean.setIn_age(filterchar.killchar(dto.getIn_age()));
		clean.setNew_followup(filterchar.killchar(dto.getNew_followup()));
		clean.setPrv_reg_no(filterchar.killchar(dto.getPrv_reg_no()));
		clean.setIn_aadhaarImg(filterchar.killchar(dto.getIn_aadhaarImg()));
		clean.setIn_aadhaarId(filterchar.killchar(dto.getIn_aadhaarId()));

		clean.setBirth_order(dto.getBirth_order());
		clean.setPragnancy_indicator(dto.getPragnancy_indicator());
		clean.setGravida(dto.getGravida());
		clean.setParity(dto.getParity());
		clean.setDuration_of_pragnancy(dto.getDuration_of_pragnancy());
		clean.setHos_id(dto.getHos_id());

		clean.setApp_date(dto.getApp_date());
		clean.setRegno(filterchar.killchar(dto.getRegno()));
		clean.setTmp_app_id(filterchar.killchar(dto.getTmp_app_id()));
		clean.setEnt_system(filterchar.killchar(dto.getEnt_system()));
		clean.setApp_time_str(filterchar.killchar(dto.getApp_time_str()));
		clean.setIs_auto_doc(filterchar.killchar(dto.getIs_auto_doc()));
		clean.setIs_with_uhid(filterchar.killchar(dto.getIs_with_uhid()));
		clean.setContextPath(filterchar.killchar(dto.getContextPath()));
		clean.setMblno(filterchar.killchar(dto.getMblno()));
		clean.setEmail(filterchar.killchar(dto.getEmail()));
		clean.setHid(filterchar.killchar(dto.getHid()));
		clean.setHid_available(filterchar.killchar(dto.getHid_available()));
		clean.setPre_reg_no(filterchar.killchar(dto.getPre_reg_no()));

		clean.setDept_id(dto.getDept_id());
		clean.setUnit_id(dto.getUnit_id());
		clean.setClinic_id(dto.getClinic_id());
		clean.setRoom_id(dto.getRoom_id());
		clean.setDoc_id(dto.getDoc_id());
		clean.setUid(dto.getUid());
		clean.setApp_type(dto.getApp_type());
		clean.setApp_cat(dto.getApp_cat());
		clean.setEntry_source(dto.getEntry_source());

		clean.setIs_payonline(dto.getIs_payonline());

		clean.setIn_email(filterchar.killchar(dto.getIn_email()));
		clean.setIn_ent_from(filterchar.killchar(dto.getIn_ent_from()));
		clean.setIn_mobile_no(filterchar.killchar(dto.getIn_mobile_no()));
		clean.setIn_patient_name(filterchar.killchar(dto.getIn_patient_name()));
		clean.setIn_p_address(filterchar.killchar(dto.getIn_p_address()));
		clean.setIn_dob(filterchar.killchar(dto.getIn_dob()));

		clean.setIn_gender(dto.getIn_gender());
		clean.setFlag_tp(dto.getFlag_tp());
		clean.setIn_state_code(dto.getIn_state_code());
		clean.setIn_country_code(dto.getIn_country_code());
		clean.setIn_billing_type(dto.getIn_billing_type());
		clean.setIn_religion(dto.getIn_religion());
		clean.setIn_hospital_id(dto.getIn_hospital_id());

		return clean;
	}

	public BigDecimal save_temporary_data(FixAppointmentRequestDTO dto) {

		Integer newFollowUpFlag = (!dto.getNew_followup().equalsIgnoreCase("New") && !dto.getNew_followup().equals("0"))
				? 1
				: 0;

		// Call the saveTempData method with all parameters from DTO
		Map<String, Object> result = appointmentTempRepository.saveTempData(dto.getIn_patient_name(), // inPatientName
				dto.getIn_gender(), // inGender
				dto.getIn_p_address(), // inPAddress
				dto.getIn_dob(), // inDob
				dto.getIn_state_code(), // inStateCode
				dto.getIn_country_code(), // inCountryCode
				dto.getIn_mobile_no(), // inMobileNo
				dto.getEmail(), // inEmail
				dto.getIn_billing_type(), // inBillingType
				dto.getIn_religion(), // inReligion
				dto.getIn_hospital_id(), // inHospitalId
				dto.getIn_ent_from(), // inEntFrom
				dto.getIn_fathername(), // inFathername
				dto.getIn_mothername(), // inMothername
				dto.getIn_pat_rel_str(), // inPatRelStr
				dto.getIn_bpl_verified_by(), // inBplVerifiedBy
				dto.getIn_others_details(), // inOthersDetails
				dto.getIn_jail_details(), // inJailDetails
				dto.getIn_cghscardno(), // inCghscardno
				dto.getIn_age(), // inAge
				newFollowUpFlag, // intNewFollowup
				dto.getBirth_order(), // birthOrder
				dto.getParity(), // parity
				dto.getGravida(), // gravida
				dto.getPragnancy_indicator(), // pragnancyIndicator
				dto.getDuration_of_pragnancy(), // durationOfPragnancy
				dto.getPrv_reg_no(), // prvRegNo
				dto.getHealth_id(), // healthId
				dto.getHealth_no() // healthNo
		);

		// Extract the appointment_id from the result map
		BigDecimal appointmentId = (BigDecimal) result.get("out_appointment_id");
		String outTxt = (String) result.get("out_txt");

		// You can log the result message if needed
		if (outTxt != null && !outTxt.contains("Success")) {
			// Log error or handle accordingly
			System.out.println("Appointment creation message: " + outTxt);
		}

		return appointmentId;
	}

	public String save_fix_appointmnet_with_aadhar(FixAppointmentRequestDTO dto) {

		FixAppointmentResponseFinalDTO result = fixAppointmentService.save_fix_appointmnet_with_aadhar(dto.getFlag_tp(),
				dto.getHid(), dto.getHid_available(), dto.getIn_aadhaarId(), dto.getIn_aadhaarImg(), dto.getIn_token(),
				dto.getHos_id(), dto.getDept_id(), dto.getUnit_id(), dto.getClinic_id(), dto.getRoom_id(),
				dto.getDoc_id(), dto.getApp_date(), dto.getRegno(), dto.getTmp_app_id(), dto.getUid(),
				dto.getEnt_system(), dto.getApp_type(), dto.getApp_cat(), dto.getApp_time_str(), dto.getIs_auto_doc(),
				dto.getIs_with_uhid(), dto.getContextPath(), dto.getMblno(), dto.getEmail(), dto.getIs_payonline(),
				dto.getEntry_source(), dto.getPre_reg_no());

		return buildJson(result, dto);
	}

	private String buildJson(FixAppointmentResponseFinalDTO r, FixAppointmentRequestDTO dto) {
		Map<String, Object> map = new LinkedHashMap<>();

		map.put("error_code", r.getError_string());
		map.put("appointment_id", r.getAppointment_id());
		map.put("que_no", r.getQue_no());
		map.put("dept_name", r.getDept_name());
		map.put("clinic_name", r.getClinic_name());
		map.put("doc_name", r.getDept_name());
		map.put("error_string", r.getError_string());
		map.put("room_name", r.getRoom_name());
		map.put("app_date", dto.getApp_date());
		map.put("hid", r.getHid());
		map.put("aadhaarId", dto.getIn_aadhaarId());
		map.put("status", r.getError_string());

		try {
			return new ObjectMapper().writeValueAsString(map);
		} catch (Exception e) {
			return "{\"error\":\"JSON build failed\"}";
		}
	}

	public void adjustAppointmentCategory(FixAppointmentRequestDTO data) {
		if (data.getIn_hospital_id() == 4) {
			data.setApp_cat(0);
		}
	}

	/*
	 * public List<Object> getAppointmentHistory(String mobileNo) {
	 * 
	 * List<Object> finalList = new ArrayList<>();
	 * 
	 * // Fetch live data List<AppointmentRequest> liveData =
	 * appointmentRequestRepository.findPastAppointments(mobileNo);
	 * 
	 * // Fetch archived data List<ArchivedAppointmentRequest> archivedData =
	 * archiveRepoAppointmentRequestRepository .findPastAppointments(mobileNo);
	 * 
	 * // Merge results finalList.addAll(liveData); finalList.addAll(archivedData);
	 * 
	 * // Sort by req_date DESC finalList.sort((a, b) -> { Date d1 = (a instanceof
	 * AppointmentRequest) ? ((AppointmentRequest) a).getReqDate() :
	 * ((ArchivedAppointmentRequest) a).getReqDate();
	 * 
	 * Date d2 = (b instanceof AppointmentRequest) ? ((AppointmentRequest)
	 * b).getReqDate() : ((ArchivedAppointmentRequest) b).getReqDate();
	 * 
	 * return d2.compareTo(d1); });
	 * 
	 * return finalList; }
	 */

	public List<Object> getUpcomingAppointments(String mobileNo) {
		return appointmentRequestRepository.findUpcomingAppointments(mobileNo);
	}

	public List<AppointmentHistoryDTO> getAppointmentHistoryByRegNo(String regNo) {
		List<AppointmentHistoryDTO> finalList = new ArrayList<>();

		// Fetch live data (from main appointment table)
		List<AppointmentRequest> liveData = appointmentRequestRepository.findPastAppointmentsByRegNo(regNo);

		// Fetch archived data (from archive table)
		List<ArchivedAppointmentRequest> archivedData = archiveRepoAppointmentRequestRepository
				.findPastAppointmentsByRegNo(regNo);

		// Convert live data to DTO
		for (AppointmentRequest appointment : liveData) {
			AppointmentHistoryDTO dto = convertToDTO(appointment);
			finalList.add(dto);
		}

		// Convert archived data to DTO
		for (ArchivedAppointmentRequest archivedAppointment : archivedData) {
			AppointmentHistoryDTO dto = convertToDTO(archivedAppointment);
			finalList.add(dto);
		}

		// Sort by req_date DESC
		finalList.sort((dto1, dto2) -> dto2.getReqDate().compareTo(dto1.getReqDate()));

		return finalList;
	}

	private AppointmentHistoryDTO convertToDTO(AppointmentRequest appointment) {
		// Fetch department name
		String departmentName = getDepartmentNameById(appointment.getDeptId());

		// Fetch clinic name
		String clinicName = getClinicNameById(appointment.getClinicId());

		return new AppointmentHistoryDTO(appointment.getPatientName().replace("^", " "), departmentName, // Now using the fetched
																						// department name
				appointment.getIsAttended(), appointment.getReqDate(), appointment.getDoctorName().replace("^", " "),
				appointment.getRegNo(), appointment.getAppointmentId(), appointment.getAppDate(), clinicName 
																																																						// name
		);
	}

	// Helper method to convert ArchivedAppointmentRequest to DTO
	private AppointmentHistoryDTO convertToDTO(ArchivedAppointmentRequest archivedAppointment) {
		// Fetch department name
		String departmentName = getDepartmentNameById(archivedAppointment.getDeptId());

		// Fetch clinic name
		String clinicName = getClinicNameById(archivedAppointment.getClinicId());

		return new AppointmentHistoryDTO(archivedAppointment.getPatientName(), departmentName,
				archivedAppointment.getIsAttended(), archivedAppointment.getReqDate(),
				archivedAppointment.getDoctorName(), archivedAppointment.getRegNo(),
				archivedAppointment.getAppointmentId(), archivedAppointment.getAppDate(), clinicName);
	}

	// Method to fetch department name by deptId
	private String getDepartmentNameById(Short deptId) {
		if (deptId == null) {
			return null;
		}
		try {
			// Convert Short to Integer since your Department entity uses Integer
			Integer deptIdInt = deptId.intValue();
			return masDepartmentRepository.findById(deptIdInt).map(Department::getDeptName).orElse(null);
		} catch (Exception e) {
			// Log error and return null
			System.err.println("Error fetching department name for deptId: " + deptId + ", error: " + e.getMessage());
			return null;
		}
	}

	// Method to fetch clinic name by clinicId
	private String getClinicNameById(Integer clinicId) {
		if (clinicId == null) {
			return null;
		}
		try {
			return masClinicRepository.findById(clinicId).map(MasClinic::getClinicName).orElse(null);
		} catch (Exception e) {
			// Log error and return null
			System.err.println("Error fetching clinic name for clinicId: " + clinicId + ", error: " + e.getMessage());
			return null;
		}
	}

	public List<AppointmentRequest> getUpcomingAppointmentByRegNo(String regNo) {

		List<AppointmentRequest> findTodayAndUpcomingAppointmentsByRegNo = appointmentRequestRepository
				.findTodayAndUpcomingAppointmentsByRegNo(regNo);
		
		return findTodayAndUpcomingAppointmentsByRegNo;
	}
	
	
	

	public UpcomingAppointmentsDTO toUpcomingAppointmentsDTO(AppointmentRequest a, String departmentName,
			String clinicName) {

		String formattedDate = null;
		if (a.getReqDate() != null) {
			formattedDate = new java.text.SimpleDateFormat("dd/MM/yyyy").format(a.getReqDate());
		}
		
		String formattedAppDate=null;
		if (a.getAppDate() != null) {
			formattedAppDate = new java.text.SimpleDateFormat("dd/MM/yyyy").format(a.getAppDate());
		}
		

		String formattedTime = a.getAppTimeStr() != null ? a.getAppTimeStr() : "";

		return new UpcomingAppointmentsDTO(a.getAppointmentId() != null ? a.getAppointmentId().longValue() : null,
				a.getRegNo(), a.getPatientName(), a.getMobileNo(), departmentName, 
				clinicName, 
				a.getDoctorName(), formattedDate, formattedTime,formattedAppDate,a.getAppStatus());
	}

	public Object cancelAppointment(int hosId, BigDecimal appNo, Integer uid, String entrySystem) {
		return appointmentMainTableRepo.callCancelAppointment(hosId, appNo, uid, entrySystem);
	}

	public List<AppointmentRequest> getUpcomingAppointmentByMobile(String mobileNo) {
		List<AppointmentRequest> findUpcomingAppointmentsByMobile = appointmentRequestRepository.findUpcomingAppointmentsByMobile(mobileNo);
		return findUpcomingAppointmentsByMobile;
	}

}
