package com.EhospitalApp.models;


import java.io.Serializable;
import java.util.Objects;

public class CasualtyRegistrationId implements Serializable {

    private Integer hospitalId;
    private String regNo;

    public CasualtyRegistrationId() {}

    public CasualtyRegistrationId(Integer hospitalId, String regNo) {
        this.hospitalId = hospitalId;
        this.regNo = regNo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CasualtyRegistrationId)) return false;
        CasualtyRegistrationId that = (CasualtyRegistrationId) o;
        return Objects.equals(hospitalId, that.hospitalId) &&
               Objects.equals(regNo, that.regNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hospitalId, regNo);
    }
}
