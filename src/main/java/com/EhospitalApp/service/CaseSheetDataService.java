package com.EhospitalApp.service;

import java.io.ByteArrayOutputStream;
import java.util.Base64;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.util.FileCopyUtils;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.EhospitalApp.dto.BedOccupancyProjection;
import com.EhospitalApp.dto.CaseSheetAIIMSBean;
import com.EhospitalApp.dto.ForeignPatientIdProjection;
import com.EhospitalApp.dto.Nk1DetailsProjection;
import com.EhospitalApp.repo.AdmissionDetailsRepository;
import com.EhospitalApp.repo.BedOccupancyRepository;
import com.EhospitalApp.repo.Hl7Pv1DetailsRepository;
import com.EhospitalApp.repo.IpdPatientBasicDetailRepository;
import com.EhospitalApp.repo.MasUnitRepository;
import com.EhospitalApp.repo.PatientDetailsRepository;
import com.EhospitalApp.util.BarcodeGenerator;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import io.jsonwebtoken.io.IOException;

@Service
public class CaseSheetDataService {

	private final PatientDetailsRepository patientRepo;

	private final IpdPatientBasicDetailRepository ipdPatientBasicDetailRepository;

	private final BarcodeGenerator barcodeGenerator;

	private final TemplateEngine templateEngine;

	private final AdmissionDetailsRepository admissionDetailsRepository;
	
	private final Hl7Pv1DetailsRepository hl7Pv1DetailsRepository;
	
	private final BedOccupancyRepository bedOccupancyRepository;
	
	private final MasUnitRepository masUnitRepository;
	 
	   

	public CaseSheetDataService(PatientDetailsRepository patientRepo,
			IpdPatientBasicDetailRepository ipdPatientBasicDetailRepository, BarcodeGenerator barcodeGenerator,
			TemplateEngine templateEngine, AdmissionDetailsRepository admissionDetailsRepository,Hl7Pv1DetailsRepository hl7Pv1DetailsRepository,BedOccupancyRepository bedOccupancyRepository,MasUnitRepository masUnitRepository) {
		this.patientRepo = patientRepo;
		this.ipdPatientBasicDetailRepository = ipdPatientBasicDetailRepository;
		this.barcodeGenerator = barcodeGenerator;
		this.templateEngine = templateEngine;
		this.admissionDetailsRepository = admissionDetailsRepository;
		this.hl7Pv1DetailsRepository=hl7Pv1DetailsRepository;
		this.bedOccupancyRepository= bedOccupancyRepository;
		this.masUnitRepository=masUnitRepository;
	}

	public CaseSheetAIIMSBean setCaseSheetData(String hospital_id, String reg_no, String admission_id) {
		CaseSheetAIIMSBean beanObj = new CaseSheetAIIMSBean();

		try {
			try {
				this.setPatBasicDetails(hospital_id, reg_no, admission_id, beanObj);
				this.setAdmissionData(hospital_id, reg_no, admission_id, beanObj);
				this.setADMWardname(hospital_id, reg_no, admission_id, beanObj);
				this.setNk1Details(hospital_id, reg_no, beanObj);
				this.setAdditionalAdmissionData(hospital_id, reg_no, admission_id, beanObj);
				this.setAdditionalMLCData(hospital_id, reg_no, admission_id, beanObj);
				this.setAdmittingDoctorData(hospital_id, reg_no, admission_id, beanObj);
				this.setIdentityData(hospital_id, reg_no, admission_id, beanObj);
				
				
				
			} catch (Exception var12) {
			}

			return beanObj;
		} finally {
			;
		}
	}
	
	public void setAdmittingDoctorData(String hospitalId, String regNo, String ipdAdmissionId, CaseSheetAIIMSBean beanObj) {

	    hl7Pv1DetailsRepository.findDoctorDetails(regNo, ipdAdmissionId, hospitalId)
	            .ifPresent(data -> {
	                beanObj.setAttending_doctor(data.getAttendingDoctor());
	                beanObj.setAdmiting_doctor(data.getAdmittingDoctor());
	            });
	}


	private void setAdditionalMLCData(String hospital_id, String reg_no, String admission_id,
			CaseSheetAIIMSBean beanObj) {
		 
		admissionDetailsRepository.findMlcInfo(
		            Integer.parseInt(hospital_id),
		            Long.parseLong(admission_id),
		            reg_no
		    ).ifPresent(data -> {
		        beanObj.setPat_mlc_no(data.getReferring_mlc_no());
		    });
		
	}
	
	public void setIdentityData(String hospitalId, String regNo, String ipdAdmissionId, CaseSheetAIIMSBean beanObj) {

	    ForeignPatientIdProjection data =
	    		admissionDetailsRepository.findIdentityData(
	                    Integer.parseInt(hospitalId),
	                    Long.parseLong(ipdAdmissionId),
	                    regNo
	            );

	    if (data != null) {
	        beanObj.setIdentity_submitted(data.getForeignPatientId());
	    }
	}

	private void setAdditionalAdmissionData(String hospital_id, String reg_no, String admission_id,
			CaseSheetAIIMSBean beanObj) {

		int hospId = Integer.parseInt(hospital_id);
		long admId = Long.parseLong(admission_id);

		admissionDetailsRepository.findAdditionalAdmissionData(hospId, reg_no, admId).ifPresent(data -> {

			beanObj.setScheme_name(data.getScheme_name());
			beanObj.setPm_jay_no(data.getPm_jay_no());
			beanObj.setAuthorization_no(data.getAuthorization_no());
			beanObj.setAuthorized_amount(data.getAuthorized_amount());
			beanObj.setGolden_card_no(data.getGolden_card_no());


			if (data.getAdv_receipt_no() != null && !data.getAdv_receipt_no().trim().isEmpty()) {
				beanObj.setPat_receipt_no(data.getAdv_receipt_no());
				beanObj.setPat_receipt_amt(data.getAdv_receipt_amount());
			} else {
				beanObj.setPat_receipt_no(data.getBill_receipt_no());
				beanObj.setPat_receipt_amt(data.getBill_receipt_amount());
			}

			beanObj.setPat_duration_of_stay(data.getDuration_of_stay());
			beanObj.setPat_is_mlc(data.getIs_mlc());
			beanObj.setPat_admission_type(data.getAdmission_type());
			beanObj.setPat_admission_type_desc(data.getAdmission_type_desc()); // ✅ Added from old code
			beanObj.setPat_protocol_stat(data.getProt_stat()); // ✅ Added protocol status


			if (data.getRecommended_by() != null && !data.getRecommended_by().trim().isEmpty()) {
				beanObj.setRecommended_byid(data.getRecommended_by());
			} else {
				beanObj.setRecommended_byid("");
			}

			beanObj.setNew_born_baby_wrt_mother(data.getMother_info());
			beanObj.setIsdeferred(data.getIs_deferred());
			beanObj.setDeferredby(data.getDeferred_by());
			beanObj.setExemptedtype(data.getExempted_type());


			if (beanObj.getP_sub_cat_id() != null && beanObj.getP_sub_cat_id().equalsIgnoreCase("12")
					&& data.getMtp_no() != null && !data.getMtp_no().equals("0")) {

				beanObj.setPat_name("MTP-" + data.getMtp_no());
				beanObj.setPat_address_part1("MTP");
				beanObj.setPat_address_part2("");
				beanObj.setPat_address_city("");
				beanObj.setPat_address_pin("");
				beanObj.setPat_adrress_state("");
				beanObj.setPat_address_country("");
				beanObj.setPat_s_d_of_detial("MTP");
			}


			if (beanObj.getExemptedtype() != null && beanObj.getExemptedtype().toUpperCase().contains("FAMILY PLANNING")
					&& data.getFlag_fp_case() != null && !data.getFlag_fp_case().equals("0")) {

				beanObj.setPat_name("FP case");
				beanObj.setPat_address_part1("FP case");
				beanObj.setPat_address_part2("");
				beanObj.setPat_address_city("");
				beanObj.setPat_address_pin("");
				beanObj.setPat_adrress_state("");
				beanObj.setPat_address_country("");
				beanObj.setPat_s_d_of_detial("FP case");
			}

			beanObj.setExemptedby(data.getExempted_by());
			beanObj.setBroughtby(data.getBrought_by());
			beanObj.setPat_adm_id_by_group(data.getIpd_admission_id_by_group());
			beanObj.setIs_ivf_flag(data.getIs_ivf());
			beanObj.setIvf_details(data.getIvf_det());


			if (data.getSpcl_bed_no() != null && !data.getSpcl_bed_no().trim().isEmpty()) {
				beanObj.setBedno(data.getSpcl_bed_no());
			} else {

				this.setBedOccupancyDetails(hospital_id, reg_no, admission_id, beanObj);
			}

			beanObj.setPat_adm_counter_staff(data.getCntr_staff_name());
			beanObj.setBoth_address_y_n(data.getBoth_address_y_n());


			beanObj.setRecomended_by(data.getRecomd_by());
			beanObj.setAdm_counter(data.getCounter_name());
			beanObj.setHbs_flag(data.getHbs_flag());
			beanObj.setExempted_by_msso(data.getExempted_by_msso());
			beanObj.setPm_jay_y_n(data.getPm_jay_y_n());
			beanObj.setPm_jay_no(data.getPm_jay_no());

			beanObj.setHealth_id(data.getHealth_id());
			beanObj.setHealth_id_no(data.getHealth_id_no());
		});
	}

	public void setBedOccupancyDetails(String hospital_id, String reg_no, String ipd_admission_id, CaseSheetAIIMSBean beanObj) {

	    BedOccupancyProjection data = bedOccupancyRepository.findBedDetails(
	            Integer.parseInt(hospital_id),
	            reg_no,
	            Long.parseLong(ipd_admission_id)
	    );

	    if (data != null) {
	        beanObj.setBedno(data.getBedno());
	    }
	}

	public void setNk1Details(String hospital_id, String reg_no, CaseSheetAIIMSBean beanObj) {

	    Nk1DetailsProjection data = hl7Pv1DetailsRepository.findNk1Details(hospital_id, reg_no);

	    if (data != null) {
	        beanObj.setNk1_name(data.getNk1Name());
	        beanObj.setNk1_addr_part1(data.getAddrPart1());
	        beanObj.setNk1_addr_part2(data.getAddrPart2());
	        beanObj.setNk1_addr_city(data.getAddrCity());
	        beanObj.setNk1_addr_state(data.getAddrState());
	        beanObj.setNk1_addr_phone(data.getPhone());
	        beanObj.setNk1_pin(data.getAddrPin());
	    }
	}

	private void setADMWardname(String hospital_id, String reg_no, String admission_id, CaseSheetAIIMSBean bean) {
		ipdPatientBasicDetailRepository
				.findWardName(Integer.parseInt(hospital_id), reg_no, Long.parseLong(admission_id))
				.ifPresent(w -> bean.setPat_ward_name(w.getWardName()));

	}

	private void setAdmissionData(String hospital_id, String reg_no, String admission_id, CaseSheetAIIMSBean bean) {

		ipdPatientBasicDetailRepository
				.findAdmissionData(Integer.parseInt(hospital_id), reg_no, Long.parseLong(admission_id)).ifPresent(p -> {
					bean.setPat_relation(p.getRelativeAddr());
					bean.setGuardian_name(p.getGuardianName());
					bean.setPat_marital_status(p.getMartStatus());
					bean.setPat_email(p.getPatEmail());
					bean.setIs_unknown_patient(p.getIsUnknown());
					bean.setPat_address_part1(p.getAddressLine1());
					bean.setPat_address_part2(p.getAddressLine2());
					bean.setPat_address_city(p.getAdressCity());
					bean.setPat_adrress_state(p.getPatState());
					bean.setPat_address_country(p.getPatCountry());
					bean.setIpd_admission_id(p.getIpdAdmissionId());
					bean.setPat_nationality(p.getCitizenship());
					bean.setPat_religion(p.getRaceName());
					bean.setFacesheet_geneation_date(p.getSheetGenDateTime());
				});

	}

	private void setPatBasicDetails(String hospital_id, String reg_no, String admission_id, CaseSheetAIIMSBean bean) {

		patientRepo.findPatientDetails(Integer.parseInt(hospital_id), reg_no).map(p -> {
			bean.setPat_reg_no(p.getRegNo());
			bean.setPat_id(String.valueOf(p.getPatientId()));
			bean.setPat_fname(p.getPFname());
			bean.setPat_mname(p.getPMname());
			bean.setPat_lname(p.getPLname());
			bean.setPat_name(p.getCompleteName());
			bean.setPat_sex(p.getGender());
			bean.setPat_age(p.getCurrPAge());
			bean.setPat_ward_name(p.getWardName());
			bean.setPat_mob_no(p.getPMobileNo());
			bean.setPat_email(p.getEmailAddr());
			bean.setPat_home_ph(p.getPhoneNoHm());
			bean.setPat_caste(p.getCastName());
			bean.setPat_adrress_state(p.getStateName());
			bean.setPat_billing_type(p.getSubCatName());
			bean.setAdm_dept_name(p.getDeptName());
			bean.setAdm_dept_id(p.getAdmissionDepartment());
			bean.setAdm_unit_name(p.getUnitName());
			bean.setUnit_incharge(p.getUnitIncharge());
			bean.setMas_unit_incharge(p.getUnitInchargeNew());
			bean.setRecommended_by_name(p.getRecommendedByName());
			bean.setAdm_time(p.getAdmTime());
			bean.setPat_s_d_of(p.getGuardianRel());
			bean.setPat_s_d_of_detial(p.getFathersName());
			bean.setPat_present_address_part1(p.getPrAddrPart1());
			bean.setPat_present_address_part2(p.getPrAddrPart2());
			bean.setPat_present_address_city(p.getPrAddrCity());
			bean.setPat_present_address_state(p.getPrAddrState());
			bean.setPat_present_address_country(p.getPrAddrCountry());
			bean.setPat_present_address_pin(p.getPrAddrPin());
			bean.setPat_cghs_no(p.getCghsPension());
			bean.setEhsNo(p.getCghsCardNo());
			bean.setIrch_no(p.getIrchno());
			bean.setAdm_date(p.getAdmDate());
			bean.setCasulaty_no(p.getCasualty());
			
			this.setNoOfUnit(hospital_id, bean.getAdm_dept_id(), bean);
			
			return bean;
		}).orElse(null);	
	}

	public void setNoOfUnit(String hospitalId, String deptId, CaseSheetAIIMSBean beanObj) {

        Integer totalUnits = masUnitRepository.countUnitsByDeptAndHospital(
                Integer.parseInt(deptId),
                Integer.parseInt(hospitalId)
        );

        beanObj.setNo_of_unit_in_dept(totalUnits != null ? totalUnits : 0);
    }

	public byte[] generateFaceSheetPdf(CaseSheetAIIMSBean data) {

		try {
			Context context = new Context();

			// Generate barcode image for UHID/RegNo
			byte[] barcodeImage = barcodeGenerator.generateBarcodeImage(data.getPat_reg_no(), 2, 50, 100);
			String base64Barcode = Base64.getEncoder().encodeToString(barcodeImage);

			// Add variables to thymeleaf
			context.setVariable("barcodeImage", "data:image/png;base64," + base64Barcode);
		    context.setVariable("watermarkLogo", toBase64DataUri("static/images/aiims_watermark_7%.png", "png"));

			context.setVariable("aiimsLogo", toBase64DataUri("static/images/AIIMS_CLINICAL_CHEMISTRY.jpg", "jpg"));
			

			context.setVariable("data", data);

			// Convert HTML
			String htmlContent = templateEngine.process("admissionFacesheet.html", context);

			// Convert HTML -> PDF
			try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
				PdfRendererBuilder builder = new PdfRendererBuilder();
				builder.useFastMode();
				builder.withHtmlContent(htmlContent, null);
				builder.toStream(outputStream);
				builder.run();
				return outputStream.toByteArray();
			}

		} catch (Exception e) {
			throw new RuntimeException("Failed to generate Face Sheet PDF", e);
		}
	}

	private String toBase64DataUri(String path, String type) throws IOException, java.io.IOException {
		ClassPathResource imgFile = new ClassPathResource(path);
		byte[] imageBytes = FileCopyUtils.copyToByteArray(imgFile.getInputStream());
		return "data:image/" + type + ";base64," + Base64.getEncoder().encodeToString(imageBytes);
	}

}
