package com.EhospitalApp.models;

import java.io.Serializable;
import java.util.Objects;

public class MasDepartmentClinicId implements Serializable {

    private Integer deptId;
    private Integer hospitalId;

    public MasDepartmentClinicId() {
    }

    public MasDepartmentClinicId(Integer deptId, Integer hospitalId) {
        this.deptId = deptId;
        this.hospitalId = hospitalId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MasDepartmentClinicId that = (MasDepartmentClinicId) o;
        return Objects.equals(deptId, that.deptId) &&
               Objects.equals(hospitalId, that.hospitalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(deptId, hospitalId);
    }
}
