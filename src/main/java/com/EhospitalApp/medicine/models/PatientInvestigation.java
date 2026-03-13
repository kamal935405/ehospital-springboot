package com.EhospitalApp.medicine.models;

import java.time.LocalDateTime;
import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "patient_investigation")
public class PatientInvestigation {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "invest_testname")
	private String investTestname;

	@Column(name = "invest_subtestname")
	private String investSubtestname;
	

	@Column(name = "test_id")
	private Integer testId;

	@Column(name = "subtest_id")
	private Integer subtestId;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "prescription_id")
	@JsonBackReference
	private PatientPrescriptionFinal prescription;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	

	/*
	 * public String getInvestTestname() { return investTestname; }
	 * 
	 * public void setInvestTestname(String investTestname) { this.investTestname =
	 * investTestname; }
	 */
	
	
	

	public String getInvestSubtestname() {
		return investSubtestname;
	}

	public String getInvestTestname() {
		return investTestname;
	}

	public void setInvestTestname(String investTestname) {
		this.investTestname = investTestname;
	}

	public Integer getTestId() {
		return testId;
	}

	public void setTestId(Integer testId) {
		this.testId = testId;
	}

	public Integer getSubtestId() {
		return subtestId;
	}

	public void setSubtestId(Integer subtestId) {
		this.subtestId = subtestId;
	}

	public void setInvestSubtestname(String investSubtestname) {
		this.investSubtestname = investSubtestname;
	}

	public PatientPrescriptionFinal getPrescription() {
		return prescription;
	}

	public void setPrescription(PatientPrescriptionFinal prescription) {
		this.prescription = prescription;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	


	public PatientInvestigation(Integer id, String investTestname, String investSubtestname, Integer testId,
			Integer subtestId, PatientPrescriptionFinal prescription, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.investTestname = investTestname;
		this.investSubtestname = investSubtestname;
		this.testId = testId;
		this.subtestId = subtestId;
		this.prescription = prescription;
		this.createdAt = createdAt;
	}

	public PatientInvestigation() {
		super();
	}

}
