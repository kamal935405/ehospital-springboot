package com.EhospitalApp.models;
import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.Objects;

@Embeddable
public class MasSubtestChargeId implements Serializable {

    @Column(name = "test_id")
    private Integer testId;

    @Column(name = "sub_test_id")
    private Integer subTestId;

    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "p_cat_id")
    private Integer pCatId;

    @Column(name = "p_sub_cat_id")
    private Integer pSubCatId;

    public MasSubtestChargeId() {}

    public MasSubtestChargeId(Integer testId, Integer subTestId, Integer hospitalId,
                              Integer pCatId, Integer pSubCatId) {
        this.testId = testId;
        this.subTestId = subTestId;
        this.hospitalId = hospitalId;
        this.pCatId = pCatId;
        this.pSubCatId = pSubCatId;
    }

    // getters and setters

    public Integer getTestId() { return testId; }
    public void setTestId(Integer testId) { this.testId = testId; }

    public Integer getSubTestId() { return subTestId; }
    public void setSubTestId(Integer subTestId) { this.subTestId = subTestId; }

    public Integer getHospitalId() { return hospitalId; }
    public void setHospitalId(Integer hospitalId) { this.hospitalId = hospitalId; }

    public Integer getPCatId() { return pCatId; }
    public void setPCatId(Integer pCatId) { this.pCatId = pCatId; }

    public Integer getPSubCatId() { return pSubCatId; }
    public void setPSubCatId(Integer pSubCatId) { this.pSubCatId = pSubCatId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MasSubtestChargeId)) return false;
        MasSubtestChargeId that = (MasSubtestChargeId) o;
        return Objects.equals(testId, that.testId) &&
               Objects.equals(subTestId, that.subTestId) &&
               Objects.equals(hospitalId, that.hospitalId) &&
               Objects.equals(pCatId, that.pCatId) &&
               Objects.equals(pSubCatId, that.pSubCatId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(testId, subTestId, hospitalId, pCatId, pSubCatId);
    }
}
