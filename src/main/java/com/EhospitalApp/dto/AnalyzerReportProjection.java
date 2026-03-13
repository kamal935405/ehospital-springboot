package com.EhospitalApp.dto;

public interface AnalyzerReportProjection {
	
	String getUhid();
    String getPatientName();
    String getP_sex();
    String getP_age();
    String getSample_no();
    String getSpacimen();
    String getVerified_time();
    String getLab_centre_name();
    String getWard_name();
    String getLab_reference_no();
    String getObservation();
    String getResult_val();
    String getResult_unit();
    String getResult_method();
    String getNormal_range();
    String getComment();
    String getOverall_comment();
    String getTest_id();
    String getSub_test_id();
    Integer getIs_edit();
    String getLast_edited_by_name();
    String getVerified_by_name();
    Integer getLab_centre_id();
    String getReg_date();
    String getDept_name();
    String getUnit_name();
    String getUnit_incharge();
    String getSample_collection_datetime();
    String getSample_receive_date_time();
    String getLabName();
    String getRecomanded_doct();
    Integer getPkg_test_id();
    Integer getPkg_sub_test_id();
    String getPkg_name();
    String getDisplay_normal_range();
	    
	    

}
