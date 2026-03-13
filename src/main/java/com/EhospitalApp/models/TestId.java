package com.EhospitalApp.models;

import java.io.Serializable;

public class TestId implements Serializable {
	
	 private Integer testId;
	    
	 private Integer hospitalId;

	public Integer getTestId() {
		return testId;
	}

	public void setTestId(Integer testId) {
		this.testId = testId;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public TestId(Integer testId, Integer hospitalId) {
		super();
		this.testId = testId;
		this.hospitalId = hospitalId;
	}

	public TestId() {
		super();
		// TODO Auto-generated constructor stub
	}
	 
	 
	 

}
