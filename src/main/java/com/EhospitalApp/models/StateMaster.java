package com.EhospitalApp.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "state_master")
public class StateMaster {

	@Id
	@Column(name = "sno")
	private Integer sno;

	@Column(name = "state_lgd_code")
	private Integer stateLgdCode;

	@Column(name = "state_name")
	private String stateName;

	@Column(name = "state_or_ut")
	private String stateOrUt;

	public Integer getSno() {
		return sno;
	}

	public void setSno(Integer sno) {
		this.sno = sno;
	}

	public Integer getStateLgdCode() {
		return stateLgdCode;
	}

	public void setStateLgdCode(Integer stateLgdCode) {
		this.stateLgdCode = stateLgdCode;
	}

	public String getStateName() {
		return stateName;
	}

	public void setStateName(String stateName) {
		this.stateName = stateName;
	}

	public String getStateOrUt() {
		return stateOrUt;
	}

	public void setStateOrUt(String stateOrUt) {
		this.stateOrUt = stateOrUt;
	}

	public StateMaster(Integer sno, Integer stateLgdCode, String stateName, String stateOrUt) {
		super();
		this.sno = sno;
		this.stateLgdCode = stateLgdCode;
		this.stateName = stateName;
		this.stateOrUt = stateOrUt;
	}

	public StateMaster() {
		super();
		// TODO Auto-generated constructor stub
	}

}
