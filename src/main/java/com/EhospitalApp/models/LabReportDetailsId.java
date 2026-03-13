package com.EhospitalApp.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class LabReportDetailsId implements Serializable {

    @Column(name = "report_id", nullable = false)
    private BigDecimal reportId;

    @Column(name = "report_year", nullable = false)
    private Integer reportYear;

    @Column(name = "daily_sample_no_str", nullable = false)
    private String dailySampleNoStr;

    @Column(name = "hospital_id", nullable = false)
    private Integer hospitalId;

    @Column(name = "uhid")
    private String uhid;

    public LabReportDetailsId() {}

    public LabReportDetailsId(BigDecimal reportId, Integer reportYear, String dailySampleNoStr, Integer hospitalId, String uhid) {
        this.reportId = reportId;
        this.reportYear = reportYear;
        this.dailySampleNoStr = dailySampleNoStr;
        this.hospitalId = hospitalId;
        this.uhid = uhid;
    }

    public BigDecimal getReportId() {
        return reportId;
    }

    public void setReportId(BigDecimal reportId) {
        this.reportId = reportId;
    }

    public Integer getReportYear() {
        return reportYear;
    }

    public void setReportYear(Integer reportYear) {
        this.reportYear = reportYear;
    }

    public String getDailySampleNoStr() {
        return dailySampleNoStr;
    }

    public void setDailySampleNoStr(String dailySampleNoStr) {
        this.dailySampleNoStr = dailySampleNoStr;
    }

    public Integer getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Integer hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getUhid() {
        return uhid;
    }

    public void setUhid(String uhid) {
        this.uhid = uhid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LabReportDetailsId)) return false;
        LabReportDetailsId that = (LabReportDetailsId) o;
        return Objects.equals(reportId, that.reportId) &&
               Objects.equals(reportYear, that.reportYear) &&
               Objects.equals(dailySampleNoStr, that.dailySampleNoStr) &&
               Objects.equals(hospitalId, that.hospitalId) &&
               Objects.equals(uhid, that.uhid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reportId, reportYear, dailySampleNoStr, hospitalId, uhid);
    }
}
