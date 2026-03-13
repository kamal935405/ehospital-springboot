package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.sql.Timestamp;
import java.util.Date;

@Entity
@Table(name = "patient_detail", schema = "public")
public class PatientDetails {

    @Id
    @Column(name = "reg_no", length = 50)
    private String regNo;

    @Column(name = "patient_id", precision = 18, scale = 0)
    private Long patientId;

    @Column(name = "reg_date")
    private Timestamp regDate;

    @Column(name = "p_fname", length = 30)
    private String firstName;

    @Column(name = "p_mname", length = 30)
    private String middleName;

    @Column(name = "p_lname", length = 30)
    private String lastName;

    @Column(name = "dist_id")
    private Integer districtId;

    @Column(name = "subdiv_id")
    private Integer subdivisionId;

    @Column(name = "block_id")
    private Integer blockId;

    @Column(name = "p_address", length = 350)
    private String address;

    @Column(name = "p_sex")
    private Integer gender;

    @Column(name = "p_cat_id")
    private Integer categoryId;

    @Column(name = "p_sub_cat_id")
    private Integer subCategoryId;

    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "race_id")
    private Integer raceId;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "p_dob")
    private Date dob;

    @Column(name = "p_mobile_no", length = 20)
    private String mobileNo;

    @Column(name = "email_addr", length = 250)
    private String email;

    @Column(name = "phone_no_hm", length = 26)
    private String phoneNoHome;

    @Column(name = "p_initial", length = 10)
    private String initial;

    @Column(name = "pac_no", length = 30)
    private String pacNo;

    @Column(name = "casualty_no", length = 50)
    private String casualtyNo;

    @Column(name = "ration_card_no", length = 100)
    private String rationCardNo;

    @Column(name = "vip_code", length = 10)
    private String vipCode;

    @Column(name = "adverse_reaction", length = 1)
    private String adverseReaction;

    @Column(name = "p_citizenship")
    private Integer citizenship;

    @Column(name = "monthly_income", length = 50)
    private String monthlyIncome;

    @Column(name = "occupation", length = 50)
    private String occupation;

    @Column(name = "education_qualification", length = 100)
    private String educationQualification;

    @Column(name = "fathers_name", length = 150)
    private String fathersName;

    @Column(name = "mothers_name", length = 150)
    private String mothersName;

    @Column(name = "guardian_rel", length = 20)
    private String guardianRelation;

    @Column(name = "mrd_no", precision = 10, scale = 0)
    private Long mrdNo;

    @Column(name = "present_address", length = 350)
    private String presentAddress;

    @Column(name = "duration_of_stay", length = 20)
    private String durationOfStay;

    @Column(name = "last_updated_name", columnDefinition = "TEXT")
    private String lastUpdatedName;

    @Column(name = "last_updated_address", columnDefinition = "TEXT")
    private String lastUpdatedAddress;

    @Column(name = "last_updated_guardian_relation_name", columnDefinition = "TEXT")
    private String lastUpdatedGuardianRelationName;

    @Column(name = "last_updation_date")
    private Timestamp lastUpdationDate;

    @Column(name = "last_updation_by")
    private Integer lastUpdationBy;

    @Column(name = "remark", columnDefinition = "TEXT")
    private String remark;

    @Column(name = "aadhar_uid", length = 15)
    private String aadharUid;

    @Column(name = "bloodgroup", length = 10)
    private String bloodGroup;

    @Column(name = "ehr_no", length = 50)
    private String ehrNo;

    @Column(name = "scheme_id")
    private Integer schemeId;

    @Column(name = "scheme_name", length = 100)
    private String schemeName;

    @Column(name = "national_health_id", length = 50)
    private String nationalHealthId;

    @Column(name = "national_health_id_no", length = 50)
    private String nationalHealthIdNo;

    @Column(name = "is_drug_availed")
    private Integer isDrugAvailed;
    
    
    

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public Long getPatientId() {
		return patientId;
	}

	public void setPatientId(Long patientId) {
		this.patientId = patientId;
	}

	public Timestamp getRegDate() {
		return regDate;
	}

	public void setRegDate(Timestamp regDate) {
		this.regDate = regDate;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Integer getDistrictId() {
		return districtId;
	}

	public void setDistrictId(Integer districtId) {
		this.districtId = districtId;
	}

	public Integer getSubdivisionId() {
		return subdivisionId;
	}

	public void setSubdivisionId(Integer subdivisionId) {
		this.subdivisionId = subdivisionId;
	}

	public Integer getBlockId() {
		return blockId;
	}

	public void setBlockId(Integer blockId) {
		this.blockId = blockId;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Integer getGender() {
		return gender;
	}

	public void setGender(Integer gender) {
		this.gender = gender;
	}

	public Integer getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}

	public Integer getSubCategoryId() {
		return subCategoryId;
	}

	public void setSubCategoryId(Integer subCategoryId) {
		this.subCategoryId = subCategoryId;
	}

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public Integer getRaceId() {
		return raceId;
	}

	public void setRaceId(Integer raceId) {
		this.raceId = raceId;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNoHome() {
		return phoneNoHome;
	}

	public void setPhoneNoHome(String phoneNoHome) {
		this.phoneNoHome = phoneNoHome;
	}

	public String getInitial() {
		return initial;
	}

	public void setInitial(String initial) {
		this.initial = initial;
	}

	public String getPacNo() {
		return pacNo;
	}

	public void setPacNo(String pacNo) {
		this.pacNo = pacNo;
	}

	public String getCasualtyNo() {
		return casualtyNo;
	}

	public void setCasualtyNo(String casualtyNo) {
		this.casualtyNo = casualtyNo;
	}

	public String getRationCardNo() {
		return rationCardNo;
	}

	public void setRationCardNo(String rationCardNo) {
		this.rationCardNo = rationCardNo;
	}

	public String getVipCode() {
		return vipCode;
	}

	public void setVipCode(String vipCode) {
		this.vipCode = vipCode;
	}

	public String getAdverseReaction() {
		return adverseReaction;
	}

	public void setAdverseReaction(String adverseReaction) {
		this.adverseReaction = adverseReaction;
	}

	public Integer getCitizenship() {
		return citizenship;
	}

	public void setCitizenship(Integer citizenship) {
		this.citizenship = citizenship;
	}

	public String getMonthlyIncome() {
		return monthlyIncome;
	}

	public void setMonthlyIncome(String monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}

	public String getOccupation() {
		return occupation;
	}

	public void setOccupation(String occupation) {
		this.occupation = occupation;
	}

	public String getEducationQualification() {
		return educationQualification;
	}

	public void setEducationQualification(String educationQualification) {
		this.educationQualification = educationQualification;
	}

	public String getFathersName() {
		return fathersName;
	}

	public void setFathersName(String fathersName) {
		this.fathersName = fathersName;
	}

	public String getMothersName() {
		return mothersName;
	}

	public void setMothersName(String mothersName) {
		this.mothersName = mothersName;
	}

	public String getGuardianRelation() {
		return guardianRelation;
	}

	public void setGuardianRelation(String guardianRelation) {
		this.guardianRelation = guardianRelation;
	}

	public Long getMrdNo() {
		return mrdNo;
	}

	public void setMrdNo(Long mrdNo) {
		this.mrdNo = mrdNo;
	}

	public String getPresentAddress() {
		return presentAddress;
	}

	public void setPresentAddress(String presentAddress) {
		this.presentAddress = presentAddress;
	}

	public String getDurationOfStay() {
		return durationOfStay;
	}

	public void setDurationOfStay(String durationOfStay) {
		this.durationOfStay = durationOfStay;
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

	public Timestamp getLastUpdationDate() {
		return lastUpdationDate;
	}

	public void setLastUpdationDate(Timestamp lastUpdationDate) {
		this.lastUpdationDate = lastUpdationDate;
	}

	public Integer getLastUpdationBy() {
		return lastUpdationBy;
	}

	public void setLastUpdationBy(Integer lastUpdationBy) {
		this.lastUpdationBy = lastUpdationBy;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}

	public String getAadharUid() {
		return aadharUid;
	}

	public void setAadharUid(String aadharUid) {
		this.aadharUid = aadharUid;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

	public String getEhrNo() {
		return ehrNo;
	}

	public void setEhrNo(String ehrNo) {
		this.ehrNo = ehrNo;
	}

	public Integer getSchemeId() {
		return schemeId;
	}

	public void setSchemeId(Integer schemeId) {
		this.schemeId = schemeId;
	}

	public String getSchemeName() {
		return schemeName;
	}

	public void setSchemeName(String schemeName) {
		this.schemeName = schemeName;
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

	public Integer getIsDrugAvailed() {
		return isDrugAvailed;
	}

	public void setIsDrugAvailed(Integer isDrugAvailed) {
		this.isDrugAvailed = isDrugAvailed;
	}

	public PatientDetails(String regNo, Long patientId, Timestamp regDate, String firstName, String middleName,
			String lastName, Integer districtId, Integer subdivisionId, Integer blockId, String address, Integer gender,
			Integer categoryId, Integer subCategoryId, Integer hospitalId, Integer raceId, Integer userId, Date dob,
			String mobileNo, String email, String phoneNoHome, String initial, String pacNo, String casualtyNo,
			String rationCardNo, String vipCode, String adverseReaction, Integer citizenship, String monthlyIncome,
			String occupation, String educationQualification, String fathersName, String mothersName,
			String guardianRelation, Long mrdNo, String presentAddress, String durationOfStay, String lastUpdatedName,
			String lastUpdatedAddress, String lastUpdatedGuardianRelationName, Timestamp lastUpdationDate,
			Integer lastUpdationBy, String remark, String aadharUid, String bloodGroup, String ehrNo, Integer schemeId,
			String schemeName, String nationalHealthId, String nationalHealthIdNo, Integer isDrugAvailed) {
		super();
		this.regNo = regNo;
		this.patientId = patientId;
		this.regDate = regDate;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.districtId = districtId;
		this.subdivisionId = subdivisionId;
		this.blockId = blockId;
		this.address = address;
		this.gender = gender;
		this.categoryId = categoryId;
		this.subCategoryId = subCategoryId;
		this.hospitalId = hospitalId;
		this.raceId = raceId;
		this.userId = userId;
		this.dob = dob;
		this.mobileNo = mobileNo;
		this.email = email;
		this.phoneNoHome = phoneNoHome;
		this.initial = initial;
		this.pacNo = pacNo;
		this.casualtyNo = casualtyNo;
		this.rationCardNo = rationCardNo;
		this.vipCode = vipCode;
		this.adverseReaction = adverseReaction;
		this.citizenship = citizenship;
		this.monthlyIncome = monthlyIncome;
		this.occupation = occupation;
		this.educationQualification = educationQualification;
		this.fathersName = fathersName;
		this.mothersName = mothersName;
		this.guardianRelation = guardianRelation;
		this.mrdNo = mrdNo;
		this.presentAddress = presentAddress;
		this.durationOfStay = durationOfStay;
		this.lastUpdatedName = lastUpdatedName;
		this.lastUpdatedAddress = lastUpdatedAddress;
		this.lastUpdatedGuardianRelationName = lastUpdatedGuardianRelationName;
		this.lastUpdationDate = lastUpdationDate;
		this.lastUpdationBy = lastUpdationBy;
		this.remark = remark;
		this.aadharUid = aadharUid;
		this.bloodGroup = bloodGroup;
		this.ehrNo = ehrNo;
		this.schemeId = schemeId;
		this.schemeName = schemeName;
		this.nationalHealthId = nationalHealthId;
		this.nationalHealthIdNo = nationalHealthIdNo;
		this.isDrugAvailed = isDrugAvailed;
	}

	public PatientDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}

