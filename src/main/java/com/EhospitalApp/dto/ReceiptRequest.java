package com.EhospitalApp.dto;

import java.math.BigDecimal;

public class ReceiptRequest {

    private BigDecimal receiptNo;
    private Integer receiptYear;
    private Integer hospitalId;
    private String cashBook;
    private boolean archive;
    private String patType;
    private String oriDup;
    private String bType;
    
    
	
	public BigDecimal getReceiptNo() {
		return receiptNo;
	}
	public void setReceiptNo(BigDecimal receiptNo) {
		this.receiptNo = receiptNo;
	}
	public Integer getReceiptYear() {
		return receiptYear;
	}
	public void setReceiptYear(Integer receiptYear) {
		this.receiptYear = receiptYear;
	}
	public Integer getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}
	public String getCashBook() {
		return cashBook;
	}
	public void setCashBook(String cashBook) {
		this.cashBook = cashBook;
	}
	public boolean isArchive() {
		return archive;
	}
	public void setArchive(boolean archive) {
		this.archive = archive;
	}
	public String getPatType() {
		return patType;
	}
	public void setPatType(String patType) {
		this.patType = patType;
	}
	public String getOriDup() {
		return oriDup;
	}
	public void setOriDup(String oriDup) {
		this.oriDup = oriDup;
	}
	public String getbType() {
		return bType;
	}
	public void setbType(String bType) {
		this.bType = bType;
	}
    
    
    
}
