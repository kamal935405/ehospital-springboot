package com.EhospitalApp.dto;



public interface AdditionalAdmissionDataProjection {
    String getScheme_name();
    String getPm_jay_no();
    String getAuthorization_no();
    String getAuthorized_amount();
    String getGolden_card_no();
    String getBill_receipt_no();
    String getBill_receipt_amount();
    String getAdv_receipt_no();
    String getAdv_receipt_amount();
    String getDuration_of_stay();
    String getIs_mlc();
    String getAdmission_type();
    String getRecommended_by();
    String getIs_deferred();
    String getDeferred_by();
    String getExempted_type();
    String getExempted_by();
    String getBrought_by();
	String getIpd_admission_id_by_group();
	String getAdmission_type_desc();
	String getProt_stat();
	String getMother_info();
	String getMtp_no();
	String getFlag_fp_case();
	String getIs_ivf();
	String getIvf_det();
	String getSpcl_bed_no();
	String getCntr_staff_name();
	String getBoth_address_y_n();
	String getRecomd_by();
	String getCounter_name();
	int getHbs_flag();
	String getExempted_by_msso();
	String getPm_jay_y_n();
	String getHealth_id();
	String getHealth_id_no();
}

