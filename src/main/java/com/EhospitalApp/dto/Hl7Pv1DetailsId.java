package com.EhospitalApp.dto;
import java.io.Serializable;


public class Hl7Pv1DetailsId implements Serializable {
    
	
	private String hospitalId;
    private String regdNo;
    private String admissionId;
	public String getHospitalId() {
		return hospitalId;
	}
	public void setHospitalId(String hospitalId) {
		this.hospitalId = hospitalId;
	}
	public String getRegdNo() {
		return regdNo;
	}
	public void setRegdNo(String regdNo) {
		this.regdNo = regdNo;
	}
	public String getAdmissionId() {
		return admissionId;
	}
	public void setAdmissionId(String admissionId) {
		this.admissionId = admissionId;
	}
    
    
    
    
}
