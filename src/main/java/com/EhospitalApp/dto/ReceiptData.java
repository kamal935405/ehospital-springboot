package com.EhospitalApp.dto;


import java.security.Timestamp;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;


public class ReceiptData {
    private String hospitalName;
    private String deptNo;
    private String accounts;
    private String patientName;
    private String patientAge;
    private String patientDetails;
    private List<ReceiptItem> items;
    private String printDate;
    private String posInfo;
    private String totalGst;
    private String totalAmount;
    private String amountInWords;
    private String signature;
    private String receiptNo;
    private String billType;
    private String paymentMode;
    private String paymentDetails;
    private String remarks;
    private String fileNo;
    private String depositerName;
    private String admBedNo;
    private String npcitransid;
    private String onlineTranId;
    private String paymentRefNo;
    private String paymentRefRemarks;
    private String originalReceiptNo;
    private String regNo;
    private String receiptDate;

    public String getReceiptDate() {
        return receiptDate;
    }

    public void setReceiptDate(String receiptDate) {
        this.receiptDate = receiptDate;
    }
	public String getRegNo() {
		return regNo;
	}
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public void setHospitalName(String hospitalName) {
		this.hospitalName = hospitalName;
	}
	public String getDeptNo() {
		return deptNo;
	}
	public void setDeptNo(String deptNo) {
		this.deptNo = deptNo;
	}
	public String getAccounts() {
		return accounts;
	}
	public void setAccounts(String accounts) {
		this.accounts = accounts;
	}
	public String getPatientName() {
		return patientName;
	}
	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}
	public String getPatientAge() {
		return patientAge;
	}
	public void setPatientAge(String patientAge) {
		this.patientAge = patientAge;
	}
	public String getPatientDetails() {
		return patientDetails;
	}
	public void setPatientDetails(String patientDetails) {
		this.patientDetails = patientDetails;
	}
	public List<ReceiptItem> getItems() {
		return items;
	}
	public void setItems(List<ReceiptItem> items) {
		this.items = items;
	}
	public String getPrintDate() {
		return printDate;
	}
	public void setPrintDate(String printDate) {
		this.printDate = printDate;
	}
	public String getPosInfo() {
		return posInfo;
	}
	public void setPosInfo(String posInfo) {
		this.posInfo = posInfo;
	}
	public String getTotalGst() {
		return totalGst;
	}
	public void setTotalGst(String totalGst) {
		this.totalGst = totalGst;
	}
	public String getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getAmountInWords() {
		return amountInWords;
	}
	public void setAmountInWords(String amountInWords) {
		this.amountInWords = amountInWords;
	}
	public String getSignature() {
		return signature;
	}
	public void setSignature(String signature) {
		this.signature = signature;
	}
	public String getReceiptNo() {
		return receiptNo;
	}
	public void setReceiptNo(String receiptNo) {
		this.receiptNo = receiptNo;
	}
	public String getBillType() {
		return billType;
	}
	public void setBillType(String billType) {
		this.billType = billType;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public String getPaymentDetails() {
		return paymentDetails;
	}
	public void setPaymentDetails(String paymentDetails) {
		this.paymentDetails = paymentDetails;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getFileNo() {
		return fileNo;
	}
	public void setFileNo(String fileNo) {
		this.fileNo = fileNo;
	}
	public String getDepositerName() {
		return depositerName;
	}
	public void setDepositerName(String depositerName) {
		this.depositerName = depositerName;
	}
	public String getAdmBedNo() {
		return admBedNo;
	}
	public void setAdmBedNo(String admBedNo) {
		this.admBedNo = admBedNo;
	}
	public String getNpcitransid() {
		return npcitransid;
	}
	public void setNpcitransid(String npcitransid) {
		this.npcitransid = npcitransid;
	}
	public String getOnlineTranId() {
		return onlineTranId;
	}
	public void setOnlineTranId(String onlineTranId) {
		this.onlineTranId = onlineTranId;
	}
	public String getPaymentRefNo() {
		return paymentRefNo;
	}
	public void setPaymentRefNo(String paymentRefNo) {
		this.paymentRefNo = paymentRefNo;
	}
	public String getPaymentRefRemarks() {
		return paymentRefRemarks;
	}
	public void setPaymentRefRemarks(String paymentRefRemarks) {
		this.paymentRefRemarks = paymentRefRemarks;
	}
	public String getOriginalReceiptNo() {
		return originalReceiptNo;
	}
	public void setOriginalReceiptNo(String originalReceiptNo) {
		this.originalReceiptNo = originalReceiptNo;
	}
    
    
}
