package com.EhospitalApp.models;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class MasSubtestId implements Serializable {

	@Column(name = "test_id")
	private Integer testId;

	@Column(name = "sub_test_id")
	private Integer subTestId;

	@Column(name = "hospital_id")
	private Integer hospitalId;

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

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public MasSubtestId() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MasSubtestId(Integer testId, Integer subTestId, Integer hospitalId) {
		super();
		this.testId = testId;
		this.subTestId = subTestId;
		this.hospitalId = hospitalId;
	}
	
	
	

}
