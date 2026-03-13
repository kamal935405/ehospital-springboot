package com.EhospitalApp.models;

import java.io.Serializable;
import java.math.BigDecimal;

public class IpdPatientAdmissionDetailPK implements Serializable{
	
	private Integer hospitalId;
    private BigDecimal ipdAdmissionId;
    private String regNo;
	public Integer getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}
	public BigDecimal getIpdAdmissionId() {
		return ipdAdmissionId;
	}
	public void setIpdAdmissionId(BigDecimal ipdAdmissionId) {
		this.ipdAdmissionId = ipdAdmissionId;
	}
	public String getRegNo() {
		return regNo;
	}
	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}
    
    

}
