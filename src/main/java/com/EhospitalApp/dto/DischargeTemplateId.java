package com.EhospitalApp.dto;


import java.io.Serializable;
import java.util.Objects;

@SuppressWarnings("serial")
public class DischargeTemplateId implements Serializable {
    private Integer templateId;
    private Integer hospitalId;

    public DischargeTemplateId() {}

    public DischargeTemplateId(Integer templateId, Integer hospitalId) {
        this.templateId = templateId;
        this.hospitalId = hospitalId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DischargeTemplateId that = (DischargeTemplateId) o;
        return Objects.equals(templateId, that.templateId) &&
                Objects.equals(hospitalId, that.hospitalId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(templateId, hospitalId);
    }
}
