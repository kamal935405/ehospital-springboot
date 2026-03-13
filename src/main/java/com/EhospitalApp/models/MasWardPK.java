package com.EhospitalApp.models;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

public class MasWardPK implements Serializable{
	
	private Integer hospitalId;
    private BigDecimal wardId;

    public MasWardPK() {}

    public MasWardPK(Integer hospitalId, BigDecimal wardId) {
        this.hospitalId = hospitalId;
        this.wardId = wardId;
    }

    // equals and hashCode

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MasWardPK)) return false;
        MasWardPK that = (MasWardPK) o;
        return Objects.equals(hospitalId, that.hospitalId) &&
               Objects.equals(wardId, that.wardId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hospitalId, wardId);
    }

}
