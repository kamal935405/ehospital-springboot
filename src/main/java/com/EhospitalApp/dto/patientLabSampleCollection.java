package com.EhospitalApp.dto;

import java.math.BigDecimal;
import java.util.ArrayList;

public class patientLabSampleCollection {
	
	
	private BigDecimal slno;
	   private int sl_year;
	   private BigDecimal requi_id;
	   private int requi_year;
	   private int test_id;
	   private String test_name;
	   private String test_description;
	   private int sub_test_id;
	   private String sub_test_name;
	   private BigDecimal sample_no;
	   private int sample_year;
	   private int specimen_id;
	   private String sampleStatus;
	   private String sample_comment;
	   private String status_details; 	
	   private String Collecteddate;
	   private String specimen_description;
	   private int hospital_id;
	   private String testResultUnit;
	   private float subtest_normal_lower_range;
	   private float subtest_normal_upper_range;
	   private String testResult;
	   private String testResultEntryFlg;
	   private BigDecimal report_id;
	   private int report_year;
	   private int lab_id;
	   private String lab_name;
	   private String reportentrydate;
	   private String total;
	   private String reg_no;
	   private BigDecimal patient_id;
	   private String patient_name;
	   private String p_age;
	   private String sex;
	   private String dept_name;
	   private String unit_name;
	   private String unit_incharge;
	   private String preg_date;
	   private String ward_name;
	   private int psex_id;
	   private int daily_sampleno;
	   private String daily_sampleno_str;
	   private String observation_entry_status;
	   private String verify_yn;
	   private int lab_centre_id;
	   private String lab_sub_centre;
	   private String pat_no;
	   private String lab_reference_no;
	   private String strDetails;
	   private String SampleReceivedDate;
	   private String mrdNo;
	   private String ipd_admission_id;
	   private String report_done_date;
	   private String turn_arround_time;
	   private String final_verify_yn;
	   private String ismicrobiology;
	   private String isdescriptive;
	   private int micro_bio_temp_type;
	   private String templateused;
	   private String testIdDetails;
	   private String subTestIdDetails;
	   private int quantity;
	   private String cash_book;
	   private String account_sattle_id;
	   private String receipt_no;
	   private String bill_no;
	   private int package_test_id;
	   private int package_sub_test_id;
	   private String package_name;
	   private int process_step_id;
	   private String slno_slyr;
	   private String priority;
	   private String requi_comments;
	   private String p_Address = "";
	   private String Bed_no;
	   private int collection_centre_id;
	   private String collection_date;
	   private String collection_time;
	   private String coll_centre_name;
	   private String report_url;
	   private String status_code;
	   private String offline_report_text;
	   private int ispackage;
	   private String service_confirm_by;
	   private String service_confirm_date;
	   private int no_of_days_admitted;
	   private String admission_date;
	   private String release_date;
	   private int is_bloodgroup;
	   private String ward_occopancy_date;
	   private String ward_release_date;
	   private String bed_charge;
	   private String change_status_service_confirm_by;
	   private String change_status_service_confirm_date;
	   private String uploaded_report_url;
	   private String col_centre_abbr;
	   private int receipt_year;
	   private String ordering_doct_name;
	   private String rate;
	   private String amount;
	   private String rate_after_exemp;
	   private String amount_after_exemp;
	   private int bill_year;
	   private int exemp_id;
	   private String exemp_status;
	   private String actual_amount;
	   private double exemp_amount;
	   private int isLIS;
	   private BigDecimal sample_quality_slno;
	   private int sample_quality_sl_year;
	   private String result_val;
	   private String result_unit;
	   private String test_subtest_str;
	   private String turn_arround_time2;
	   private String sample_type_desc;
	   private String requi_id_details;
	   private String requi_year_details;
	   private String is_provitional;
	   private String collection_date_time;
	   private String verify_date_time;
	   private int coreLab;
	   private String receipt_no_details;
	   private String receipt_year_details;
	   private String srf_id;
	   private int revision_id;
	   private String reference_range_to_display;
	   private String display_col_name_micro_bio_type2;
	   private String display_antibiotics_name_micro_bio_type2;
	   private String template_caption;
	   private long template_sl_no;
	   
	   private ArrayList<lab_observation_ReportSub_templateBased> LabReportDetailsSubTemplateBased = null;
	   
	   
	   
	   
	public long getTemplate_sl_no() {
		return template_sl_no;
	}
	public void setTemplate_sl_no(long template_sl_no) {
		this.template_sl_no = template_sl_no;
	}
	public ArrayList<lab_observation_ReportSub_templateBased> getLabReportDetailsSubTemplateBased() {
		return LabReportDetailsSubTemplateBased;
	}
	public void setLabReportDetailsSubTemplateBased(
			ArrayList<lab_observation_ReportSub_templateBased> labReportDetailsSubTemplateBased) {
		LabReportDetailsSubTemplateBased = labReportDetailsSubTemplateBased;
	}
	public String getTemplate_caption() {
		return template_caption;
	}
	public void setTemplate_caption(String template_caption) {
		this.template_caption = template_caption;
	}
	public String getDisplay_col_name_micro_bio_type2() {
		return display_col_name_micro_bio_type2;
	}
	public void setDisplay_col_name_micro_bio_type2(String display_col_name_micro_bio_type2) {
		this.display_col_name_micro_bio_type2 = display_col_name_micro_bio_type2;
	}
	public String getDisplay_antibiotics_name_micro_bio_type2() {
		return display_antibiotics_name_micro_bio_type2;
	}
	public void setDisplay_antibiotics_name_micro_bio_type2(String display_antibiotics_name_micro_bio_type2) {
		this.display_antibiotics_name_micro_bio_type2 = display_antibiotics_name_micro_bio_type2;
	}
	public String getReference_range_to_display() {
		return reference_range_to_display;
	}
	public void setReference_range_to_display(String reference_range_to_display) {
		this.reference_range_to_display = reference_range_to_display;
	}
	public BigDecimal getSlno() {
		return slno;
	}
	public void setSlno(BigDecimal slno) {
		this.slno = slno;
	}
	public int getSl_year() {
		return sl_year;
	}
	public void setSl_year(int sl_year) {
		this.sl_year = sl_year;
	}
	public BigDecimal getRequi_id() {
		return requi_id;
	}
	public void setRequi_id(BigDecimal requi_id) {
		this.requi_id = requi_id;
	}
	public int getRequi_year() {
		return requi_year;
	}
	public void setRequi_year(int requi_year) {
		this.requi_year = requi_year;
	}
	public int getTest_id() {
		return test_id;
	}
	public void setTest_id(int test_id) {
		this.test_id = test_id;
	}
	public String getTest_name() {
		return test_name;
	}
	public void setTest_name(String test_name) {
		this.test_name = test_name;
	}
	public String getTest_description() {
		return test_description;
	}
	public void setTest_description(String test_description) {
		this.test_description = test_description;
	}
	public int getSub_test_id() {
		return sub_test_id;
	}
	public void setSub_test_id(int sub_test_id) {
		this.sub_test_id = sub_test_id;
	}
	public String getSub_test_name() {
		return sub_test_name;
	}
	public void setSub_test_name(String sub_test_name) {
		this.sub_test_name = sub_test_name;
	}
	public BigDecimal getSample_no() {
		return sample_no;
	}
	public void setSample_no(BigDecimal sample_no) {
		this.sample_no = sample_no;
	}
	public int getSample_year() {
		return sample_year;
	}
	public void setSample_year(int sample_year) {
		this.sample_year = sample_year;
	}
	public int getSpecimen_id() {
		return specimen_id;
	}
	public void setSpecimen_id(int specimen_id) {
		this.specimen_id = specimen_id;
	}
	public String getSampleStatus() {
		return sampleStatus;
	}
	public void setSampleStatus(String sampleStatus) {
		this.sampleStatus = sampleStatus;
	}
	public String getSample_comment() {
		return sample_comment;
	}
	public void setSample_comment(String sample_comment) {
		this.sample_comment = sample_comment;
	}
	public String getStatus_details() {
		return status_details;
	}
	public void setStatus_details(String status_details) {
		this.status_details = status_details;
	}
	public String getCollecteddate() {
		return Collecteddate;
	}
	public void setCollecteddate(String collecteddate) {
		Collecteddate = collecteddate;
	}
	public String getSpecimen_description() {
		return specimen_description;
	}
	public void setSpecimen_description(String specimen_description) {
		this.specimen_description = specimen_description;
	}
	public int getHospital_id() {
		return hospital_id;
	}
	public void setHospital_id(int hospital_id) {
		this.hospital_id = hospital_id;
	}
	public String getTestResultUnit() {
		return testResultUnit;
	}
	public void setTestResultUnit(String testResultUnit) {
		this.testResultUnit = testResultUnit;
	}
	public float getSubtest_normal_lower_range() {
		return subtest_normal_lower_range;
	}
	public void setSubtest_normal_lower_range(float subtest_normal_lower_range) {
		this.subtest_normal_lower_range = subtest_normal_lower_range;
	}
	public float getSubtest_normal_upper_range() {
		return subtest_normal_upper_range;
	}
	public void setSubtest_normal_upper_range(float subtest_normal_upper_range) {
		this.subtest_normal_upper_range = subtest_normal_upper_range;
	}
	public String getTestResult() {
		return testResult;
	}
	public void setTestResult(String testResult) {
		this.testResult = testResult;
	}
	public String getTestResultEntryFlg() {
		return testResultEntryFlg;
	}
	public void setTestResultEntryFlg(String testResultEntryFlg) {
		this.testResultEntryFlg = testResultEntryFlg;
	}
	public BigDecimal getReport_id() {
		return report_id;
	}
	public void setReport_id(BigDecimal report_id) {
		this.report_id = report_id;
	}
	public int getReport_year() {
		return report_year;
	}
	public void setReport_year(int report_year) {
		this.report_year = report_year;
	}
	public int getLab_id() {
		return lab_id;
	}
	public void setLab_id(int lab_id) {
		this.lab_id = lab_id;
	}
	public String getLab_name() {
		return lab_name;
	}
	public void setLab_name(String lab_name) {
		this.lab_name = lab_name;
	}
	public String getReportentrydate() {
		return reportentrydate;
	}
	public void setReportentrydate(String reportentrydate) {
		this.reportentrydate = reportentrydate;
	}
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	public String getReg_no() {
		return reg_no;
	}
	public void setReg_no(String reg_no) {
		this.reg_no = reg_no;
	}
	public BigDecimal getPatient_id() {
		return patient_id;
	}
	public void setPatient_id(BigDecimal patient_id) {
		this.patient_id = patient_id;
	}
	public String getPatient_name() {
		return patient_name;
	}
	public void setPatient_name(String patient_name) {
		this.patient_name = patient_name;
	}
	public String getP_age() {
		return p_age;
	}
	public void setP_age(String p_age) {
		this.p_age = p_age;
	}
	public String getSex() {
		return sex;
	}
	public void setSex(String sex) {
		this.sex = sex;
	}
	public String getDept_name() {
		return dept_name;
	}
	public void setDept_name(String dept_name) {
		this.dept_name = dept_name;
	}
	public String getUnit_name() {
		return unit_name;
	}
	public void setUnit_name(String unit_name) {
		this.unit_name = unit_name;
	}
	public String getUnit_incharge() {
		return unit_incharge;
	}
	public void setUnit_incharge(String unit_incharge) {
		this.unit_incharge = unit_incharge;
	}
	public String getPreg_date() {
		return preg_date;
	}
	public void setPreg_date(String preg_date) {
		this.preg_date = preg_date;
	}
	public String getWard_name() {
		return ward_name;
	}
	public void setWard_name(String ward_name) {
		this.ward_name = ward_name;
	}
	public int getPsex_id() {
		return psex_id;
	}
	public void setPsex_id(int psex_id) {
		this.psex_id = psex_id;
	}
	public int getDaily_sampleno() {
		return daily_sampleno;
	}
	public void setDaily_sampleno(int daily_sampleno) {
		this.daily_sampleno = daily_sampleno;
	}
	public String getDaily_sampleno_str() {
		return daily_sampleno_str;
	}
	public void setDaily_sampleno_str(String daily_sampleno_str) {
		this.daily_sampleno_str = daily_sampleno_str;
	}
	public String getObservation_entry_status() {
		return observation_entry_status;
	}
	public void setObservation_entry_status(String observation_entry_status) {
		this.observation_entry_status = observation_entry_status;
	}
	public String getVerify_yn() {
		return verify_yn;
	}
	public void setVerify_yn(String verify_yn) {
		this.verify_yn = verify_yn;
	}
	public int getLab_centre_id() {
		return lab_centre_id;
	}
	public void setLab_centre_id(int lab_centre_id) {
		this.lab_centre_id = lab_centre_id;
	}
	public String getLab_sub_centre() {
		return lab_sub_centre;
	}
	public void setLab_sub_centre(String lab_sub_centre) {
		this.lab_sub_centre = lab_sub_centre;
	}
	public String getPat_no() {
		return pat_no;
	}
	public void setPat_no(String pat_no) {
		this.pat_no = pat_no;
	}
	public String getLab_reference_no() {
		return lab_reference_no;
	}
	public void setLab_reference_no(String lab_reference_no) {
		this.lab_reference_no = lab_reference_no;
	}
	public String getStrDetails() {
		return strDetails;
	}
	public void setStrDetails(String strDetails) {
		this.strDetails = strDetails;
	}
	public String getSampleReceivedDate() {
		return SampleReceivedDate;
	}
	public void setSampleReceivedDate(String sampleReceivedDate) {
		SampleReceivedDate = sampleReceivedDate;
	}
	public String getMrdNo() {
		return mrdNo;
	}
	public void setMrdNo(String mrdNo) {
		this.mrdNo = mrdNo;
	}
	public String getIpd_admission_id() {
		return ipd_admission_id;
	}
	public void setIpd_admission_id(String ipd_admission_id) {
		this.ipd_admission_id = ipd_admission_id;
	}
	public String getReport_done_date() {
		return report_done_date;
	}
	public void setReport_done_date(String report_done_date) {
		this.report_done_date = report_done_date;
	}
	public String getTurn_arround_time() {
		return turn_arround_time;
	}
	public void setTurn_arround_time(String turn_arround_time) {
		this.turn_arround_time = turn_arround_time;
	}
	public String getFinal_verify_yn() {
		return final_verify_yn;
	}
	public void setFinal_verify_yn(String final_verify_yn) {
		this.final_verify_yn = final_verify_yn;
	}
	public String getIsmicrobiology() {
		return ismicrobiology;
	}
	public void setIsmicrobiology(String ismicrobiology) {
		this.ismicrobiology = ismicrobiology;
	}
	public String getIsdescriptive() {
		return isdescriptive;
	}
	public void setIsdescriptive(String isdescriptive) {
		this.isdescriptive = isdescriptive;
	}
	public int getMicro_bio_temp_type() {
		return micro_bio_temp_type;
	}
	public void setMicro_bio_temp_type(int micro_bio_temp_type) {
		this.micro_bio_temp_type = micro_bio_temp_type;
	}
	public String getTemplateused() {
		return templateused;
	}
	public void setTemplateused(String templateused) {
		this.templateused = templateused;
	}
	public String getTestIdDetails() {
		return testIdDetails;
	}
	public void setTestIdDetails(String testIdDetails) {
		this.testIdDetails = testIdDetails;
	}
	public String getSubTestIdDetails() {
		return subTestIdDetails;
	}
	public void setSubTestIdDetails(String subTestIdDetails) {
		this.subTestIdDetails = subTestIdDetails;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getCash_book() {
		return cash_book;
	}
	public void setCash_book(String cash_book) {
		this.cash_book = cash_book;
	}
	public String getAccount_sattle_id() {
		return account_sattle_id;
	}
	public void setAccount_sattle_id(String account_sattle_id) {
		this.account_sattle_id = account_sattle_id;
	}
	public String getReceipt_no() {
		return receipt_no;
	}
	public void setReceipt_no(String receipt_no) {
		this.receipt_no = receipt_no;
	}
	public String getBill_no() {
		return bill_no;
	}
	public void setBill_no(String bill_no) {
		this.bill_no = bill_no;
	}
	public int getPackage_test_id() {
		return package_test_id;
	}
	public void setPackage_test_id(int package_test_id) {
		this.package_test_id = package_test_id;
	}
	public int getPackage_sub_test_id() {
		return package_sub_test_id;
	}
	public void setPackage_sub_test_id(int package_sub_test_id) {
		this.package_sub_test_id = package_sub_test_id;
	}
	public String getPackage_name() {
		return package_name;
	}
	public void setPackage_name(String package_name) {
		this.package_name = package_name;
	}
	public int getProcess_step_id() {
		return process_step_id;
	}
	public void setProcess_step_id(int process_step_id) {
		this.process_step_id = process_step_id;
	}
	public String getSlno_slyr() {
		return slno_slyr;
	}
	public void setSlno_slyr(String slno_slyr) {
		this.slno_slyr = slno_slyr;
	}
	public String getPriority() {
		return priority;
	}
	public void setPriority(String priority) {
		this.priority = priority;
	}
	public String getRequi_comments() {
		return requi_comments;
	}
	public void setRequi_comments(String requi_comments) {
		this.requi_comments = requi_comments;
	}
	public String getP_Address() {
		return p_Address;
	}
	public void setP_Address(String p_Address) {
		this.p_Address = p_Address;
	}
	public String getBed_no() {
		return Bed_no;
	}
	public void setBed_no(String bed_no) {
		Bed_no = bed_no;
	}
	public int getCollection_centre_id() {
		return collection_centre_id;
	}
	public void setCollection_centre_id(int collection_centre_id) {
		this.collection_centre_id = collection_centre_id;
	}
	public String getCollection_date() {
		return collection_date;
	}
	public void setCollection_date(String collection_date) {
		this.collection_date = collection_date;
	}
	public String getCollection_time() {
		return collection_time;
	}
	public void setCollection_time(String collection_time) {
		this.collection_time = collection_time;
	}
	public String getColl_centre_name() {
		return coll_centre_name;
	}
	public void setColl_centre_name(String coll_centre_name) {
		this.coll_centre_name = coll_centre_name;
	}
	public String getReport_url() {
		return report_url;
	}
	public void setReport_url(String report_url) {
		this.report_url = report_url;
	}
	public String getStatus_code() {
		return status_code;
	}
	public void setStatus_code(String status_code) {
		this.status_code = status_code;
	}
	public String getOffline_report_text() {
		return offline_report_text;
	}
	public void setOffline_report_text(String offline_report_text) {
		this.offline_report_text = offline_report_text;
	}
	public int getIspackage() {
		return ispackage;
	}
	public void setIspackage(int ispackage) {
		this.ispackage = ispackage;
	}
	public String getService_confirm_by() {
		return service_confirm_by;
	}
	public void setService_confirm_by(String service_confirm_by) {
		this.service_confirm_by = service_confirm_by;
	}
	public String getService_confirm_date() {
		return service_confirm_date;
	}
	public void setService_confirm_date(String service_confirm_date) {
		this.service_confirm_date = service_confirm_date;
	}
	public int getNo_of_days_admitted() {
		return no_of_days_admitted;
	}
	public void setNo_of_days_admitted(int no_of_days_admitted) {
		this.no_of_days_admitted = no_of_days_admitted;
	}
	public String getAdmission_date() {
		return admission_date;
	}
	public void setAdmission_date(String admission_date) {
		this.admission_date = admission_date;
	}
	public String getRelease_date() {
		return release_date;
	}
	public void setRelease_date(String release_date) {
		this.release_date = release_date;
	}
	public int getIs_bloodgroup() {
		return is_bloodgroup;
	}
	public void setIs_bloodgroup(int is_bloodgroup) {
		this.is_bloodgroup = is_bloodgroup;
	}
	public String getWard_occopancy_date() {
		return ward_occopancy_date;
	}
	public void setWard_occopancy_date(String ward_occopancy_date) {
		this.ward_occopancy_date = ward_occopancy_date;
	}
	public String getWard_release_date() {
		return ward_release_date;
	}
	public void setWard_release_date(String ward_release_date) {
		this.ward_release_date = ward_release_date;
	}
	public String getBed_charge() {
		return bed_charge;
	}
	public void setBed_charge(String bed_charge) {
		this.bed_charge = bed_charge;
	}
	public String getChange_status_service_confirm_by() {
		return change_status_service_confirm_by;
	}
	public void setChange_status_service_confirm_by(String change_status_service_confirm_by) {
		this.change_status_service_confirm_by = change_status_service_confirm_by;
	}
	public String getChange_status_service_confirm_date() {
		return change_status_service_confirm_date;
	}
	public void setChange_status_service_confirm_date(String change_status_service_confirm_date) {
		this.change_status_service_confirm_date = change_status_service_confirm_date;
	}
	public String getUploaded_report_url() {
		return uploaded_report_url;
	}
	public void setUploaded_report_url(String uploaded_report_url) {
		this.uploaded_report_url = uploaded_report_url;
	}
	public String getCol_centre_abbr() {
		return col_centre_abbr;
	}
	public void setCol_centre_abbr(String col_centre_abbr) {
		this.col_centre_abbr = col_centre_abbr;
	}
	public int getReceipt_year() {
		return receipt_year;
	}
	public void setReceipt_year(int receipt_year) {
		this.receipt_year = receipt_year;
	}
	public String getOrdering_doct_name() {
		return ordering_doct_name;
	}
	public void setOrdering_doct_name(String ordering_doct_name) {
		this.ordering_doct_name = ordering_doct_name;
	}
	public String getRate() {
		return rate;
	}
	public void setRate(String rate) {
		this.rate = rate;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getRate_after_exemp() {
		return rate_after_exemp;
	}
	public void setRate_after_exemp(String rate_after_exemp) {
		this.rate_after_exemp = rate_after_exemp;
	}
	public String getAmount_after_exemp() {
		return amount_after_exemp;
	}
	public void setAmount_after_exemp(String amount_after_exemp) {
		this.amount_after_exemp = amount_after_exemp;
	}
	public int getBill_year() {
		return bill_year;
	}
	public void setBill_year(int bill_year) {
		this.bill_year = bill_year;
	}
	public int getExemp_id() {
		return exemp_id;
	}
	public void setExemp_id(int exemp_id) {
		this.exemp_id = exemp_id;
	}
	public String getExemp_status() {
		return exemp_status;
	}
	public void setExemp_status(String exemp_status) {
		this.exemp_status = exemp_status;
	}
	public String getActual_amount() {
		return actual_amount;
	}
	public void setActual_amount(String actual_amount) {
		this.actual_amount = actual_amount;
	}
	public double getExemp_amount() {
		return exemp_amount;
	}
	public void setExemp_amount(double exemp_amount) {
		this.exemp_amount = exemp_amount;
	}
	public int getIsLIS() {
		return isLIS;
	}
	public void setIsLIS(int isLIS) {
		this.isLIS = isLIS;
	}
	public BigDecimal getSample_quality_slno() {
		return sample_quality_slno;
	}
	public void setSample_quality_slno(BigDecimal sample_quality_slno) {
		this.sample_quality_slno = sample_quality_slno;
	}
	public int getSample_quality_sl_year() {
		return sample_quality_sl_year;
	}
	public void setSample_quality_sl_year(int sample_quality_sl_year) {
		this.sample_quality_sl_year = sample_quality_sl_year;
	}
	public String getResult_val() {
		return result_val;
	}
	public void setResult_val(String result_val) {
		this.result_val = result_val;
	}
	public String getResult_unit() {
		return result_unit;
	}
	public void setResult_unit(String result_unit) {
		this.result_unit = result_unit;
	}
	public String getTest_subtest_str() {
		return test_subtest_str;
	}
	public void setTest_subtest_str(String test_subtest_str) {
		this.test_subtest_str = test_subtest_str;
	}
	public String getTurn_arround_time2() {
		return turn_arround_time2;
	}
	public void setTurn_arround_time2(String turn_arround_time2) {
		this.turn_arround_time2 = turn_arround_time2;
	}
	public String getSample_type_desc() {
		return sample_type_desc;
	}
	public void setSample_type_desc(String sample_type_desc) {
		this.sample_type_desc = sample_type_desc;
	}
	public String getRequi_id_details() {
		return requi_id_details;
	}
	public void setRequi_id_details(String requi_id_details) {
		this.requi_id_details = requi_id_details;
	}
	public String getRequi_year_details() {
		return requi_year_details;
	}
	public void setRequi_year_details(String requi_year_details) {
		this.requi_year_details = requi_year_details;
	}
	public String getIs_provitional() {
		return is_provitional;
	}
	public void setIs_provitional(String is_provitional) {
		this.is_provitional = is_provitional;
	}
	public String getCollection_date_time() {
		return collection_date_time;
	}
	public void setCollection_date_time(String collection_date_time) {
		this.collection_date_time = collection_date_time;
	}
	public String getVerify_date_time() {
		return verify_date_time;
	}
	public void setVerify_date_time(String verify_date_time) {
		this.verify_date_time = verify_date_time;
	}
	public int getCoreLab() {
		return coreLab;
	}
	public void setCoreLab(int coreLab) {
		this.coreLab = coreLab;
	}
	public String getReceipt_no_details() {
		return receipt_no_details;
	}
	public void setReceipt_no_details(String receipt_no_details) {
		this.receipt_no_details = receipt_no_details;
	}
	public String getReceipt_year_details() {
		return receipt_year_details;
	}
	public void setReceipt_year_details(String receipt_year_details) {
		this.receipt_year_details = receipt_year_details;
	}
	public String getSrf_id() {
		return srf_id;
	}
	public void setSrf_id(String srf_id) {
		this.srf_id = srf_id;
	}
	public int getRevision_id() {
		return revision_id;
	}
	public void setRevision_id(int revision_id) {
		this.revision_id = revision_id;
	}
	   
	   

}
