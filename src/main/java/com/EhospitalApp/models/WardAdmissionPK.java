package com.EhospitalApp.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class WardAdmissionPK implements Serializable {
    private Integer hospitalId;
    private String regNo;	
    private Long ipdAdmissionId;
    private LocalDateTime admissionDate;
    private LocalTime admissionTime;

    public WardAdmissionPK() {
    }

    public WardAdmissionPK(Integer hospitalId, String regNo, Long ipdAdmissionId, LocalDateTime admissionDate, LocalTime admissionTime) {
        this.hospitalId = hospitalId;
        this.regNo = regNo;
        this.ipdAdmissionId = ipdAdmissionId;
        this.admissionDate = admissionDate;
        this.admissionTime = admissionTime;
    }

    // Getters and Setters
    public Integer getHospitalId() { return hospitalId; }
    public void setHospitalId(Integer hospitalId) { this.hospitalId = hospitalId; }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }

    public Long getIpdAdmissionId() { return ipdAdmissionId; }
    public void setIpdAdmissionId(Long ipdAdmissionId) { this.ipdAdmissionId = ipdAdmissionId; }

    public LocalDateTime getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(LocalDateTime admissionDate) { this.admissionDate = admissionDate; }

    public LocalTime getAdmissionTime() { return admissionTime; }
    public void setAdmissionTime(LocalTime admissionTime) { this.admissionTime = admissionTime; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WardAdmissionPK)) return false;
        WardAdmissionPK that = (WardAdmissionPK) o;
        return Objects.equals(hospitalId, that.hospitalId) &&
               Objects.equals(regNo, that.regNo) &&
               Objects.equals(ipdAdmissionId, that.ipdAdmissionId) &&
               Objects.equals(admissionDate, that.admissionDate) &&
               Objects.equals(admissionTime, that.admissionTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hospitalId, regNo, ipdAdmissionId, admissionDate, admissionTime);
    }
}