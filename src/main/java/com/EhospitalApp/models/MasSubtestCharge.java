package com.EhospitalApp.models;

import jakarta.persistence.*;

@Entity
@Table(name = "mas_subtest_charge", schema = "public")
public class MasSubtestCharge {

    @EmbeddedId
    private MasSubtestChargeId id;

    @Column(name = "sub_test_charge")
    private Double subTestCharge;

    @Column(name = "discount")
    private Double discount = 0.0;

    @Column(name = "initial_cost")
    private Double initialCost = 0.0;

    @Column(name = "is_free")
    private Integer isFree = 0;

    @Column(name = "is_fixed")
    private Integer isFixed = 0;

    @Column(name = "gst_percentage")
    private Double gstPercentage = 0.0;

    public MasSubtestCharge() {}

    public MasSubtestChargeId getId() {
        return id;
    }

    public void setId(MasSubtestChargeId id) {
        this.id = id;
    }

    public Double getSubTestCharge() {
        return subTestCharge;
    }

    public void setSubTestCharge(Double subTestCharge) {
        this.subTestCharge = subTestCharge;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    public Double getInitialCost() {
        return initialCost;
    }

    public void setInitialCost(Double initialCost) {
        this.initialCost = initialCost;
    }

    public Integer getIsFree() {
        return isFree;
    }

    public void setIsFree(Integer isFree) {
        this.isFree = isFree;
    }

    public Integer getIsFixed() {
        return isFixed;
    }

    public void setIsFixed(Integer isFixed) {
        this.isFixed = isFixed;
    }

    public Double getGstPercentage() {
        return gstPercentage;
    }

    public void setGstPercentage(Double gstPercentage) {
        this.gstPercentage = gstPercentage;
    }
}
