package com.EhospitalApp.dto;

public class InvestigationChargeDTO {

	private String testName;
	private String subTestName;
	private Double charge;
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public String getSubTestName() {
		return subTestName;
	}
	public void setSubTestName(String subTestName) {
		this.subTestName = subTestName;
	}
	public Double getCharge() {
		return charge;
	}
	public void setCharge(Double charge) {
		this.charge = charge;
	}
	public InvestigationChargeDTO(String testName, String subTestName, Double charge) {
		super();
		this.testName = testName;
		this.subTestName = subTestName;
		this.charge = charge;
	}
	public InvestigationChargeDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
