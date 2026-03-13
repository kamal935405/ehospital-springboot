package com.EhospitalApp.dto;

import java.math.BigDecimal;
import java.security.Timestamp;
import java.time.Instant;

public interface ReceiptCoreProjection {
    BigDecimal getReceiptNo();
    Integer getReceiptYear();
    String getCashBook();
    String getRegNo();
    String getPatientName();
    String getPatientAge();
    String getPatientSex();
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
    String getOriginalReceiptNo();
    Double getNet();
    Double getGstAmount();
    String getBillType();
    String getBillingSubCategory();
    BigDecimal getDeptRegNo();
    Instant getReceiptDate();
    
}


   

