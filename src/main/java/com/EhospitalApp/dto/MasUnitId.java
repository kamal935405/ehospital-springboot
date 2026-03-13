package com.EhospitalApp.dto;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class MasUnitId implements Serializable {

    @Column(name = "hospitalid")
    private Integer hospitalId;

    @Column(name = "unit_id")
    private Integer unitId;

    public MasUnitId() {}

    public MasUnitId(Integer hospitalId, Integer unitId) {
        this.hospitalId = hospitalId;
        this.unitId = unitId;
    }

    public Integer getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Integer hospitalId) {
        this.hospitalId = hospitalId;
    }

    public Integer getUnitId() {
        return unitId;
    }

    public void setUnitId(Integer unitId) {
        this.unitId = unitId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MasUnitId)) return false;
        MasUnitId that = (MasUnitId) o;
        return Objects.equals(hospitalId, that.hospitalId) &&
               Objects.equals(unitId, that.unitId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hospitalId, unitId);
    }
    
    
}

