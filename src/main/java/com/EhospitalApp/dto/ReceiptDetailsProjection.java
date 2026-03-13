package com.EhospitalApp.dto;

import java.math.BigDecimal;

public interface ReceiptDetailsProjection {
	
	BigDecimal getReceiptNo();
    Integer getReceiptYear();
    String getCashBook();
    String getRegNo();
    String getPatientName();
    String getPatientAge();
    String getPatientAddress();
    String getPaymentMode();
    String getPaymentDetails();
    String getRemarks();
    String getFileNo();
    String getDepositerName();
    String getAdmBedNo();
    String getNpcitransid();
    String getOnlineTranId();
    String getPaymentRefNo();
    String getPaymentRefRemarks();
    String getOriginalReceiptno();
    Double getNet();
    Double getGstAmount();


}
