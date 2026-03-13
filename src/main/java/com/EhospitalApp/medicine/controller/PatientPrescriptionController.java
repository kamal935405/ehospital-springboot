package com.EhospitalApp.medicine.controller;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Base64;
import java.util.Calendar;
import java.util.*;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.thymeleaf.TemplateEngine;

import com.EhospitalApp.dto.MasUnitId;
import com.EhospitalApp.medicine.dto.PatientVisitDTO;
import com.EhospitalApp.medicine.models.PatientPrescriptionFinal;
import com.EhospitalApp.medicine.repo.PatientPrescriptionRepository;
import com.EhospitalApp.medicine.service.PatientPrescriptionsService;
import com.EhospitalApp.models.Department;
import com.EhospitalApp.models.MasEmployee;
import com.EhospitalApp.models.MasUnit;
import com.EhospitalApp.models.PatientDetails;
import com.EhospitalApp.repo.DepartmentsRepository;
import com.EhospitalApp.repo.MasEmployeeRepository;
import com.EhospitalApp.repo.MasUnitRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.util.AddressFormatterUtil;
import com.EhospitalApp.util.AgeCalculator;
import com.EhospitalApp.util.ApiResponse;

import io.jsonwebtoken.io.IOException;

@RestController
@RequestMapping("/api/prescriptions")
public class PatientPrescriptionController {

	
	private PatientPrescriptionsService service;
	
	
    private PatientPrescriptionRepository repository;
	
	private TemplateEngine templateEngine;
	
	private PatientDetailsRepository patientDetailsRepository;
	
	private DepartmentsRepository departmentRepository;
	
    private MasUnitRepository masUnitRepository;
    
    private MasEmployeeRepository masEmployeeRepository;
    
    
    private AddressFormatterUtil addressFormatterUtil;
	

	public PatientPrescriptionController(TemplateEngine templateEngine,PatientPrescriptionsService service,PatientPrescriptionRepository repository,PatientDetailsRepository patientDetailsRepository,DepartmentsRepository departmentRepository,MasUnitRepository masUnitRepository,MasEmployeeRepository masEmployeeRepository,AddressFormatterUtil addressFormatterUtil) {
		this.templateEngine = templateEngine;
		this.service=service;
		this.repository=repository;
		this.patientDetailsRepository=patientDetailsRepository;
		this.departmentRepository=departmentRepository;
		this.masUnitRepository=masUnitRepository;
		this.masEmployeeRepository=masEmployeeRepository;
		this.addressFormatterUtil=addressFormatterUtil;
	}

	/*
	 * @GetMapping("/by-uhid") public
	 * ResponseEntity<List<PatientPrescriptionResponseDTO>>
	 * getByUHID(@RequestParam("uhid") String uhid) {
	 * 
	 * List<PatientPrescriptionResponseDTO> prescriptions =
	 * service.getByPatientUHID(uhid); if (prescriptions.isEmpty()) {
	 * 
	 * //return new ApiResponse<>(false, "No prescriptions found for UHID: " + uhid,
	 * null); } return ResponseEntity.ok(prescriptions); //return new
	 * ApiResponse<>(true, "Prescriptions found", prescriptions); }
	 */
	
	/*
	 * @GetMapping("/by-uhid") public ApiResponse<PatientVisitDTO>
	 * getByUHID(@RequestParam("uhid") String uhid) {
	 * 
	 * 
	 * List<PatientPrescriptionFinal> data =
	 * repository.findByPatientIdUHIDWithDetails(uhid);
	 * 
	 * String patientIdUHID = data.get(0).getPatientIdUHID();
	 * 
	 * PatientDetails patientData =
	 * patientDetailsRepository.findByRegNo(patientIdUHID); Integer deptId =
	 * data.get(0).getDeptId(); Department department =
	 * departmentRepository.findByDeptId(deptId);
	 * 
	 * 
	 * 
	 * Integer unitId = data.get(0).getUnitId(); MasUnitId masUnitId = new
	 * MasUnitId(); masUnitId.setUnitId(unitId); masUnitId.setHospitalId(4);
	 * 
	 * Optional<MasUnit> unit = masUnitRepository.findById(masUnitId);
	 * 
	 * String drEmployeeId = data.get(0).getDrEmployeeId(); Optional<MasEmployee>
	 * doctorData = masEmployeeRepository.findByEmployeeId(drEmployeeId);
	 * 
	 * //find department name by there department id
	 * 
	 * Calendar cal = Calendar.getInstance(); cal.setTime(patientData.getDob());
	 * LocalDate dob = LocalDate.of( cal.get(Calendar.YEAR), cal.get(Calendar.MONTH)
	 * + 1, cal.get(Calendar.DAY_OF_MONTH) );
	 * 
	 * String queueNo = "N/A"; if (data.get(0).getQueueNo() != null) { queueNo =
	 * String.valueOf(data.get(0).getQueueNo()); }
	 * 
	 * 
	 * Integer genderCode = patientData.getGender(); // Convert to string
	 * representation String genderString; if (genderCode != null) { switch
	 * (genderCode) { case 1: genderString = "Male"; break; case 2: genderString =
	 * "Female"; break; case 4: genderString = "Other"; break; default: genderString
	 * = "Unknown"; } } else { genderString = "Unknown"; }
	 * 
	 * PatientVisitDTO visitDTO = new PatientVisitDTO(
	 * data.get(0).getPatientIdUHID(),
	 * patientData.getFirstName().toUpperCase()+" "+patientData.getMiddleName().
	 * toUpperCase()+" "+patientData.getLastName().toUpperCase(),
	 * AgeCalculator.calculateAge(dob), genderString, department.getDeptName(),
	 * deptId.toString(), patientData.getFathersName(), patientData.getAddress(),
	 * patientData.getMobileNo(),
	 * "Dr."+doctorData.get().getGivenName().toUpperCase(),
	 * data.get(0).getRoomId().toString(), queueNo, unit.get().getUnitName(),
	 * data.get(0).getId().toString() ); return new ApiResponse<>(true,
	 * "Prescriptions found", visitDTO); }
	 */
	
	@GetMapping("/by-uhid")
	public ApiResponse<List<PatientVisitDTO>> getByUHID(@RequestParam("uhid") String uhid) {
	    List<PatientPrescriptionFinal> prescriptions = repository.findByPatientIdUHIDWithDetails(uhid);
	    
	    if (prescriptions.isEmpty()) {
	        return new ApiResponse<>(false, "No prescriptions found for UHID: " + uhid, Collections.emptyList());
	    }
	    
	    List<PatientVisitDTO> visitDTOs = convertToVisitDTOs(prescriptions);
	    return new ApiResponse<>(true, "Prescriptions found", visitDTOs);
	}

	private List<PatientVisitDTO> convertToVisitDTOs(List<PatientPrescriptionFinal> prescriptions) {
	    // Create caches to avoid duplicate database calls
	    Map<String, PatientDetails> patientCache = new HashMap<>();
	    Map<Integer, Department> departmentCache = new HashMap<>();
	    Map<String, MasEmployee> doctorCache = new HashMap<>();
	    Map<String, MasUnit> unitCache = new HashMap<>(); // Key: unitId-hospitalId
	    
	    return prescriptions.stream()
	            .map(prescription -> {
	                // Get or fetch patient details for THIS prescription's UHID
	                PatientDetails patientData = patientCache.computeIfAbsent(
	                    prescription.getPatientIdUHID(),
	                    patientUhid -> patientDetailsRepository.findByRegNo(patientUhid)
	                );
	                
	                // Convert to DTO with all data
	                return convertToVisitDTO(prescription, patientData, departmentCache, doctorCache, unitCache);
	            })
	            .collect(Collectors.toList());
	}

	private PatientVisitDTO convertToVisitDTO(PatientPrescriptionFinal prescription, 
	                                          PatientDetails patientData,
	                                          Map<Integer, Department> departmentCache,
	                                          Map<String, MasEmployee> doctorCache,
	                                          Map<String, MasUnit> unitCache) {
	    
	    // Get or fetch department for THIS prescription
	    Department department = departmentCache.computeIfAbsent(
	        prescription.getDeptId(),
	        deptId -> departmentRepository.findByDeptId(deptId)
	    );
	    
	    // Get or fetch unit for THIS prescription
	    String unitCacheKey = prescription.getUnitId() + "-4"; // unitId-hospitalId
	    MasUnit unit = unitCache.computeIfAbsent(
	        unitCacheKey,
	        key -> {
	            MasUnitId unitId = createMasUnitId(prescription.getUnitId());
	            return masUnitRepository.findById(unitId).orElse(null);
	        }
	    );
	    
	    // Get or fetch doctor for THIS prescription
	    MasEmployee doctor = doctorCache.computeIfAbsent(
	        prescription.getDrEmployeeId(),
	        empId -> masEmployeeRepository.findByEmployeeId(empId).orElse(null)
	    );
	    
	    return buildPatientVisitDTO(prescription, patientData, department, unit, doctor);
	}

	private MasUnitId createMasUnitId(Integer unitId) {
	    MasUnitId masUnitId = new MasUnitId();
	    masUnitId.setUnitId(unitId);
	    masUnitId.setHospitalId(4); // Consider making this configurable
	    return masUnitId;
	}

	private PatientVisitDTO buildPatientVisitDTO(PatientPrescriptionFinal prescription,
	                                             PatientDetails patientData,
	                                             Department department,
	                                             MasUnit unit,
	                                             MasEmployee doctor) {
	    
	    // Handle null patient data gracefully
	    if (patientData == null) {
	        return createDefaultVisitDTO(prescription, department, unit, doctor);
	    }
	    
	    String patientName = formatPatientName(patientData);
	    String age = calculateAgeFromDate(patientData.getDob());
	    String gender = convertGenderCodeToString(patientData.getGender());
	    String doctorName = formatDoctorName(doctor);
	    
	    String unitName = (unit != null) ? unit.getUnitName() : "N/A";
	    String roomId = (prescription.getRoomId() != null) ? prescription.getRoomId().toString() : "N/A";
	    String prescriptionId = (prescription.getId() != null) ? prescription.getId().toString() : "N/A";
	    
	    String formattedAddress = addressFormatterUtil.formatAddress(patientData.getAddress());
	    
	    // Use constructor directly
	    return new PatientVisitDTO(
	        prescription.getPatientIdUHID(),
	        patientName,
	        age,
	        gender,
	        department != null ? department.getDeptName() : "N/A",
	        department != null ? String.valueOf(department.getDeptId()) : "N/A",
	        patientData.getFathersName(),
	        formattedAddress,
	        patientData.getMobileNo(),
	        doctorName,
	        roomId,
	        "",
	        unitName,	
	        prescriptionId
	    );
	}

	private PatientVisitDTO createDefaultVisitDTO(PatientPrescriptionFinal prescription,
	                                             Department department,
	                                             MasUnit unit,
	                                             MasEmployee doctor) {
	    String doctorName = formatDoctorName(doctor);
	    String queueNo = " ";
	    String unitName = (unit != null) ? unit.getUnitName() : "N/A";
	    String roomId = (prescription.getRoomId() != null) ? prescription.getRoomId().toString() : "N/A";
	    String prescriptionId = (prescription.getId() != null) ? prescription.getId().toString() : "N/A";
	    
	    return new PatientVisitDTO(
	        prescription.getPatientIdUHID(),
	        "Patient Data Not Available",
	        "N/A",
	        "Unknown",
	        department != null ? department.getDeptName() : "N/A",
	        department != null ? String.valueOf(department.getDeptId()) : "N/A",
	        "N/A",
	        "N/A",
	        "N/A",
	        doctorName,
	        roomId,
	        queueNo,
	        unitName,
	        prescriptionId
	    );
	}

	private String formatPatientName(PatientDetails patientData) {
	    return Stream.of(patientData.getFirstName(), patientData.getMiddleName(), patientData.getLastName())
	            .filter(Objects::nonNull)
	            .map(String::toUpperCase)
	            .collect(Collectors.joining(" "));
	}

	private String calculateAgeFromDate(Date dob) {
	    if (dob == null) return "N/A";
	    
	    LocalDate birthDate = dob.toInstant()
	            .atZone(ZoneId.systemDefault())
	            .toLocalDate();
	    
	    return AgeCalculator.calculateAge(birthDate);
	}

	private String convertGenderCodeToString(Integer genderCode) {
	    if (genderCode == null) return "Unknown";
	    
	    return switch (genderCode) {
	        case 1 -> "Male";
	        case 2 -> "Female";
	        case 4 -> "Other";
	        default -> "Unknown";
	    };
	}

	private String formatDoctorName(MasEmployee doctor) {
	    if (doctor == null || doctor.getGivenName() == null) return "N/A";
	    return "Dr. " + doctor.getGivenName().toUpperCase();
	}

	private String getQueueNumber(Integer queueNo) {
	    return (queueNo != null) ? String.valueOf(queueNo) : "N/A";
	}
	
	
	@GetMapping("/pdf-by-uhid")
	public ResponseEntity<byte[]> generatePrescriptionPdf(
	        @RequestParam int priscriptionId,
	        @RequestParam String uhid) {

	    PatientPrescriptionFinal prescription =
	            repository.findByIdAndPatientIdUHID(priscriptionId, uhid)
	                    .orElseThrow(() ->
	                            new ResponseStatusException(
	                                    HttpStatus.NOT_FOUND,
	                                    "Prescription not found for given UHID"));

	    String base64Pdf = prescription.getPrescriptionPdfPathByte();

	    if (base64Pdf == null || base64Pdf.isBlank()) {
	        throw new ResponseStatusException(
	                HttpStatus.NO_CONTENT,
	                "PDF not available for this prescription");
	    }

	    
	    if (base64Pdf.contains(",")) {
	        base64Pdf = base64Pdf.substring(base64Pdf.indexOf(",") + 1);
	    }

	    byte[] pdfBytes = Base64.getDecoder().decode(base64Pdf);

	    HttpHeaders headers = new HttpHeaders();
	    headers.setContentType(MediaType.APPLICATION_PDF);
	    headers.setContentDisposition(
	            ContentDisposition.inline()
	                    .filename("Prescription_" + uhid + ".pdf")
	                    .build());

	    return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
	}

	
	
	
	
	
	
	
	
	/*
	 * @GetMapping("/by-patient") public
	 * ResponseEntity<List<PatientPrescriptionResponseDTO>>
	 * getPrescriptionsByPatientId(
	 * 
	 * @RequestParam("uhid") String uhid) { List<PatientPrescriptionResponseDTO>
	 * prescriptions = service.getPrescriptionsByPatientId(uhid); return
	 * ResponseEntity.ok(prescriptions); }
	 */
	
	
	/*
	 * @GetMapping("/pdf-by-uhid") public ResponseEntity<byte[]>
	 * generatePrescriptionPdf(@RequestParam int priscriptionId,@RequestParam String
	 * uhid) throws Exception {
	 * 
	 * //finding patient prescription by there prescription id and uhid
	 * List<PatientPrescription> patientPriscriptionById =
	 * service.getByUhidAndPrescriptionId(uhid, priscriptionId).map(List::of)
	 * .orElseGet(Collections::emptyList);
	 * 
	 * Map<String, Object> model = new HashMap<>();
	 * 
	 * 
	 * if (!patientPriscriptionById.isEmpty()) { PatientPrescription prescription =
	 * patientPriscriptionById.get(0);
	 * 
	 * 
	 * model.put("generalHealth",
	 * "The patient is alert, oriented, and afebrile. Blood pressure is within normal range at 118/76 mmHg. "
	 * +
	 * "Pulse rate is 78 bpm, regular. No pallor, cyanosis, or jaundice observed. Respiratory sounds are clear. "
	 * + "No signs of dehydration.");
	 * 
	 * model.put("symptoms",
	 * "Patient complains of persistent dry cough and low-grade fever for the past 5 days, especially during the night. "
	 * +
	 * "Reports nasal congestion and mild throat irritation. No shortness of breath. "
	 * + "No history of recent travel or known COVID exposure.");
	 * 
	 * model.put("investigation",
	 * "Suggested investigations include: Complete Blood Count (CBC), C-Reactive Protein (CRP), Chest X-ray PA view, "
	 * +
	 * "and RT-PCR for COVID-19. Advised to monitor oxygen saturation at home using a pulse oximeter. "
	 * +
	 * "Further investigations may include LFT and kidney function test depending on the results of initial screening."
	 * );
	 * 
	 * 
	 * model.put("advice",
	 * "Take plenty of rest. Drink warm fluids (water, herbal teas, soups) to stay hydrated. "
	 * );
	 * 
	 * 
	 * model.put("prescriptionDate", prescription.getCreatedAt());
	 * 
	 * // Add list of medicines // List<MedicineDetailsPatient> medicines =
	 * prescription.getMedicineDetails(); //model.put("medicineList", medicines);
	 * 
	 * 
	 * 
	 * List<MedicineDetailsPatientDTO> medicines = new ArrayList<>();
	 * 
	 * MedicineDetailsPatientDTO m1 = new MedicineDetailsPatientDTO();
	 * m1.setMedicineType("Tab"); m1.setMedicineName("Paracetamol");
	 * m1.setMedicinePerDay("3"); m1.setMedicineQuantity("5");
	 * m1.setMedicineDurationUnit("10 days");
	 * m1.setMedicineAdvice("Take 1 tablet every 6 hours");
	 * 
	 * MedicineDetailsPatientDTO m2 = new MedicineDetailsPatientDTO();
	 * m2.setMedicineType("Tab"); m2.setMedicineName("Ibuprofen");
	 * m2.setMedicinePerDay("3"); m2.setMedicineQuantity("5");
	 * m2.setMedicineDurationUnit("5 week");
	 * m2.setMedicineAdvice("Take 1 tablet twice daily");
	 * 
	 * // Add to list medicines.add(m1); medicines.add(m2);
	 * 
	 * 
	 * model.put("medicineList", medicines);
	 * 
	 * }
	 * 
	 * // model.put("logoScr", toBase64DataUri(
	 * "src/main/resources/static/images/AIIMS_CLINICAL_CHEMISTRY.jpg","jpg")); //
	 * model.put("swatchBharatLogo",
	 * toBase64DataUri("src/main/resources/static/images/Swach-Bharat_Preview.png",
	 * "png")); // model.put("leftFooterLogo",
	 * toBase64DataUri("src/main/resources/static/images/pm-jay.png", "png"));
	 * //model.put("rightFooterLogo",
	 * toBase64DataUri("src/main/resources/static/images/meraashpatal.png", "png"));
	 * //model.put("watermarkLogo",
	 * toBase64DataUri("src/main/resources/static/images/aiims_watermark_15%.png",
	 * "png"));
	 * 
	 * 
	 * model.put("logoScr", toBase64DataUri("AIIMS_CLINICAL_CHEMISTRY.jpg", "jpg"));
	 * model.put("swatchBharatLogo", toBase64DataUri("Swach-Bharat_Preview.png",
	 * "png")); model.put("leftFooterLogo", toBase64DataUri("pm-jay.png", "png"));
	 * model.put("rightFooterLogo", toBase64DataUri("meraashpatal.png", "png"));
	 * model.put("watermarkLogo", toBase64DataUri("aiims_watermark_15%.png",
	 * "png")); model.put("doctorSignature", toBase64DataUri("signature.png",
	 * "png"));
	 * 
	 * 
	 * 
	 * model.put("uhid", 107515176); model.put("patientName", "Mrs pooja bagga");
	 * model.put("age", "48 years 4 months 17 days"); model.put("gender", "Male");
	 * model.put("departmentName", "Obs and Gynae "); model.put("departmentNo",
	 * "20220030012320"); model.put("fatherName", "suraj kumar bagga");
	 * model.put("address", "MAYUR VIHAR, DELHI, PIN 110096, INDIA");
	 * model.put("mobile", "7068342967"); model.put("doctor", "Dr. A. Sharma");
	 * model.put("roomNo", "14"); model.put("queueNO", "F22"); model.put("unit",
	 * "Unit-II Paedietric");
	 * 
	 * 
	 * // Prepare Thymeleaf context Context context = new Context();
	 * context.setVariables(model);
	 * 
	 * // Render Thymeleaf template to HTML string String htmlContent =
	 * templateEngine.process("patient-priscription-template.html", context);
	 * 
	 * ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
	 * PdfRendererBuilder builder = new PdfRendererBuilder();
	 * 
	 * builder.useFastMode(); builder.withHtmlContent(htmlContent, null);
	 * builder.toStream(outputStream);
	 * 
	 * // Embed fonts for Hindi/Unicode builder.useFont(() ->
	 * getClass().getResourceAsStream(
	 * "/fonts/NotoSansDevanagari-VariableFont_wdth,wght.ttf"),
	 * "NotoSansDevanagari"); builder.useFont(() ->
	 * getClass().getResourceAsStream("/fonts/Arial-Unicode-MS.ttf"),
	 * "Arial Unicode MS"); builder.useFont(() ->
	 * getClass().getResourceAsStream("/fonts/mangal.ttf"), "Mangal");
	 * 
	 * // Optional accessibility setting builder.usePdfUaAccessbility(true);
	 * 
	 * builder.run();
	 * 
	 * byte[] pdfBytes = outputStream.toByteArray();
	 * 
	 * HttpHeaders headers = new HttpHeaders();
	 * headers.setContentType(MediaType.APPLICATION_PDF);
	 * headers.setContentDispositionFormData("attachment", "prescription_" + uhid +
	 * ".pdf");
	 * 
	 * return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK); }
	 */
	
	
	

	
	/*
	 * @GetMapping("/by-id-uhid") public
	 * ResponseEntity<ApiResponse<PatientPrescription>> getPrescription(
	 * 
	 * @RequestParam String uhid,
	 * 
	 * @RequestParam Integer id) {
	 * 
	 * // Optional<PatientPrescription> prescriptionOpt = //
	 * service.getByUhidAndPrescriptionId(uhid, id);
	 * 
	 * if (prescriptionOpt.isPresent()) { return ResponseEntity.ok(new
	 * ApiResponse<>(true, "Prescription found", prescriptionOpt.get())); } else {
	 * return ResponseEntity.status(HttpStatus.NOT_FOUND) .body(new
	 * ApiResponse<>(false, "Prescription not found", null)); } }
	 */
	

	
	public String toBase64DataUri(String imageName, String type) throws IOException, java.io.IOException {
	    ClassPathResource imgResource = new ClassPathResource("static/images/" + imageName);
	    try (InputStream inputStream = imgResource.getInputStream()) {
	        byte[] imageBytes = inputStream.readAllBytes();
	        String base64 = Base64.getEncoder().encodeToString(imageBytes);
	        return "data:image/" + type + ";base64," + base64;
	    } catch (IOException e) {
	        System.err.println("⚠️ Image not found in classpath: " + imageName);
	        return "";
	    }
	}

}
