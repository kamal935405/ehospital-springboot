package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Embeddable
public class IpdPatientBasicDetailId implements Serializable {

    @Column(name = "hospital_id", nullable = false)
    private Integer hospitalId;

    @Column(name = "reg_no", nullable = false, length = 50)
    private String regNo;

    @Column(name = "ipd_admission_id", nullable = false, precision = 18, scale = 0)
    private BigDecimal ipdAdmissionId;

    public IpdPatientBasicDetailId() {}

    public IpdPatientBasicDetailId(Integer hospitalId, String regNo, BigDecimal ipdAdmissionId) {
        this.hospitalId = hospitalId;
        this.regNo = regNo;
        this.ipdAdmissionId = ipdAdmissionId;
    }

    // Getters & Setters
    public Integer getHospitalId() { return hospitalId; }
    public void setHospitalId(Integer hospitalId) { this.hospitalId = hospitalId; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public BigDecimal getIpdAdmissionId() { return ipdAdmissionId; }
    public void setIpdAdmissionId(BigDecimal ipdAdmissionId) { this.ipdAdmissionId = ipdAdmissionId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IpdPatientBasicDetailId)) return false;
        IpdPatientBasicDetailId that = (IpdPatientBasicDetailId) o;
        return Objects.equals(hospitalId, that.hospitalId) &&
               Objects.equals(regNo, that.regNo) &&
               Objects.equals(ipdAdmissionId, that.ipdAdmissionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hospitalId, regNo, ipdAdmissionId);
    }
}
