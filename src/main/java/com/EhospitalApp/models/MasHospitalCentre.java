package com.EhospitalApp.models;


import jakarta.persistence.*;

@Entity
@Table(name = "mas_hospital_centre", schema = "public")
public class MasHospitalCentre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "centre_id")
    private Integer centreId;

    @Column(name = "centre_name")
    private String centreName;

    @Column(name = "hospital_id")
    private Integer hospitalId;

    // Getters and Setters
    public Integer getCentreId() {
        return centreId;
    }

    public void setCentreId(Integer centreId) {
        this.centreId = centreId;
    }

    public String getCentreName() {
        return centreName;
    }

    public void setCentreName(String centreName) {
        this.centreName = centreName;
    }

    public Integer getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Integer hospitalId) {
        this.hospitalId = hospitalId;
    }
}

