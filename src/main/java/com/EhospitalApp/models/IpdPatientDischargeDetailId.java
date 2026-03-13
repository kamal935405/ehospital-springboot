package com.EhospitalApp.models;



import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@SuppressWarnings("serial")
public class IpdPatientDischargeDetailId implements Serializable {
	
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
	@Override
	public int hashCode() {
		return Objects.hash(hospitalId, ipdAdmissionId, regNo);
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		IpdPatientDischargeDetailId other = (IpdPatientDischargeDetailId) obj;
		return Objects.equals(hospitalId, other.hospitalId) && Objects.equals(ipdAdmissionId, other.ipdAdmissionId)
				&& Objects.equals(regNo, other.regNo);
	}
	
	
	@Override
	public String toString() {
		return "IpdPatientDischargeDetailId [hospitalId=" + hospitalId + ", ipdAdmissionId=" + ipdAdmissionId
				+ ", regNo=" + regNo + "]";
	}

  
    
}
