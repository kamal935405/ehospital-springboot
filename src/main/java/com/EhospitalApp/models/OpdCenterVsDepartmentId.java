package com.EhospitalApp.models;
import java.io.Serializable;
import java.util.Objects;

public class OpdCenterVsDepartmentId implements Serializable {

    private Integer centreId;
    private Integer deptId;

    public OpdCenterVsDepartmentId() {}

    public OpdCenterVsDepartmentId(Integer centreId, Integer deptId) {
        this.centreId = centreId;
        this.deptId = deptId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OpdCenterVsDepartmentId)) return false;
        OpdCenterVsDepartmentId that = (OpdCenterVsDepartmentId) o;
        return Objects.equals(centreId, that.centreId) &&
               Objects.equals(deptId, that.deptId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(centreId, deptId);
    }
}
