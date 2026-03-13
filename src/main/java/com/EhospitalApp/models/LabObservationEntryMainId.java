package com.EhospitalApp.models;


import java.io.Serializable;
import java.math.BigDecimal;
import jakarta.persistence.*;


public class LabObservationEntryMainId implements Serializable{
	
	
	@Column(name = "slno", nullable = false)
    private BigDecimal slno;

    @Column(name = "sl_year", nullable = false)
    private Integer slYear;

    @Column(name = "revision_id", nullable = false)
    private Integer revisionId;

    @Column(name = "hospital_id", nullable = false)
    private Integer hospitalId;

    // Getters, setters, equals, hashCode

    public LabObservationEntryMainId() {}

    public LabObservationEntryMainId(BigDecimal slno, Integer slYear, Integer revisionId, Integer hospitalId) {
        this.slno = slno;
        this.slYear = slYear;
        this.revisionId = revisionId;
        this.hospitalId = hospitalId;
    }

    public BigDecimal getSlno() {
        return slno;
    }

    public void setSlno(BigDecimal slno) {
        this.slno = slno;
    }

    public Integer getSlYear() {
        return slYear;
    }

    public void setSlYear(Integer slYear) {
        this.slYear = slYear;
    }

    public Integer getRevisionId() {
        return revisionId;
    }

    public void setRevisionId(Integer revisionId) {
        this.revisionId = revisionId;
    }

    public Integer getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Integer hospitalId) {
        this.hospitalId = hospitalId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LabObservationEntryMainId)) return false;
        LabObservationEntryMainId that = (LabObservationEntryMainId) o;
        return slno.equals(that.slno) &&
                slYear.equals(that.slYear) &&
                revisionId.equals(that.revisionId) &&
                hospitalId.equals(that.hospitalId);
    }

    @Override
    public int hashCode() {
        int result = slno.hashCode();
        result = 31 * result + slYear.hashCode();
        result = 31 * result + revisionId.hashCode();
        result = 31 * result + hospitalId.hashCode();
        return result;
    }

}
