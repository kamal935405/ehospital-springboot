package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "ipd_patient_basic_detail", schema = "public")
public class IpdPatientBasicDetail {

    @EmbeddedId
    private IpdPatientBasicDetailId id;

    @Column(name = "guardian_name", length = 200)
    private String guardianName;

    @Column(name = "guardian_relation", length = 20)
    private String guardianRelation;

    @Column(name = "age_yy")
    private Integer ageYy;

    @Column(name = "age_month")
    private Integer ageMonth;

    @Column(name = "age_day")
    private Integer ageDay;

    @Column(name = "age_hour")
    private Integer ageHour;

    @Column(name = "marital_status", length = 1)
    private String maritalStatus;

    @Column(name = "cast_id", nullable = false)
    private Integer castId;

    @Column(name = "occupation", length = 100)
    private String occupation;

    @Column(name = "birth_date")
    private OffsetDateTime birthDate;

    @Column(name = "pat_address", length = 250)
    private String patAddress;

    @Column(name = "pat_locality", length = 50)
    private String patLocality;

    @Column(name = "pat_city", length = 50)
    private String patCity;

    @Column(name = "pat_po", length = 50)
    private String patPo;

    @Column(name = "pat_pin", length = 6)
    private String patPin;

    @Column(name = "pat_district", length = 50)
    private String patDistrict;

    @Column(name = "pat_state")
    private Integer patState;

    @Column(name = "pat_police", length = 30)
    private String patPolice;

    @Column(name = "pat_telephone", length = 30)
    private String patTelephone;

    @Column(name = "relative_name", length = 150)
    private String relativeName;

    @Column(name = "relative_addr", length = 254)
    private String relativeAddr;

    @Column(name = "rel_telephone", length = 30)
    private String relTelephone;

    @Column(name = "unknown_patient", length = 1, nullable = false)
    private String unknownPatient;

    @Column(name = "minor", length = 1)
    private String minor;

    @Column(name = "userid", length = 50)
    private String userid;

    @Column(name = "race_id")
    private Integer raceId;

    @Column(name = "relative_email", length = 50)
    private String relativeEmail;

    @Column(name = "pat_email", length = 50)
    private String patEmail;

    @Column(name = "p_citizenship", nullable = false)
    private Integer pCitizenship = 0;

    // Getters and Setters
    public IpdPatientBasicDetailId getId() { return id; }
    public void setId(IpdPatientBasicDetailId id) { this.id = id; }

    public String getGuardianName() { return guardianName; }
    public void setGuardianName(String guardianName) { this.guardianName = guardianName; }

    public String getGuardianRelation() { return guardianRelation; }
    public void setGuardianRelation(String guardianRelation) { this.guardianRelation = guardianRelation; }

    public Integer getAgeYy() { return ageYy; }
    public void setAgeYy(Integer ageYy) { this.ageYy = ageYy; }

    public Integer getAgeMonth() { return ageMonth; }
    public void setAgeMonth(Integer ageMonth) { this.ageMonth = ageMonth; }

    public Integer getAgeDay() { return ageDay; }
    public void setAgeDay(Integer ageDay) { this.ageDay = ageDay; }

    public Integer getAgeHour() { return ageHour; }
    public void setAgeHour(Integer ageHour) { this.ageHour = ageHour; }

    public String getMaritalStatus() { return maritalStatus; }
    public void setMaritalStatus(String maritalStatus) { this.maritalStatus = maritalStatus; }

    public Integer getCastId() { return castId; }
    public void setCastId(Integer castId) { this.castId = castId; }

    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }

    public OffsetDateTime getBirthDate() { return birthDate; }
    public void setBirthDate(OffsetDateTime birthDate) { this.birthDate = birthDate; }

    public String getPatAddress() { return patAddress; }
    public void setPatAddress(String patAddress) { this.patAddress = patAddress; }

    public String getPatLocality() { return patLocality; }
    public void setPatLocality(String patLocality) { this.patLocality = patLocality; }

    public String getPatCity() { return patCity; }
    public void setPatCity(String patCity) { this.patCity = patCity; }

    public String getPatPo() { return patPo; }
    public void setPatPo(String patPo) { this.patPo = patPo; }

    public String getPatPin() { return patPin; }
    public void setPatPin(String patPin) { this.patPin = patPin; }

    public String getPatDistrict() { return patDistrict; }
    public void setPatDistrict(String patDistrict) { this.patDistrict = patDistrict; }

    public Integer getPatState() { return patState; }
    public void setPatState(Integer patState) { this.patState = patState; }

    public String getPatPolice() { return patPolice; }
    public void setPatPolice(String patPolice) { this.patPolice = patPolice; }

    public String getPatTelephone() { return patTelephone; }
    public void setPatTelephone(String patTelephone) { this.patTelephone = patTelephone; }

    public String getRelativeName() { return relativeName; }
    public void setRelativeName(String relativeName) { this.relativeName = relativeName; }

    public String getRelativeAddr() { return relativeAddr; }
    public void setRelativeAddr(String relativeAddr) { this.relativeAddr = relativeAddr; }

    public String getRelTelephone() { return relTelephone; }
    public void setRelTelephone(String relTelephone) { this.relTelephone = relTelephone; }

    public String getUnknownPatient() { return unknownPatient; }
    public void setUnknownPatient(String unknownPatient) { this.unknownPatient = unknownPatient; }

    public String getMinor() { return minor; }
    public void setMinor(String minor) { this.minor = minor; }

    public String getUserid() { return userid; }
    public void setUserid(String userid) { this.userid = userid; }

    public Integer getRaceId() { return raceId; }
    public void setRaceId(Integer raceId) { this.raceId = raceId; }

    public String getRelativeEmail() { return relativeEmail; }
    public void setRelativeEmail(String relativeEmail) { this.relativeEmail = relativeEmail; }

    public String getPatEmail() { return patEmail; }
    public void setPatEmail(String patEmail) { this.patEmail = patEmail; }

    public Integer getpCitizenship() { return pCitizenship; }
    public void setpCitizenship(Integer pCitizenship) { this.pCitizenship = pCitizenship; }
}
