package com.EhospitalApp.dto;

import java.math.BigDecimal;
import java.util.ArrayList;

public class lab_observation_ReportSub_templateBased {
	 private int display_orderno;
	   private BigDecimal obs_main_slno;
	   private int obs_main_sl_year;
	   private int hospital_id;
	   private String header_grp_caption;
	   private String is_header_grp_caption;
	   private int header_grp_no;
	   private String observation_caption;
	   private int observation_caption_no;
	   private String observation_result;
	   private String unit;
	   private BigDecimal normal_lower_range;
	   private BigDecimal normal_upper_range;
	   private String loinc_code;
	   private BigDecimal report_id;
	   private int report_year;
	   private String verifyby;
	   private String verify_yn;
	   private String ent_user;
	   private String ent_date;
	   private String display_type;
	   private String verify_machine;
	   private String verify_date;
	   private ArrayList<LabNomalRangesIdicationsFormBean> LabNomalRangesIdications;
	   private String suspectiblity_pattern1;
	   private String suspectiblity_pattern2;
	   private String zoneof_inhabitance1;
	   private String zoneof_inhabitance2;
	   private String normal_lower_range_micro_bio;
	   private String normal_upperr_range_micro_bio;
	   private String ismicrobiology;
	   private int is_display;
	   private String mic;
	public int getDisplay_orderno() {
		return display_orderno;
	}
	public void setDisplay_orderno(int display_orderno) {
		this.display_orderno = display_orderno;
	}
	public BigDecimal getObs_main_slno() {
		return obs_main_slno;
	}
	public void setObs_main_slno(BigDecimal obs_main_slno) {
		this.obs_main_slno = obs_main_slno;
	}
	public int getObs_main_sl_year() {
		return obs_main_sl_year;
	}
	public void setObs_main_sl_year(int obs_main_sl_year) {
		this.obs_main_sl_year = obs_main_sl_year;
	}
	public int getHospital_id() {
		return hospital_id;
	}
	public void setHospital_id(int hospital_id) {
		this.hospital_id = hospital_id;
	}
	public String getHeader_grp_caption() {
		return header_grp_caption;
	}
	public void setHeader_grp_caption(String header_grp_caption) {
		this.header_grp_caption = header_grp_caption;
	}
	public String getIs_header_grp_caption() {
		return is_header_grp_caption;
	}
	public void setIs_header_grp_caption(String is_header_grp_caption) {
		this.is_header_grp_caption = is_header_grp_caption;
	}
	public int getHeader_grp_no() {
		return header_grp_no;
	}
	public void setHeader_grp_no(int header_grp_no) {
		this.header_grp_no = header_grp_no;
	}
	public String getObservation_caption() {
		return observation_caption;
	}
	public void setObservation_caption(String observation_caption) {
		this.observation_caption = observation_caption;
	}
	public int getObservation_caption_no() {
		return observation_caption_no;
	}
	public void setObservation_caption_no(int observation_caption_no) {
		this.observation_caption_no = observation_caption_no;
	}
	public String getObservation_result() {
		return observation_result;
	}
	public void setObservation_result(String observation_result) {
		this.observation_result = observation_result;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public BigDecimal getNormal_lower_range() {
		return normal_lower_range;
	}
	public void setNormal_lower_range(BigDecimal normal_lower_range) {
		this.normal_lower_range = normal_lower_range;
	}
	public BigDecimal getNormal_upper_range() {
		return normal_upper_range;
	}
	public void setNormal_upper_range(BigDecimal normal_upper_range) {
		this.normal_upper_range = normal_upper_range;
	}
	public String getLoinc_code() {
		return loinc_code;
	}
	public void setLoinc_code(String loinc_code) {
		this.loinc_code = loinc_code;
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
	public String getVerifyby() {
		return verifyby;
	}
	public void setVerifyby(String verifyby) {
		this.verifyby = verifyby;
	}
	public String getVerify_yn() {
		return verify_yn;
	}
	public void setVerify_yn(String verify_yn) {
		this.verify_yn = verify_yn;
	}
	public String getEnt_user() {
		return ent_user;
	}
	public void setEnt_user(String ent_user) {
		this.ent_user = ent_user;
	}
	public String getEnt_date() {
		return ent_date;
	}
	public void setEnt_date(String ent_date) {
		this.ent_date = ent_date;
	}
	public String getDisplay_type() {
		return display_type;
	}
	public void setDisplay_type(String display_type) {
		this.display_type = display_type;
	}
	public String getVerify_machine() {
		return verify_machine;
	}
	public void setVerify_machine(String verify_machine) {
		this.verify_machine = verify_machine;
	}
	public String getVerify_date() {
		return verify_date;
	}
	public void setVerify_date(String verify_date) {
		this.verify_date = verify_date;
	}
	public ArrayList<LabNomalRangesIdicationsFormBean> getLabNomalRangesIdications() {
		return LabNomalRangesIdications;
	}
	public void setLabNomalRangesIdications(ArrayList<LabNomalRangesIdicationsFormBean> labNomalRangesIdications) {
		LabNomalRangesIdications = labNomalRangesIdications;
	}
	public String getSuspectiblity_pattern1() {
		return suspectiblity_pattern1;
	}
	public void setSuspectiblity_pattern1(String suspectiblity_pattern1) {
		this.suspectiblity_pattern1 = suspectiblity_pattern1;
	}
	public String getSuspectiblity_pattern2() {
		return suspectiblity_pattern2;
	}
	public void setSuspectiblity_pattern2(String suspectiblity_pattern2) {
		this.suspectiblity_pattern2 = suspectiblity_pattern2;
	}
	public String getZoneof_inhabitance1() {
		return zoneof_inhabitance1;
	}
	public void setZoneof_inhabitance1(String zoneof_inhabitance1) {
		this.zoneof_inhabitance1 = zoneof_inhabitance1;
	}
	public String getZoneof_inhabitance2() {
		return zoneof_inhabitance2;
	}
	public void setZoneof_inhabitance2(String zoneof_inhabitance2) {
		this.zoneof_inhabitance2 = zoneof_inhabitance2;
	}
	public String getNormal_lower_range_micro_bio() {
		return normal_lower_range_micro_bio;
	}
	public void setNormal_lower_range_micro_bio(String normal_lower_range_micro_bio) {
		this.normal_lower_range_micro_bio = normal_lower_range_micro_bio;
	}
	public String getNormal_upperr_range_micro_bio() {
		return normal_upperr_range_micro_bio;
	}
	public void setNormal_upperr_range_micro_bio(String normal_upperr_range_micro_bio) {
		this.normal_upperr_range_micro_bio = normal_upperr_range_micro_bio;
	}
	public String getIsmicrobiology() {
		return ismicrobiology;
	}
	public void setIsmicrobiology(String ismicrobiology) {
		this.ismicrobiology = ismicrobiology;
	}
	public int getIs_display() {
		return is_display;
	}
	public void setIs_display(int is_display) {
		this.is_display = is_display;
	}
	public String getMic() {
		return mic;
	}
	public void setMic(String mic) {
		this.mic = mic;
	}
	   
	   
	   
}
