package com.EhospitalApp.service;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.EhospitalApp.dto.AnalyzerReportProjection;
import com.EhospitalApp.dto.LabReportDTO;
import com.EhospitalApp.dto.LabReportMainDTO;
import com.EhospitalApp.dto.LabSampleHeaderDTO;
import com.EhospitalApp.dto.MicrobiologyReportView;
import com.EhospitalApp.dto.analyzerReportBean;
import com.EhospitalApp.dto.patientLabSampleCollection;
import com.EhospitalApp.lab.models.CoreLabResultDetailsVerify;
import com.EhospitalApp.lab.models.CoreLabResultVerify;
import com.EhospitalApp.lab.models.LabQualifiedSample;
import com.EhospitalApp.lab.models.LabReportDetails;
import com.EhospitalApp.lab.repo.CoreLabResultDetailsVerifyRepository;
import com.EhospitalApp.lab.repo.CoreLabResultVerifyRepository;
import com.EhospitalApp.lab.repo.LabObservationEntryMainRepository;
import com.EhospitalApp.lab.repo.LabQualifiedSampleRepository;
import com.EhospitalApp.lab.repo.LabReportDetailsRepository;
import com.EhospitalApp.models.LabObservationEntryMain;
import com.EhospitalApp.models.MasLabReportConfiguration;
import com.EhospitalApp.repo.LabObservationEntryEhospitalMainRepository;
import com.EhospitalApp.repo.LabReportMainRepository;
import com.EhospitalApp.repo.MasLabReportConfigurationRepository;
import com.EhospitalApp.repo.MicrobiologyRepository;
import com.EhospitalApp.util.LabSampleHeaderMapper;
import com.EhospitalApp.util.ReportPDFCreater;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import io.jsonwebtoken.io.IOException;
import jakarta.persistence.EntityNotFoundException;

@Service
public class LabReportService {

	@Autowired
	private LabObservationEntryMainRepository repository;

	@Autowired
	private LabObservationEntryEhospitalMainRepository ehospitalMainRepository;

	@Autowired
	private MasLabReportConfigurationRepository masLabReportConfigurationRepository;

	@Autowired
	private LabQualifiedSampleRepository lisRepository;

	@Autowired
	private CoreLabResultVerifyRepository coreLabRepository;

	@Autowired
	private LabReportDetailsRepository labReportDetailsRepository;

	@Autowired
	private CoreLabResultDetailsVerifyRepository coreLabResultDetailsVerifyRepository;

	@Autowired
	private LabReportMainRepository labReportMainRepository;

	private TemplateEngine templateEngine;

	@Autowired
	private PatientService patientService;

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	private LabNormalRangesIndicationsService labNormalRangesIndicationsService;

	@Autowired
	private MasSubtestService masSubtestService;

	@Autowired
	private ReportPDFCreater reportPDFCreater;

	@Autowired
	private MicrobiologyRepository microbiologyRepository;
	
	@Autowired
	private LabSampleHeaderMapper mapper;
	
	
	
	

	private final NamedParameterJdbcTemplate jdbc;

	// @Autowired
	// private EmployeeService employeeService;

	public LabReportService(TemplateEngine templateEngine, NamedParameterJdbcTemplate jdbc) {
		this.jdbc = jdbc;
		this.templateEngine = templateEngine;
	}

	public Optional<MasLabReportConfiguration> getConfig(int hospitalId, int labCentreId) {
		return masLabReportConfigurationRepository.findByHospitalIdAndLabCentreId(hospitalId, labCentreId);
	}

	public List<LabObservationEntryMain> getReportsByRegNo(String regNo) {
		return ehospitalMainRepository.findByRegNoOrderByReportYearDescReportIdDesc(regNo);
	}

	public List<AnalyzerReportProjection> getRecordDetailsForReport(BigDecimal sampleQualitySlno,
			int sampleQualitySlYear, int hospitalId) {
		return repository.getRecordDetailsForReport(sampleQualitySlno, sampleQualitySlYear, hospitalId);
	}

	public List<LabReportDTO> fetchSampleDetailsByRegNoAndHospitalId(String regNo, int hospitalId) {
		List<LabReportDTO> result = new ArrayList<>();

		List<LabObservationEntryMain> mainEntries = ehospitalMainRepository
				.findByRegNoOrderByReportYearDescReportIdDesc(regNo);
		for (LabObservationEntryMain entry : mainEntries) {
			result.add(LabReportDTO.fromMainEntry(entry));
		}

		/*
		 * List<LabQualifiedSample> lisEntries =
		 * lisRepository.findByRegNoAndHospitalIdAndIsVerified(regNo, hospitalId, 1);
		 * for (LabQualifiedSample entry : lisEntries) {
		 * result.add(LabReportDTO.fromQualifiedSample(entry)); }
		 */

		// Fetch from CoreLabResultVerify (CoreLab)
		List<CoreLabResultVerify> coreLabEntries = coreLabRepository.findByUhidAndHospitalId(regNo, hospitalId);
		for (CoreLabResultVerify entry : coreLabEntries) {

			// fetching core lab result verify detail
			List<CoreLabResultDetailsVerify> coreLabResutlDetail = coreLabResultDetailsVerifyRepository
					.findByIdUhidAndIdSampleQualitySlnoAndIdSampleQualitySlYear(entry.getUhid(),
							entry.getSampleQualitySlno(), entry.getSampleQualitySlYear());

			result.add(LabReportDTO.fromCoreLab(entry, coreLabResutlDetail));
		}

		return result;
	}

	public List<LabReportDTO> fetchSampleDetailsByRegNoAndHospitalIdTesting(String regNo, int hospitalId) {
		List<LabReportDTO> result = new ArrayList<>();

		List<LabObservationEntryMain> mainEntries = ehospitalMainRepository
				.findByRegNoOrderByReportYearDescReportIdDesc(regNo);
		for (LabObservationEntryMain entry : mainEntries) {
			result.add(LabReportDTO.fromMainEntry(entry));
		}

		
		List<LabQualifiedSample> lisEntries = lisRepository.findByRegNoAndHospitalIdAndIsVerified(regNo, hospitalId, 1);
		for (LabQualifiedSample entry : lisEntries) {
			result.add(LabReportDTO.fromQualifiedSample(entry));
		}
		 

		// Fetch from CoreLabResultVerify (CoreLab)
		List<CoreLabResultVerify> coreLabEntries = coreLabRepository.findByUhidAndHospitalId(regNo, hospitalId);
		for (CoreLabResultVerify entry : coreLabEntries) {

			// fetching core lab result verify detail
			List<CoreLabResultDetailsVerify> coreLabResutlDetail = coreLabResultDetailsVerifyRepository
					.findByIdUhidAndIdSampleQualitySlnoAndIdSampleQualitySlYear(entry.getUhid(),
							entry.getSampleQualitySlno(), entry.getSampleQualitySlYear());

			result.add(LabReportDTO.fromCoreLab(entry, coreLabResutlDetail));
		}

		return result;
	}

	public byte[] generateLabReportPdf(BigDecimal sampleQualitySlno, Integer sampleQualitySlYear, Integer hospitalId,
			Integer labCenterId) throws Exception {

		String tmpTemplateCapStr = "", observationStrStart = "", manualStr = "", tmpVerifyCommentStr = "",
				result_unit = "", resultTmp = "", result_indicator = "", overAllCommentStr = "", strLevel1DoctStr = "";
		MasLabReportConfiguration config = this.getConfig(hospitalId, labCenterId).orElse(null);
		int countColspan = 2;

		Map<String, Object> model = new HashMap<>();

		if (config != null) {

			List<String> header1Lines = safeSplit(config.getHeader1());
			List<String> header2Lines = safeSplit(config.getHeader2());
			List<String> header3Lines = safeSplit(config.getHeader3());

			model.put("header1Lines", header1Lines);
			model.put("header2Lines", header2Lines);
			model.put("header3Lines", header3Lines);
			model.put("logoScr1", toBase64DataUri("src/main/resources/static" + config.getLogoSrc(), "jpg"));
			model.put("leftFooter", config.getLeftFooter());
			model.put("middleFooter", config.getMiddleFooter());
			model.put("rightFooter", config.getRightFooter());
			model.put("bottomInfo1", config.getBottomInfo1());
			model.put("bottomInfo2", config.getBottomInfo2());
			model.put("bottomInfo3", config.getBottomInfo3());
			model.put("logoScr", toBase64DataUri("src/main/resources/static" + config.getLogoSrc(), "jpg"));
			model.put("watermarkLogo",
					toBase64DataUri("src/main/resources/static/images/aiims_watermark_15%.png", "png"));

		}

		List<patientLabSampleCollection> observationReports = this.getObservationReports(sampleQualitySlno,
				sampleQualitySlYear, hospitalId);

		if (!observationReports.isEmpty()) {
			patientLabSampleCollection firstReport = observationReports.get(0);

			model.put("uhid", firstReport.getReg_no() != null ? firstReport.getReg_no().toString() : "123456");
			model.put("regDate",
					firstReport.getPreg_date() != null ? firstReport.getPreg_date().toString() : "2025-05-29");
			model.put("patName",
					firstReport.getPatient_name() != null ? firstReport.getPatient_name().toString() : "John Doe");
			model.put("patAge", firstReport.getP_age() != null ? firstReport.getP_age().toString() : "");
			model.put("patSex", firstReport.getSex() != null ? firstReport.getSex().toString() : "");
			model.put("wardName", firstReport.getWard_name() != null ? firstReport.getWard_name().toString() : "");
			model.put("bedNo", firstReport.getBed_no() != null ? firstReport.getBed_no().toString() : "");
			model.put("collectionDate", firstReport.getCollection_date_time());
			model.put("deptName", firstReport.getDept_name());
			model.put("txtUnitInc", firstReport.getUnit_incharge());
			model.put("txtUnit", firstReport.getUnit_name());
			model.put("labName", firstReport.getLab_name());
			model.put("labCentreName", firstReport.getLab_sub_centre());
			model.put("labReferenceNo", firstReport.getLab_reference_no());
			model.put("rDoc", firstReport.getOrdering_doct_name());
			model.put("sampleReceiveTime", firstReport.getSampleReceivedDate());
			model.put("sampleDetailsStr", new StringBuilder(firstReport.getDaily_sampleno_str()).append(" (")
					.append(firstReport.getSample_type_desc()).append(")").toString());
			model.put("verificationTime", firstReport.getReport_done_date());

			StringBuilder html = new StringBuilder();

			// checking condition for microbiology
			String ismicrobiology = firstReport.getIsmicrobiology();

			if (ismicrobiology != null && ismicrobiology.trim().equalsIgnoreCase("Y")) {
				html.append("<tr height=\"35\">").append(
						"<td width=\"30%\" style=\"border-top:1px solid #000000;border-bottom:1px solid #000000;\"><strong>Test Name(Methodology) </strong></td>")
						.append("<td width=\"20%\" style=\"border-top:1px solid #000000;border-bottom:1px solid #000000;\"><strong>Result</strong></td>")
						.append("<td width=\"20%\" style=\"border-top:1px solid #000000;border-bottom:1px solid #000000;\"><strong>UOM </strong></td>")
						.append("<td width=\"25%\" style=\"border-top:1px solid #000000;border-bottom:1px solid #000000;\"><strong>Biological Reference</strong></td>")
						// .append("<td width=\"10%\" colspan=\"").append(countColspan).append("\"
						// style=\"border-top:1px solid #000000;border-bottom:1px solid
						// #000000;\"><strong>Verification Comment(s) </strong></td>")
						.append("</tr>");

				// Add the dynamic rows

				manualStr += "<tr><td height=\"25\" align=\"left\">" + firstReport.getTest_name() + " - "
						+ firstReport.getSub_test_name() + "</td></tr>";

				// result
				manualStr += "<td style=\"\" align=\"left\" >" + firstReport.getTestResult() + "</td>";

				// test normal range
				// String txtnormalRange=firstReport.getLab_reference_no();

				// List<LabNormalRangeProjection> labNormalRanges =
				// labNormalRangesIndicationsService.getLabNormalRanges(firstReport.getTest_id(),
				// firstReport.getSub_test_id(), 4, firstReport.getPsex_id(), false);

				// manualStr += "<td style=\"\" align=\"left\" >" + txtnormalRange + "</td>";

				html.append(manualStr).append(overAllCommentStr).append(strLevel1DoctStr);
			}

			model.put("labResultStr", html.toString());

			// finding Dept / IRCH No:
			model.put("fdeptNo", patientService.getDeptNoFromUHID(firstReport.getReg_no(), hospitalId));
			// model.put("authorisedSignatory", employeeService.showDoctorSignature(5788,
			// hospitalId));

		} else {
			// Handle empty case
			model.put("error", "No test results found");
		}

		Context context = new Context();
		context.setVariables(model);
		String htmlContent = templateEngine.process("report-template.html", context);

		ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
		PdfRendererBuilder builder = new PdfRendererBuilder();

		// Set HTML content
		builder.withHtmlContent(htmlContent, null);

		// Primary font for Devanagari (Hindi)
		builder.useFont(() -> getClass().getResourceAsStream("/fonts/NotoSansDevanagari-Regular.ttf"),
				"NotoSansDevanagari");

		// Fallback fonts
		builder.useFont(() -> getClass().getResourceAsStream("/fonts/Arial-Unicode-MS.ttf"), "Arial Unicode MS");
		builder.useFont(() -> getClass().getResourceAsStream("/fonts/mangal.ttf"), "Mangal");

		// Other settings
		builder.usePdfUaAccessbility(true);
		builder.toStream(outputStream);
		builder.run();

		return outputStream.toByteArray();
	}

	public String toBase64DataUri(String filePath, String type) throws IOException, java.io.IOException {
		if (filePath == null || filePath.isBlank())
			return "";
		byte[] imageBytes = Files.readAllBytes(Paths.get(filePath));
		String base64 = Base64.getEncoder().encodeToString(imageBytes);
		return "data:image/" + type + ";base64," + base64;
	}

	private String ensureUtf8(String input) {
		if (input == null) {
			return "";
		}
		try {
			// If the string is already properly encoded, this won't hurt it
			return new String(input.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
		} catch (Exception e) {
			return input; // fallback to original if conversion fails
		}
	}

	// ********************************************************************************************************************

	public String getLabPDFBase64FromLIS(Long reportId, Integer reportYear, String uhid, Integer hospitalId) {

		Optional<LabReportDetails> optional = labReportDetailsRepository
				.findByIdReportIdAndIdReportYearAndIdUhidAndIdHospitalId(reportId, reportYear, uhid, hospitalId);

		if (optional.isPresent()) {
			return optional.get().getReportStr();
		} else {
			return null;
		}
	}

	// **********************************************************************************************************************

	public List<patientLabSampleCollection> getObservationReports(BigDecimal reportId, int reportYear, int hospitalId) {
		List<Object[]> rawResults = ehospitalMainRepository.fetchObservationDetails(reportId, reportYear, hospitalId);
		return this.mapObservationDetailsToDto(rawResults);
	}

	// fetching data from Lis database to showing report
	public List<analyzerReportBean> getReportDetailsLis(BigDecimal sampleQualitySlno, int sampleQualitySlYear,
			int hospitalId) {
		List<AnalyzerReportProjection> projections = labReportDetailsRepository
				.getAnalyzerReportDetails(sampleQualitySlno, sampleQualitySlYear, hospitalId);

		return projections.stream().map(proj -> {
			analyzerReportBean dto = new analyzerReportBean();
			dto.setUhid(proj.getUhid());
			dto.setPatient_name(proj.getPatientName());
			dto.setP_sex(proj.getP_sex());
			dto.setP_age(proj.getP_age());
			dto.setSample_no(proj.getSample_no());
			dto.setSpacimen(proj.getSpacimen());
			dto.setVerified_time(proj.getVerified_time());
			dto.setLab_centre_name(proj.getLab_centre_name());
			dto.setWard_name(proj.getWard_name());
			dto.setLab_reference_no(proj.getLab_reference_no());
			dto.setObservation(proj.getObservation());
			dto.setResult_val(proj.getResult_val());
			dto.setResult_unit(proj.getResult_unit());
			dto.setResult_method(proj.getResult_method());
			dto.setNormal_range(proj.getNormal_range());
			dto.setComment(proj.getComment());
			dto.setOverall_comment(proj.getOverall_comment());
			dto.setTest_id(proj.getTest_id());
			dto.setSub_test_id(proj.getSub_test_id());
			dto.setIs_edit(proj.getIs_edit());
			dto.setLast_edited_by_name(proj.getLast_edited_by_name());
			dto.setVerified_by_name(proj.getVerified_by_name());
			dto.setLab_centre_id(proj.getLab_centre_id());
			dto.setReg_date(proj.getReg_date());
			dto.setDept_name(proj.getDept_name());
			dto.setUnit_name(proj.getUnit_name());
			dto.setUnit_incharge(proj.getUnit_incharge());
			dto.setSample_collection_datetime(proj.getSample_collection_datetime());
			dto.setSample_receive_date_time(proj.getSample_receive_date_time());
			dto.setLabName(proj.getLabName());
			dto.setRecomanded_doct(proj.getRecomanded_doct());
			dto.setPkg_name(proj.getPkg_name());
			dto.setDisplay_normal_range(proj.getDisplay_normal_range());
			dto.setPkg_test_id(proj.getPkg_test_id() != null ? proj.getPkg_test_id() : 0);
			dto.setPkg_sub_test_id(proj.getPkg_sub_test_id() != null ? proj.getPkg_sub_test_id() : 0);

			return dto;
		}).collect(Collectors.toList());
	}

	public List<patientLabSampleCollection> mapObservationDetailsToDto(List<Object[]> results) {
		List<patientLabSampleCollection> dtos = new ArrayList<>();

		for (Object[] row : results) {
			patientLabSampleCollection dto = new patientLabSampleCollection();
			int index = 0;

			try {
				// Map all fields according to the SQL query column order
				dto.setSlno(getBigDecimalValue(row[index++]));
				dto.setSl_year(getIntValue(row[index++]));

				// Patient information
				dto.setReg_no(toString(row[index++]));
				dto.setPatient_name(toString(row[index++]));
				dto.setP_age(toString(row[index++]));
				dto.setPsex_id(getIntValue(row[index++]));
				dto.setSex(toString(row[index++]));
				dto.setPatient_id(getBigDecimalValue(row[index++]));

				// Template information
				dto.setTemplateused(toString(row[index++]));
				dto.setIsdescriptive(toString(row[index++]));
				dto.setTemplate_sl_no(getIntValue(row[index++]));
				index++; // Skip template_caption
				dto.setTestResult(toString(row[index++])); // descriptive_contents

				// Test results
				dto.setTestResult(toString(row[index++]));
				dto.setTestResultUnit(toString(row[index++]));
				dto.setSubtest_normal_lower_range(getFloatValue(row[index++]));
				dto.setSubtest_normal_upper_range(getFloatValue(row[index++]));

				// Sample information
				dto.setDaily_sampleno(getIntValue(row[index++]));
				dto.setDaily_sampleno_str(toString(row[index++]));
				dto.setSample_no(getBigDecimalValue(row[index++]));
				dto.setSample_year(getIntValue(row[index++]));
				dto.setSample_type_desc(toString(row[index++]));

				// Department/Unit info
				dto.setUnit_name(toString(row[index++]));
				dto.setUnit_incharge(toString(row[index++]));
				dto.setDept_name(toString(row[index++]));

				// Dates
				dto.setPreg_date(toString(row[index++]));
				dto.setP_Address(toString(row[index++]));
				dto.setLab_name(toString(row[index++]));
				dto.setCollection_date_time(toString(row[index++]));
				index++; // Skip sampleDate

				// Test info
				dto.setTest_id(getIntValue(row[index++]));
				dto.setSub_test_id(getIntValue(row[index++]));
				dto.setTest_name(toString(row[index++]));
				dto.setSub_test_name(toString(row[index++]));
				dto.setTest_description(toString(row[index++]));
				dto.setIsmicrobiology(toString(row[index++]));
				dto.setReportentrydate(toString(row[index++]));
				index++; // Skip ent_date

				// Verification info
				dto.setOrdering_doct_name(toString(row[index++]));
				index++; // Skip requi_date
				dto.setReport_done_date(toString(row[index++]));
				dto.setLab_reference_no(toString(row[index++]));
				dto.setStrDetails(toString(row[index++]));

				// Lab center info
				dto.setLab_sub_centre(toString(row[index++]));
				dto.setLab_centre_id(getIntValue(row[index++]));
				dto.setSampleReceivedDate(toString(row[index++]));
				dto.setColl_centre_name(toString(row[index++]));
				dto.setSample_comment(toString(row[index++]));
				dto.setDisplay_col_name_micro_bio_type2(toString(row[index++]));
				dto.setDisplay_antibiotics_name_micro_bio_type2(toString(row[index++]));

				// Skip verifiedBy, verifiedByUser, entryBy
				index += 3;

				// Skip doctor comments
				index += 5;

				// Ward info
				dto.setWard_name(toString(row[index++]));
				dto.setVerify_date_time(toString(row[index++]));
				dto.setProcess_step_id(getIntValue(row[index++]));

				// IPD info
				dto.setIpd_admission_id(toString(row[index++]));

				dto.setVerify_yn(toString(row[index++]));
				dto.setBed_no(toString(row[index++]));
				dto.setRequi_comments(toString(row[index++]));

				// Skip verify_doctor, verifyby, verify_doctor_emp_id
				index += 3;

				dto.setReference_range_to_display(toString(row[index++]));
				dto.setStatus_details(toString(row[index++]));

				// Additional fields
				index++; // Skip obs_indicator
				dto.setLab_id(getIntValue(row[index++]));
				index += 2; // Skip review_require, review_done
				dto.setSrf_id(toString(row[index++]));
				dto.setRevision_id(getIntValue(row[index]));

			} catch (Exception e) {
				// Log the error and continue with the next row

				continue;
			}

			dtos.add(dto);
		}

		return dtos;
	}

	// Helper methods
	private String toString(Object obj) {
		return obj != null ? obj.toString() : null;
	}

	private int getIntValue(Object obj) {
		if (obj == null)
			return 0;
		if (obj instanceof Number)
			return ((Number) obj).intValue();
		try {
			return Integer.parseInt(obj.toString());
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	private float getFloatValue(Object obj) {
		if (obj == null)
			return 0;
		if (obj instanceof Number)
			return ((Number) obj).floatValue();
		try {
			return Float.parseFloat(obj.toString());
		} catch (NumberFormatException e) {
			return 0;
		}
	}

	private BigDecimal getBigDecimalValue(Object value) {
		if (value == null)
			return null;
		if (value instanceof BigDecimal) {
			return (BigDecimal) value;
		}
		try {
			return new BigDecimal(value.toString());
		} catch (NumberFormatException e) {
			return null;
		}
	}

	public List<LabReportMainDTO> getLabReports(String regNo) {

		List<Object[]> rows = labReportMainRepository.getTop50Reports(regNo, 4);

		List<LabReportMainDTO> result = new ArrayList<>();

		for (Object[] r : rows) {

			LabReportMainDTO dto = new LabReportMainDTO();

			dto.setUhid((String) r[0]);
			dto.setDailySampleNoStr((String) r[1]);
			dto.setSampleNo((BigDecimal) r[2]);
			dto.setSampleYear((Integer) r[3]);
			dto.setReportId((BigDecimal) r[4]);
			dto.setReportYear((Integer) r[5]);
			dto.setLabId((Integer) r[6]);
			dto.setSubCentreId((Integer) r[7]);
			dto.setReportStr((String) r[8]);
			dto.setIsAnnalizer((Integer) r[9]);
			dto.setHospitalId((Integer) r[10]);
			dto.setSampleCollectionDate((String) r[11]);
			dto.setLabName((String) r[12]);
			dto.setLabReportData((String) r[13]);
			dto.setPdfReportDone((Integer) r[14]);
			dto.setVerifyTime(r[15] != null ? r[15].toString() : null);
			dto.setMobileNo((String) r[16]);
			dto.setEntryTime(r[17] != null ? r[17].toString() : null);

			result.add(dto);
		}

		return result;

	}

	

	public byte[] uploadLabManualReportPDF(String report_id, int reportYear, int hospitalId, String uhid,
			String dailySampleNoStr) throws FileNotFoundException, java.io.IOException {

		List<MicrobiologyReportView> reportDataMicorbiology = this.getReportDataMicorbiology(
				new BigDecimal(report_id.trim()), reportYear, uhid, dailySampleNoStr, hospitalId);

		Map<String, Object> lab_data_complete = new HashMap<>();

		Map<String, Object> lab_data = new HashMap<>();

		MicrobiologyReportView dto = reportDataMicorbiology.get(0);

		Map<String, Object> objClinicalDetails = new HashMap<>();

		objClinicalDetails.put("sample_no", dto.getSampleNo());
		objClinicalDetails.put("sample_year", dto.getSampleYear());
		objClinicalDetails.put("reg_no", dto.getRegNo());
		objClinicalDetails.put("patient_name", dto.getPname());
		objClinicalDetails.put("age", dto.getAge());
		objClinicalDetails.put("mobile_no", dto.getContactDetails());
		objClinicalDetails.put("daily_sampleno_str", dto.getDailySampleNoStr());
		objClinicalDetails.put("sample_type_desc", dto.getSampleTypeDesc());
		objClinicalDetails.put("unit", dto.getUnitName());
		objClinicalDetails.put("collection_date", dto.getSampleCollectionDateTime());
		objClinicalDetails.put("reportdate", dto.getVerifyDateTime());
		objClinicalDetails.put("hospital_id", 4);
		objClinicalDetails.put("hospital_name", dto.getHospitalName());
		objClinicalDetails.put("address1", dto.getHospitalAddress1());
		objClinicalDetails.put("address2", dto.getHospitalAddress2());
		objClinicalDetails.put("pin", dto.getHospitalPin());
		objClinicalDetails.put("ward_name", dto.getWardName());
		objClinicalDetails.put("reg_date", dto.getPregDate());
		objClinicalDetails.put("dept_name", dto.getDepartment());
		objClinicalDetails.put("unit_incharge", dto.getUnitIncharge());
		objClinicalDetails.put("sample_received_time", dto.getSampleReceivedTime());
		objClinicalDetails.put("psex", dto.getPsex());
		objClinicalDetails.put("labName", dto.getLabName());
		objClinicalDetails.put("lab_id", dto.getLabId());
		objClinicalDetails.put("psex_id", dto.getPsexId());
		objClinicalDetails.put("patient_id", dto.getPatientId());
		objClinicalDetails.put("daily_sampleno", dto.getDailySampleNoStr());
		objClinicalDetails.put("sampleDate", dto.getSampleDate());
		objClinicalDetails.put("lab_sub_centre", dto.getLabSubCentre());
		objClinicalDetails.put("collection_center", dto.getCollectionCenter());
		objClinicalDetails.put("ipd_admission_id", dto.getIpdAdmissionId());
		objClinicalDetails.put("lab_reference_no", dto.getLabReferenceNo());
		objClinicalDetails.put("p_visit_no", dto.getPVisitNo());
		objClinicalDetails.put("verifiedByName", dto.getVerifiedBy());
		objClinicalDetails.put("sample_type_id", dto.getSampleTypeId());
		objClinicalDetails.put("mrd_no", dto.getMrdNo());
		objClinicalDetails.put("p_file_position", dto.getPFilePosition());
		objClinicalDetails.put("srf_id", "");
		objClinicalDetails.put("lab_report_slno", dto.getSlNo());
		objClinicalDetails.put("report_id", report_id);
		objClinicalDetails.put("reportYear", reportYear);

		safePut(lab_data, "order_by_name", dto.getOrderByName());
		safePut(lab_data, "requi_date", dto.getRequiDate());
		safePut(lab_data, "entrydate", dto.getEntryDate());
		safePut(lab_data, "test_name", dto.getTestName());
		safePut(lab_data, "sub_test_name", dto.getSubTestName());
		safePut(lab_data, "verification_comment", dto.getVerificationComment());
		safePut(lab_data, "package_test_id", dto.getPackageTestId());
		safePut(lab_data, "package_sub_test_id", dto.getPackageSubTestId());
		safePut(lab_data, "slno", dto.getSlNo());
		safePut(lab_data, "sl_year", dto.getSlYear());
		safePut(lab_data, "test_id", dto.getTestId());
		safePut(lab_data, "p_file_position", dto.getPFilePosition());
		safePut(lab_data, "entryBy", dto.getEnteredBy());
		safePut(lab_data, "level1_doct_id", dto.getLevel1DoctId());
		safePut(lab_data, "level1_doct_comment", dto.getLevel1DoctComment());
		safePut(lab_data, "level2_doct_comment", dto.getLevel2DoctComment());
		safePut(lab_data, "level2_doct_id", dto.getLevel2DoctId());
		safePut(lab_data, "remarks", "");
		safePut(lab_data, "final_verify_date_time", dto.getFinalVerifyDateTime());
		safePut(lab_data, "process_step_id", dto.getProcessStepId());
		safePut(lab_data, "verify_yn", dto.getVerifyYn());
		safePut(lab_data, "bed_no", dto.getBedNo());
		safePut(lab_data, "requi_comments", dto.getRequiComments());
		safePut(lab_data, "verify_doctor", dto.getVerifyDoctor());
		safePut(lab_data, "verifyby", dto.getVerifiedBy());
		safePut(lab_data, "verify_doctor_emp_id", dto.getVerifyDoctorEmpId());
		safePut(lab_data, "obs_indicator", dto.getObsIndicator());
		safePut(lab_data, "template_used", dto.getTemplateUsed());
		safePut(lab_data, "display_col_name_micro_bio_type2", dto.getDisplayColNameMicroBioType2());
		safePut(lab_data, "display_antibiotics_name_micro_bio_type2", dto.getDisplayAntibioticsNameMicroBioType2());
		safePut(lab_data, "requi_id", dto.getRequiId());
		safePut(lab_data, "requi_year", dto.getRequiYear());
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
		OffsetDateTime examDate = dto.getExaminationDate();
		safePut(lab_data, "examinationdate", examDate != null ? examDate.format(formatter) : null);

		safePut(lab_data, "specimen_site", dto.getSpecimenSite());
		safePut(lab_data, "loinc_code", dto.getLoincCode());

		// fetching lab report headers
		MasLabReportConfiguration config =
		        this.getConfig(4, dto.getLabCentreId()).orElse(null);

		List<String> header1Lines = Collections.emptyList();
		List<String> header2Lines = Collections.emptyList();
		List<String> header3Lines = Collections.emptyList();

		if (config != null) {
		    header1Lines = safeSplit(config.getHeader1());
		    header2Lines = safeSplit(config.getHeader2());
		    header3Lines = safeSplit(config.getHeader3());
		}

		lab_data.put("header1Line1", header1Lines.size() > 0 ? header1Lines.get(0) : "प्रयोगशाला कायचिकित्सा विभाग");
		lab_data.put("header1Line2", header1Lines.size() > 1 ? header1Lines.get(1) : "DEPARTMENT OF LABORATORY MEDICINE");
		lab_data.put("header2Line1", header2Lines.size() > 0 ? header2Lines.get(0) : "नैदानिक सूक्ष्म जीव विज्ञान");
		lab_data.put("header2Line2", header2Lines.size() > 1 ? header2Lines.get(1) : "Clinical Microbiology & Molecular Medicine");
		lab_data.put("header3Line1", header3Lines.size() > 0 ? header3Lines.get(0) : "अखिल भारतीय आयुर्विज्ञान संस्थान, अंसारी नगर, नई दिल्ली-110029");
		lab_data.put("header3Line2", header3Lines.size() > 1 ? header3Lines.get(1) : "All India Institute of Medical Sciences, Ansari Nagar, New Delhi-110029");


		if (dto.getTemplateUsed() != null && dto.getTemplateUsed().trim().equalsIgnoreCase("Y")
				&& dto.getTemplateSlNo() > 0) {
			lab_data.put("template_sl_no", dto.getTemplateSlNo());
			lab_data.put("template_caption", dto.getTemplateCaption());
			lab_data.put("is_descriptive_template", dto.getIsDescriptiveTemplate());
			lab_data.put("ismicrobiology", dto.getIsMicrobiology());
			if ("Y".equalsIgnoreCase(dto.getIsDescriptiveTemplate())) {
				lab_data.put("descriptive_contents", dto.getDescriptiveContents());
			} else {
				lab_data.put("obsReportTemplateBased", this.getObservationReportTemplatedBased(dto.getSlNo(),
						dto.getSlYear(), dto.getTemplateSlNo(), dto.getPsexId()));
			}

			lab_data.put("is_numeric", 0);

		} else {
			// NON TEMPLATE — normal result fields
			lab_data.put("subtest_result", dto.getSubtestResult());

			if (this.isNumeric(dto.getSubtestResult())) {
				lab_data.put("is_numeric", 1);
			} else {
				lab_data.put("is_numeric", 0);
			}

			lab_data.put("subtest_result_unit", dto.getSubtestResultUnit());
			lab_data.put("normal_lower_range", dto.getNormalLowerRange());
			lab_data.put("normal_upper_range", dto.getNormalUpperRange());
		}

		lab_data.put("is_nabl", false);
		lab_data_complete.put("ClinicalDetails", objClinicalDetails);
		lab_data_complete.put("Details", lab_data);

		byte[] pdfBytes = reportPDFCreater.genarateLabReportpdfModified(lab_data_complete);

		return pdfBytes;

	}

	private void safePut(Map<String, Object> map, String key, Object value) {
		map.put(key, value != null ? value : "");
	}

	private List<JSONObject> getObservationReportTemplatedBased(Integer slNo, Integer slYear, Integer templateSlNo,
			Integer psexId) {

		StringBuilder query = new StringBuilder();

		query.append(" SELECT display_orderno, header_grp_caption, is_header_grp_caption, header_grp_no, ");
		query.append(" observation_caption, observation_caption_no, observation_result, unit, ");
		query.append(" normal_lower_range, normal_upper_range, suspectiblity_pattern1, suspectiblity_pattern2, ");
		query.append(" zoneof_inhabitance1, zoneof_inhabitance2, loinc_code, normal_lower_range_micro_bio, ");
		query.append(" normal_upperr_range_micro_bio, is_display ");
		query.append(" FROM lab_observation_entry_sub ");
		query.append(" WHERE obs_main_slno=:slNo AND obs_main_sl_year=:slYear AND hospital_id=:hospitalId ");
		query.append(" ORDER BY header_grp_no, observation_caption_no ASC ");

		MapSqlParameterSource params = new MapSqlParameterSource().addValue("slNo", slNo).addValue("slYear", slYear)
				.addValue("hospitalId", 4);

		try {
			List<Map<String, Object>> rows = jdbc.queryForList(query.toString(), params);

			List<JSONObject> resultList = new ArrayList<>();

			for (Map<String, Object> row : rows) {
				JSONObject obj = new JSONObject();

				obj.put("display_orderno", row.get("display_orderno"));
				obj.put("header_grp_caption", row.get("header_grp_caption"));
				obj.put("is_header_grp_caption", row.get("is_header_grp_caption"));
				obj.put("header_grp_no", row.get("header_grp_no"));
				obj.put("observation_caption", row.get("observation_caption"));
				obj.put("observation_caption_no", row.get("observation_caption_no"));
				obj.put("observation_result", row.get("observation_result"));
				obj.put("unit", row.get("unit"));
				obj.put("normal_lower_range", row.get("normal_lower_range"));
				obj.put("normal_upper_range", row.get("normal_upper_range"));
				obj.put("suspectiblity_pattern1", row.get("suspectiblity_pattern1"));
				obj.put("suspectiblity_pattern2", row.get("suspectiblity_pattern2"));
				obj.put("zoneof_inhabitance1", row.get("zoneof_inhabitance1"));
				obj.put("zoneof_inhabitance2", row.get("zoneof_inhabitance2"));
				obj.put("loinc_code", row.get("loinc_code"));
				obj.put("normal_lower_range_micro_bio", row.get("normal_lower_range_micro_bio"));
				obj.put("normal_upperr_range_micro_bio", row.get("normal_upperr_range_micro_bio"));
				obj.put("is_display", row.get("is_display"));

				int header_grp_no = (int) row.get("header_grp_no");
				int observation_caption_no = (int) row.get("observation_caption_no");

				List<JSONObject> labNomalRangesOnlyForObsReport = this.getLabNomalRangesOnlyForObsReport(templateSlNo,
						header_grp_no, observation_caption_no, psexId);

				obj.put("labNormalRangeIndication", labNomalRangesOnlyForObsReport);
				resultList.add(obj);
			}

			return resultList;

		} catch (Exception ex) {
			ex.printStackTrace();
			return Collections.emptyList();
		}
	}

	private List<JSONObject> getLabNomalRangesOnlyForObsReport(Integer templateSlNo, Integer header_grp_no,
			Integer observation_caption_no, Integer psexId) {

		StringBuilder query = new StringBuilder();

		query.append(" SELECT template_sl_no, header_grp_no, observation_caption_no, display_order, sl_no, ");
		query.append(" normal_lower_range, normal_upper_range, unit_id, unit, age_dependent_yn, age_low, ");
		query.append(" age_low_unit, age_up, age_up_unit, sex_dependent_yn, sex, other_constrain_yn, ");
		query.append(" other_constrain, spcl_remark, normal_range_flg, other_constrain_text, other_comment ");
		query.append(" FROM mas_lab_nomal_range_idications ");
		query.append(" WHERE template_sl_no = :templateSlNo ");
		query.append("   AND header_grp_no = :headerGrpNo ");
		query.append("   AND observation_caption_no = :obsCaptionNo ");
		query.append("   AND hospital_id = :hospitalId ");
		query.append("   AND (sex = -1 OR sex = :sex) ");
		query.append(" ORDER BY display_order ASC ");

		MapSqlParameterSource params = new MapSqlParameterSource().addValue("templateSlNo", templateSlNo)
				.addValue("headerGrpNo", header_grp_no).addValue("obsCaptionNo", observation_caption_no)
				.addValue("hospitalId", 4).addValue("sex", psexId);

		List<Map<String, Object>> list = jdbc.queryForList(query.toString(), params);

		List<JSONObject> resultList = new ArrayList<>();

		for (Map<String, Object> row : list) {

			JSONObject obj = new JSONObject();

			// Safe string getter
			String unit = n(row.get("unit"));
			String age_dependent_yn = n(row.get("age_dependent_yn"));
			String age_low_unit = n(row.get("age_low_unit"));
			String age_up_unit = n(row.get("age_up_unit"));
			String sex_dependent_yn = n(row.get("sex_dependent_yn"));
			String other_constrain_yn = n(row.get("other_constrain_yn"));
			String other_constrain = n(row.get("other_constrain"));
			String spcl_remark = n(row.get("spcl_remark"));
			String normal_range_flg = n(row.get("normal_range_flg"));
			String other_constrain_text = n(row.get("other_constrain_text"));
			String other_comment = n(row.get("other_comment"));
			String normal_lower_range = n(row.get("normal_lower_range"), "0");
			String normal_upper_range = n(row.get("normal_upper_range"), "0");
			String age_low = n(row.get("age_low"));
			String age_up = n(row.get("age_up"));
			String gender = n(row.get("sex"));
			String display_order = n(row.get("display_order"));

			BigDecimal sl_no = row.get("sl_no") == null ? BigDecimal.ZERO : new BigDecimal(row.get("sl_no").toString());

			obj.put("unit", unit);
			obj.put("age_dependent_yn", age_dependent_yn);
			obj.put("age_low_unit", age_low_unit);
			obj.put("age_up_unit", age_up_unit);
			obj.put("sex_dependent_yn", sex_dependent_yn);
			obj.put("other_constrain_yn", other_constrain_yn);
			obj.put("other_constrain", other_constrain);
			obj.put("spcl_remark", spcl_remark);
			obj.put("normal_range_flg", normal_range_flg);
			obj.put("other_constrain_text", other_constrain_text);
			obj.put("other_comment", other_comment);
			obj.put("sl_no", sl_no);
			obj.put("normal_lower_range", normal_lower_range);
			obj.put("normal_upper_range", normal_upper_range);
			obj.put("tmp_template_sl_no", templateSlNo);
			obj.put("tmp_header_grp_no", header_grp_no);
			obj.put("tmp_observation_caption_no", observation_caption_no);
			obj.put("display_order", display_order);
			obj.put("unit_id", row.get("unit_id"));
			obj.put("age_low", age_low);
			obj.put("age_up", age_up);
			obj.put("sex", gender);

			resultList.add(obj);
		}

		return resultList;

	}

	private String n(Object val) {
		return val == null ? "" : val.toString().trim();
	}

	private String n(Object val, String defaultValue) {
		return val == null ? defaultValue : val.toString().trim();
	}

	public boolean isNumeric(String str) {
		try {
			Double.parseDouble(str);
			return true;
		} catch (NumberFormatException var3) {
			return false;
		}
	}

	public List<MicrobiologyReportView> getReportDataMicorbiology(BigDecimal reportId, Integer reportYear, String regNo,
			String dailySampleNoStr, Integer hospitalId) {

		return microbiologyRepository.getMicrobiologyReport(reportId, reportYear, regNo, dailySampleNoStr, hospitalId);

	}

	public List<String> safeSplit(String input) {
		if (input == null || input.isEmpty()) {
			return new ArrayList<>();
		}

		// Clean the input - remove square brackets
		input = input.replace("[", "").replace("]", "").trim();

		if (input.isEmpty()) {
			return new ArrayList<>();
		}

		// Try splitting by '^' first (your original format)
		String[] parts;
		if (input.contains("^")) {
			parts = input.split("\\^");
		} else if (input.contains(",")) {
			// Try splitting by ',' second (new format)
			parts = input.split(",");
		} else {
			// No delimiter found, return the whole string as single element
			parts = new String[] { input };
		}

		// Process each part: trim, filter out empty strings
		return Arrays.stream(parts).map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toList());
	}

	public byte[] uploadLISReportPDF(String reportId, Integer reportYear, Integer hospitalId, String uhid,
			String dailySampleNoStr) {
		
		//getting sample header and basic detail of patient
		LabSampleHeaderDTO patientDetail = lisRepository.findSampleHeader(new BigDecimal(reportId), reportYear, uhid.toString(), dailySampleNoStr.toString(), hospitalId).map(mapper::toDto)
		         .orElseThrow(() -> new EntityNotFoundException("Sample not found"));
		
		
         
		
		return null;
	}
	
	
	
	
	

}
