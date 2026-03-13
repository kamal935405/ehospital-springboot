package com.EhospitalApp.dto;

public interface BillDetailsProjection {
	
	Double getGstApplicableAmount();
    Double getGstAmount();
    Double getGstPercentage();
    Integer getTestId();
    String getTestName();
    String getServiceName();
    Double getQuantity();
    Double getRate();
    Double getGross();
    Double getDiscountAmount();
    Double getNet();
    Double getExemptRate();
    Double getExemptAmount();
	

}
