package com.EhospitalApp.models;

import java.io.Serializable;
import java.math.BigDecimal;

public class BillDetailsId implements Serializable {

	private BigDecimal billNo;
	private Integer billYear;
	private Integer testId;
	private Integer subTestId;
	private BigDecimal requisitionId;
	private Integer requisitionYear;
	public BigDecimal getBillNo() {
		return billNo;
	}
	public void setBillNo(BigDecimal billNo) {
		this.billNo = billNo;
	}
	public Integer getBillYear() {
		return billYear;
	}
	public void setBillYear(Integer billYear) {
		this.billYear = billYear;
	}
	public Integer getTestId() {
		return testId;
	}
	public void setTestId(Integer testId) {
		this.testId = testId;
	}
	public Integer getSubTestId() {
		return subTestId;
	}
	public void setSubTestId(Integer subTestId) {
		this.subTestId = subTestId;
	}
	public BigDecimal getRequisitionId() {
		return requisitionId;
	}
	public void setRequisitionId(BigDecimal requisitionId) {
		this.requisitionId = requisitionId;
	}
	public Integer getRequisitionYear() {
		return requisitionYear;
	}
	public void setRequisitionYear(Integer requisitionYear) {
		this.requisitionYear = requisitionYear;
	}
	public BillDetailsId(BigDecimal billNo, Integer billYear, Integer testId, Integer subTestId,
			BigDecimal requisitionId, Integer requisitionYear) {
		super();
		this.billNo = billNo;
		this.billYear = billYear;
		this.testId = testId;
		this.subTestId = subTestId;
		this.requisitionId = requisitionId;
		this.requisitionYear = requisitionYear;
	}
	public BillDetailsId() {
		super();
	}
	
	

}
