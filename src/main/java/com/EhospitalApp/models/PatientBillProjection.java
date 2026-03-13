package com.EhospitalApp.models;

public interface PatientBillProjection {
	
	String getReceiptNumber(); 
    String getPatientCategory();
    String getCashBook();
    String getRegNo();
    String getPatientName();
    String getReceiptDate(); 
    Double getNet();
    String getBillType();
    Double getCreditAmount();
    Integer getAccountSattleId();

}
