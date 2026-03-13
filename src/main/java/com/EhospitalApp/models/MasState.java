package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mas_state", schema = "public")
public class MasState {

    @Id
    @Column(name = "scode", nullable = false)
    private Integer scode;

    @Column(name = "sname", length = 50)
    private String sname;

    @Column(name = "country_code", nullable = false)
    private Integer countryCode = 91;

    @Column(name = "is_active")
    private Integer isActive = 1;

    @Column(name = "entry_os", length = 20)
    private String entryOs;

    @Column(name = "entry_os_version", length = 20)
    private String entryOsVersion;

    @Column(name = "entry_browser_name", length = 20)
    private String entryBrowserName;

    @Column(name = "entry_browser_ver", length = 20)
    private String entryBrowserVer;

    @Column(name = "created_by")
    private Integer createdBy;

    @Column(name = "created_from", length = 20)
    private String createdFrom;

    @Column(name = "created_on")
    private LocalDateTime createdOn;

    @Column(name = "updated_by")
    private Integer updatedBy;

    @Column(name = "updated_from", length = 20)
    private String updatedFrom;

    @Column(name = "updated_on")
    private LocalDateTime updatedOn;

    // Constructors
    public MasState() {
    }

    public MasState(Integer scode) {
        this.scode = scode;
    }

    // Getters and Setters
    public Integer getScode() {
        return scode;
    }

    public void setScode(Integer scode) {
        this.scode = scode;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public Integer getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(Integer countryCode) {
        this.countryCode = countryCode;
    }

    public Integer getIsActive() {
        return isActive;
    }

    public void setIsActive(Integer isActive) {
        this.isActive = isActive;
    }

    public String getEntryOs() {
        return entryOs;
    }

    public void setEntryOs(String entryOs) {
        this.entryOs = entryOs;
    }

    public String getEntryOsVersion() {
        return entryOsVersion;
    }

    public void setEntryOsVersion(String entryOsVersion) {
        this.entryOsVersion = entryOsVersion;
    }

    public String getEntryBrowserName() {
        return entryBrowserName;
    }

    public void setEntryBrowserName(String entryBrowserName) {
        this.entryBrowserName = entryBrowserName;
    }

    public String getEntryBrowserVer() {
        return entryBrowserVer;
    }

    public void setEntryBrowserVer(String entryBrowserVer) {
        this.entryBrowserVer = entryBrowserVer;
    }

    public Integer getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Integer createdBy) {
        this.createdBy = createdBy;
    }

    public String getCreatedFrom() {
        return createdFrom;
    }

    public void setCreatedFrom(String createdFrom) {
        this.createdFrom = createdFrom;
    }

    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    public Integer getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Integer updatedBy) {
        this.updatedBy = updatedBy;
    }

    public String getUpdatedFrom() {
        return updatedFrom;
    }

    public void setUpdatedFrom(String updatedFrom) {
        this.updatedFrom = updatedFrom;
    }

    public LocalDateTime getUpdatedOn() {
        return updatedOn;
    }

    public void setUpdatedOn(LocalDateTime updatedOn) {
        this.updatedOn = updatedOn;
    }

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MasState masState = (MasState) o;
        return scode.equals(masState.scode);
    }

    @Override
    public int hashCode() {
        return scode.hashCode();
    }

    // toString
    @Override
    public String toString() {
        return "MasState{" +
                "scode=" + scode +
                ", sname='" + sname + '\'' +
                ", countryCode=" + countryCode +
                ", isActive=" + isActive +
                '}';
    }
}
