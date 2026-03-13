package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.OffsetTime;

@Entity
@Table(name = "casualty_registration", schema = "public")
@IdClass(CasualtyRegistrationId.class)
public class CasualtyRegistration {

    @Id
    @Column(name = "hospital_id", nullable = false)
    private Integer hospitalId;

    @Id
    @Column(name = "reg_no", length = 25, nullable = false)
    private String regNo;

    @Column(name = "slno")
    private BigDecimal slNo;

    @Column(name = "sl_year")
    private Integer slYear;

    @Column(name = "mlc", length = 1)
    private String mlc;

    @Column(name = "unknown_yn", length = 1)
    private String unknownYn;

    @Column(name = "unknown_updated_yn", length = 1)
    private String unknownUpdatedYn;

    @Column(name = "p_fname", length = 150)
    private String pFname;

    @Column(name = "p_mname", length = 150)
    private String pMname;

    @Column(name = "p_lname", length = 150)
    private String pLname;

    @Column(name = "age_in_day")
    private Integer ageInDay;

    @Column(name = "age_in_month")
    private Integer ageInMonth;

    @Column(name = "age_in_year")
    private Integer ageInYear;

    @Column(name = "p_dob")
    private LocalDate pDob;

    @Column(name = "p_sex")
    private Integer pSex;

    @Column(name = "child", length = 1)
    private String child;

    @Column(name = "guardian_relation")
    private String guardianRelation;

    @Column(name = "guardian_name", length = 150)
    private String guardianName;

    @Column(name = "p_address", length = 200)
    private String pAddress;

    @Column(name = "country")
    private Integer country;

    @Column(name = "state_code")
    private Integer stateCode;

    @Column(name = "city")
    private String city;

    @Column(name = "pin", length = 6)
    private String pin;

    @Column(name = "house_phone")
    private String housePhone;

    @Column(name = "office_phone")
    private String officePhone;

    @Column(name = "email_id")
    private String emailId;

    @Column(name = "ref_from_yn", length = 1)
    private String refFromYn;

    @Column(name = "ref_otherhospitalname")
    private String refOtherHospitalName;

    @Column(name = "ref_dept")
    private String refDept;

    @Column(name = "ref_date")
    private LocalDate refDate;

    @Column(name = "ref_reg_no")
    private String refRegNo;

    @Column(name = "prov_diagnosis")
    private String provDiagnosis;

    @Column(name = "observation")
    private String observation;

    @Column(name = "observation_time")
    private String observationTime;

    @Column(name = "brdeath")
    private String brDeath;

    @Column(name = "referdept")
    private String referDept;

    @Column(name = "lama")
    private String lama;

    @Column(name = "absconding")
    private String absconding;

    @Column(name = "reg_date")
    private LocalDate regDate;

    @Column(name = "reg_time")
    private OffsetTime regTime;

    @Column(name = "ent_time")
    private OffsetTime entTime;

    @Column(name = "ent_user")
    private Integer entUser;

    @Column(name = "daily_slno")
    private BigDecimal dailySlNo;

    @Column(name = "race_id")
    private Integer raceId;

    @Column(name = "registration_time")
    private String registrationTime;

    @Column(name = "occupation")
    private String occupation;

    @Column(name = "brought_by")
    private String broughtBy;

    @Column(name = "ps")
    private String ps;

    @Column(name = "symptoms")
    private String symptoms;

    @Column(name = "attending_physician_id")
    private Integer attendingPhysicianId;

    @Column(name = "discharge_type")
    private String dischargeType;

    @Column(name = "discharge_date")
    private LocalDate dischargeDate;

    @Column(name = "discharge_time")
    private String dischargeTime;

    @Column(name = "father_name")
    private String fatherName;

    @Column(name = "mother_name")
    private String motherName;

    @Column(name = "case_history")
    private String caseHistory;

    @Column(name = "consent")
    private String consent;

    @Column(name = "marks_of_identification")
    private String marksOfIdentification;

    @Column(name = "local_examination")
    private String localExamination;

    @Column(name = "treatment_given")
    private String treatmentGiven;

    @Column(name = "ipd_admission_id")
    private BigDecimal ipdAdmissionId;

    @Column(name = "ipd_admission_date")
    private OffsetDateTime ipdAdmissionDate;

    @Column(name = "brought_death")
    private String broughtDeath;

    @Column(name = "is_death")
    private String isDeath;

    @Column(name = "ipd_refer")
    private String ipdRefer;

    @Column(name = "first_mlc_no")
    private String firstMlcNo;

    @Column(name = "mlc_no")
    private String mlcNo;

    @Column(name = "is_cec")
    private String isCec;

    @Column(name = "dept_reg_no")
    private BigDecimal deptRegNo;

    @Column(name = "last_updated_name")
    private String lastUpdatedName;

    @Column(name = "last_updated_address")
    private String lastUpdatedAddress;

    @Column(name = "last_updated_guardian_relation_name")
    private String lastUpdatedGuardianRelationName;

    @Column(name = "last_updation_date")
    private OffsetDateTime lastUpdationDate;

    @Column(name = "last_updation_by")
    private Integer lastUpdationBy;

    @Column(name = "dept_id")
    private Integer deptId;

    @Column(name = "patient_id")
    private BigDecimal patientId;

    @Column(name = "clinic_id")
    private Integer clinicId;

    @Column(name = "criticality_id")
    private Integer criticalityId;

    @Column(name = "hl7_update")
    private Integer hl7Update;

    @Column(name = "national_health_id")
    private String nationalHealthId;

    @Column(name = "national_health_id_no")
    private String nationalHealthIdNo;

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public BigDecimal getSlNo() {
		return slNo;
	}

	public void setSlNo(BigDecimal slNo) {
		this.slNo = slNo;
	}

	public Integer getSlYear() {
		return slYear;
	}

	public void setSlYear(Integer slYear) {
		this.slYear = slYear;
	}

	public String getMlc() {
		return mlc;
	}

	public void setMlc(String mlc) {
		this.mlc = mlc;
	}

	public String getUnknownYn() {
		return unknownYn;
	}

	public void setUnknownYn(String unknownYn) {
		this.unknownYn = unknownYn;
	}

	public String getUnknownUpdatedYn() {
		return unknownUpdatedYn;
	}

	public void setUnknownUpdatedYn(String unknownUpdatedYn) {
		this.unknownUpdatedYn = unknownUpdatedYn;
	}

	public String getpFname() {
		return pFname;
	}

	public void setpFname(String pFname) {
		this.pFname = pFname;
	}

	public String getpMname() {
		return pMname;
	}

	public void setpMname(String pMname) {
		this.pMname = pMname;
	}

	public String getpLname() {
		return pLname;
	}

	public void setpLname(String pLname) {
		this.pLname = pLname;
	}

	public Integer getAgeInDay() {
		return ageInDay;
	}

	public void setAgeInDay(Integer ageInDay) {
		this.ageInDay = ageInDay;
	}

	public Integer getAgeInMonth() {
		return ageInMonth;
	}

	public void setAgeInMonth(Integer ageInMonth) {
		this.ageInMonth = ageInMonth;
	}

	public Integer getAgeInYear() {
		return ageInYear;
	}

	public void setAgeInYear(Integer ageInYear) {
		this.ageInYear = ageInYear;
	}

	public LocalDate getpDob() {
		return pDob;
	}

	public void setpDob(LocalDate pDob) {
		this.pDob = pDob;
	}

	public Integer getpSex() {
		return pSex;
	}

	public void setpSex(Integer pSex) {
		this.pSex = pSex;
	}

	public String getChild() {
		return child;
	}

	public void setChild(String child) {
		this.child = child;
	}

	public String getGuardianRelation() {
		return guardianRelation;
	}

	public void setGuardianRelation(String guardianRelation) {
		this.guardianRelation = guardianRelation;
	}

	public String getGuardianName() {
		return guardianName;
	}

	public void setGuardianName(String guardianName) {
		this.guardianName = guardianName;
	}

	public String getpAddress() {
		return pAddress;
	}

	public void setpAddress(String pAddress) {
		this.pAddress = pAddress;
	}

	public Integer getCountry() {
		return country;
	}

	public void setCountry(Integer country) {
		this.country = country;
	}

	public Integer getStateCode() {
		return stateCode;
	}

	public void setStateCode(Integer stateCode) {
		this.stateCode = stateCode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public String getHousePhone() {
		return housePhone;
	}

	public void setHousePhone(String housePhone) {
		this.housePhone = housePhone;
	}

	public String getOfficePhone() {
		return officePhone;
	}

	public void setOfficePhone(String officePhone) {
		this.officePhone = officePhone;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getRefFromYn() {
		return refFromYn;
	}

	public void setRefFromYn(String refFromYn) {
		this.refFromYn = refFromYn;
	}

	public String getRefOtherHospitalName() {
		return refOtherHospitalName;
	}

	public void setRefOtherHospitalName(String refOtherHospitalName) {
		this.refOtherHospitalName = refOtherHospitalName;
	}

	public String getRefDept() {
		return refDept;
	}

	public void setRefDept(String refDept) {
		this.refDept = refDept;
	}

	public LocalDate getRefDate() {
		return refDate;
	}

	public void setRefDate(LocalDate refDate) {
		this.refDate = refDate;
	}

	public String getRefRegNo() {
		return refRegNo;
	}

	public void setRefRegNo(String refRegNo) {
		this.refRegNo = refRegNo;
	}

	public String getProvDiagnosis() {
		return provDiagnosis;
	}

	public void setProvDiagnosis(String provDiagnosis) {
		this.provDiagnosis = provDiagnosis;
	}

	public String getObservation() {
		return observation;
	}

	public void setObservation(String observation) {
		this.observation = observation;
	}

	public String getObservationTime() {
		return observationTime;
	}

	public void setObservationTime(String observationTime) {
		this.observationTime = observationTime;
	}

	public String getBrDeath() {
		return brDeath;
	}

	public void setBrDeath(String brDeath) {
		this.brDeath = brDeath;
	}

	public String getReferDept() {
		return referDept;
	}

	public void setReferDept(String referDept) {
		this.referDept = referDept;
	}

	public String getLama() {
		return lama;
	}

	public void setLama(String lama) {
		this.lama = lama;
	}

	public String getAbsconding() {
		return absconding;
	}

	public void setAbsconding(String absconding) {
		this.absconding = absconding;
	}

	public LocalDate getRegDate() {
		return regDate;
	}

	public void setRegDate(LocalDate regDate) {
		this.regDate = regDate;
	}

	public OffsetTime getRegTime() {
		return regTime;
	}

	public void setRegTime(OffsetTime regTime) {
		this.regTime = regTime;
	}

	public OffsetTime getEntTime() {
		return entTime;
	}

	public void setEntTime(OffsetTime entTime) {
		this.entTime = entTime;
	}

	public Integer getEntUser() {
		return entUser;
	}

	public void setEntUser(Integer entUser) {
		this.entUser = entUser;
	}

	public BigDecimal getDailySlNo() {
		return dailySlNo;
	}

	public void setDailySlNo(BigDecimal dailySlNo) {
		this.dailySlNo = dailySlNo;
	}

	public Integer getRaceId() {
		return raceId;
	}

	public void setRaceId(Integer raceId) {
		this.raceId = raceId;
	}

	public String getRegistrationTime() {
		return registrationTime;
	}

	public void setRegistrationTime(String registrationTime) {
		this.registrationTime = registrationTime;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public String getBroughtBy() {
		return broughtBy;
	}

	public void setBroughtBy(String broughtBy) {
		this.broughtBy = broughtBy;
	}

	public String getPs() {
		return ps;
	}

	public void setPs(String ps) {
		this.ps = ps;
	}

	public String getSymptoms() {
		return symptoms;
	}

	public void setSymptoms(String symptoms) {
		this.symptoms = symptoms;
	}

	public Integer getAttendingPhysicianId() {
		return attendingPhysicianId;
	}

	public void setAttendingPhysicianId(Integer attendingPhysicianId) {
		this.attendingPhysicianId = attendingPhysicianId;
	}

	public String getDischargeType() {
		return dischargeType;
	}

	public void setDischargeType(String dischargeType) {
		this.dischargeType = dischargeType;
	}

	public LocalDate getDischargeDate() {
		return dischargeDate;
	}

	public void setDischargeDate(LocalDate dischargeDate) {
		this.dischargeDate = dischargeDate;
	}

	public String getDischargeTime() {
		return dischargeTime;
	}

	public void setDischargeTime(String dischargeTime) {
		this.dischargeTime = dischargeTime;
	}

	public String getFatherName() {
		return fatherName;
	}

	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

	public String getMotherName() {
		return motherName;
	}

	public void setMotherName(String motherName) {
		this.motherName = motherName;
	}

	public String getCaseHistory() {
		return caseHistory;
	}

	public void setCaseHistory(String caseHistory) {
		this.caseHistory = caseHistory;
	}

	public String getConsent() {
		return consent;
	}

	public void setConsent(String consent) {
		this.consent = consent;
	}

	public String getMarksOfIdentification() {
		return marksOfIdentification;
	}

	public void setMarksOfIdentification(String marksOfIdentification) {
		this.marksOfIdentification = marksOfIdentification;
	}

	public String getLocalExamination() {
		return localExamination;
	}

	public void setLocalExamination(String localExamination) {
		this.localExamination = localExamination;
	}

	public String getTreatmentGiven() {
		return treatmentGiven;
	}

	public void setTreatmentGiven(String treatmentGiven) {
		this.treatmentGiven = treatmentGiven;
	}

	public BigDecimal getIpdAdmissionId() {
		return ipdAdmissionId;
	}

	public void setIpdAdmissionId(BigDecimal ipdAdmissionId) {
		this.ipdAdmissionId = ipdAdmissionId;
	}

	public OffsetDateTime getIpdAdmissionDate() {
		return ipdAdmissionDate;
	}

	public void setIpdAdmissionDate(OffsetDateTime ipdAdmissionDate) {
		this.ipdAdmissionDate = ipdAdmissionDate;
	}

	public String getBroughtDeath() {
		return broughtDeath;
	}

	public void setBroughtDeath(String broughtDeath) {
		this.broughtDeath = broughtDeath;
	}

	public String getIsDeath() {
		return isDeath;
	}

	public void setIsDeath(String isDeath) {
		this.isDeath = isDeath;
	}

	public String getIpdRefer() {
		return ipdRefer;
	}

	public void setIpdRefer(String ipdRefer) {
		this.ipdRefer = ipdRefer;
	}

	public String getFirstMlcNo() {
		return firstMlcNo;
	}

	public void setFirstMlcNo(String firstMlcNo) {
		this.firstMlcNo = firstMlcNo;
	}

	public String getMlcNo() {
		return mlcNo;
	}

	public void setMlcNo(String mlcNo) {
		this.mlcNo = mlcNo;
	}

	public String getIsCec() {
		return isCec;
	}

	public void setIsCec(String isCec) {
		this.isCec = isCec;
	}

	public BigDecimal getDeptRegNo() {
		return deptRegNo;
	}

	public void setDeptRegNo(BigDecimal deptRegNo) {
		this.deptRegNo = deptRegNo;
	}

	public String getLastUpdatedName() {
		return lastUpdatedName;
	}

	public void setLastUpdatedName(String lastUpdatedName) {
		this.lastUpdatedName = lastUpdatedName;
	}

	public String getLastUpdatedAddress() {
		return lastUpdatedAddress;
	}

	public void setLastUpdatedAddress(String lastUpdatedAddress) {
		this.lastUpdatedAddress = lastUpdatedAddress;
	}

	public String getLastUpdatedGuardianRelationName() {
		return lastUpdatedGuardianRelationName;
	}

	public void setLastUpdatedGuardianRelationName(String lastUpdatedGuardianRelationName) {
		this.lastUpdatedGuardianRelationName = lastUpdatedGuardianRelationName;
	}

	public OffsetDateTime getLastUpdationDate() {
		return lastUpdationDate;
	}

	public void setLastUpdationDate(OffsetDateTime lastUpdationDate) {
		this.lastUpdationDate = lastUpdationDate;
	}

	public Integer getLastUpdationBy() {
		return lastUpdationBy;
	}

	public void setLastUpdationBy(Integer lastUpdationBy) {
		this.lastUpdationBy = lastUpdationBy;
	}

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public BigDecimal getPatientId() {
		return patientId;
	}

	public void setPatientId(BigDecimal patientId) {
		this.patientId = patientId;
	}

	public Integer getClinicId() {
		return clinicId;
	}

	public void setClinicId(Integer clinicId) {
		this.clinicId = clinicId;
	}

	public Integer getCriticalityId() {
		return criticalityId;
	}

	public void setCriticalityId(Integer criticalityId) {
		this.criticalityId = criticalityId;
	}

	public Integer getHl7Update() {
		return hl7Update;
	}

	public void setHl7Update(Integer hl7Update) {
		this.hl7Update = hl7Update;
	}

	public String getNationalHealthId() {
		return nationalHealthId;
	}

	public void setNationalHealthId(String nationalHealthId) {
		this.nationalHealthId = nationalHealthId;
	}

	public String getNationalHealthIdNo() {
		return nationalHealthIdNo;
	}

	public void setNationalHealthIdNo(String nationalHealthIdNo) {
		this.nationalHealthIdNo = nationalHealthIdNo;
	}

	public CasualtyRegistration(Integer hospitalId, String regNo, BigDecimal slNo, Integer slYear, String mlc,
			String unknownYn, String unknownUpdatedYn, String pFname, String pMname, String pLname, Integer ageInDay,
			Integer ageInMonth, Integer ageInYear, LocalDate pDob, Integer pSex, String child, String guardianRelation,
			String guardianName, String pAddress, Integer country, Integer stateCode, String city, String pin,
			String housePhone, String officePhone, String emailId, String refFromYn, String refOtherHospitalName,
			String refDept, LocalDate refDate, String refRegNo, String provDiagnosis, String observation,
			String observationTime, String brDeath, String referDept, String lama, String absconding, LocalDate regDate,
			OffsetTime regTime, OffsetTime entTime, Integer entUser, BigDecimal dailySlNo, Integer raceId,
			String registrationTime, String occupation, String broughtBy, String ps, String symptoms,
			Integer attendingPhysicianId, String dischargeType, LocalDate dischargeDate, String dischargeTime,
			String fatherName, String motherName, String caseHistory, String consent, String marksOfIdentification,
			String localExamination, String treatmentGiven, BigDecimal ipdAdmissionId, OffsetDateTime ipdAdmissionDate,
			String broughtDeath, String isDeath, String ipdRefer, String firstMlcNo, String mlcNo, String isCec,
			BigDecimal deptRegNo, String lastUpdatedName, String lastUpdatedAddress,
			String lastUpdatedGuardianRelationName, OffsetDateTime lastUpdationDate, Integer lastUpdationBy,
			Integer deptId, BigDecimal patientId, Integer clinicId, Integer criticalityId, Integer hl7Update,
			String nationalHealthId, String nationalHealthIdNo) {
		super();
		this.hospitalId = hospitalId;
		this.regNo = regNo;
		this.slNo = slNo;
		this.slYear = slYear;
		this.mlc = mlc;
		this.unknownYn = unknownYn;
		this.unknownUpdatedYn = unknownUpdatedYn;
		this.pFname = pFname;
		this.pMname = pMname;
		this.pLname = pLname;
		this.ageInDay = ageInDay;
		this.ageInMonth = ageInMonth;
		this.ageInYear = ageInYear;
		this.pDob = pDob;
		this.pSex = pSex;
		this.child = child;
		this.guardianRelation = guardianRelation;
		this.guardianName = guardianName;
		this.pAddress = pAddress;
		this.country = country;
		this.stateCode = stateCode;
		this.city = city;
		this.pin = pin;
		this.housePhone = housePhone;
		this.officePhone = officePhone;
		this.emailId = emailId;
		this.refFromYn = refFromYn;
		this.refOtherHospitalName = refOtherHospitalName;
		this.refDept = refDept;
		this.refDate = refDate;
		this.refRegNo = refRegNo;
		this.provDiagnosis = provDiagnosis;
		this.observation = observation;
		this.observationTime = observationTime;
		this.brDeath = brDeath;
		this.referDept = referDept;
		this.lama = lama;
		this.absconding = absconding;
		this.regDate = regDate;
		this.regTime = regTime;
		this.entTime = entTime;
		this.entUser = entUser;
		this.dailySlNo = dailySlNo;
		this.raceId = raceId;
		this.registrationTime = registrationTime;
		this.occupation = occupation;
		this.broughtBy = broughtBy;
		this.ps = ps;
		this.symptoms = symptoms;
		this.attendingPhysicianId = attendingPhysicianId;
		this.dischargeType = dischargeType;
		this.dischargeDate = dischargeDate;
		this.dischargeTime = dischargeTime;
		this.fatherName = fatherName;
		this.motherName = motherName;
		this.caseHistory = caseHistory;
		this.consent = consent;
		this.marksOfIdentification = marksOfIdentification;
		this.localExamination = localExamination;
		this.treatmentGiven = treatmentGiven;
		this.ipdAdmissionId = ipdAdmissionId;
		this.ipdAdmissionDate = ipdAdmissionDate;
		this.broughtDeath = broughtDeath;
		this.isDeath = isDeath;
		this.ipdRefer = ipdRefer;
		this.firstMlcNo = firstMlcNo;
		this.mlcNo = mlcNo;
		this.isCec = isCec;
		this.deptRegNo = deptRegNo;
		this.lastUpdatedName = lastUpdatedName;
		this.lastUpdatedAddress = lastUpdatedAddress;
		this.lastUpdatedGuardianRelationName = lastUpdatedGuardianRelationName;
		this.lastUpdationDate = lastUpdationDate;
		this.lastUpdationBy = lastUpdationBy;
		this.deptId = deptId;
		this.patientId = patientId;
		this.clinicId = clinicId;
		this.criticalityId = criticalityId;
		this.hl7Update = hl7Update;
		this.nationalHealthId = nationalHealthId;
		this.nationalHealthIdNo = nationalHealthIdNo;
	}

	public CasualtyRegistration() {
		super();
		
	}

    
    
    
    
}
