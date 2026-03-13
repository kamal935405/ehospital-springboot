package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "mas_employee", schema = "public")
public class MasEmployee {
	
	
	    @Id
	    @Column(name = "employee_id", length = 255)
	    private String employeeId;

	    @Column(name = "hospital_id", length = 255)
	    private String hospitalId;

	    @Column(name = "given_name", length = 255)
	    private String givenName;

	    @Column(name = "given_name2", length = 255)
	    private String givenName2;

	    @Column(name = "family_name", length = 255)
	    private String familyName;

	    @Column(name = "ini_name", length = 255)
	    private String iniName;

	    @Column(name = "sub_script", length = 255)
	    private String subScript;

	    @Column(name = "post_script", length = 255)
	    private String postScript;

	    @Column(name = "descriptor", length = 255)
	    private String descriptor;

	    @Column(name = "ent_by", length = 255)
	    private String entBy;

	    @Column(name = "ent_frm", length = 255)
	    private String entFrm;

	    @Column(name = "designation_id", length = 255)
	    private String designationId;

	    @Column(name = "landline", length = 255)
	    private String landline;

	    @Column(name = "mobile", length = 255)
	    private String mobile;

	    @Column(name = "ent_date", length = 255)
	    private String entDate;

	    @Column(name = "email", length = 255)
	    private String email;

	    @Column(name = "specialist_id", length = 255)
	    private String specialistId;

	    @Column(name = "dob", length = 255)
	    private String dob;

	    @Column(name = "sex", length = 255)
	    private String sex;

	    @Column(name = "residence_phone", length = 255)
	    private String residencePhone;

	    @Column(name = "father_name", length = 255)
	    private String fatherName;

	    @Column(name = "mother_name", length = 255)
	    private String motherName;

	    @Column(name = "guardian_name", length = 255)
	    private String guardianName;

	    @Column(name = "relation", length = 255)
	    private String relation;

	    @Column(name = "caste", length = 255)
	    private String caste;

	    @Column(name = "religion", length = 255)
	    private String religion;

	    @Column(name = "nationality", length = 255)
	    private String nationality;

	    @Column(name = "nationality_details", length = 255)
	    private String nationalityDetails;

	    @Column(name = "ex_serviceman", length = 255)
	    private String exServiceman;

	    @Column(name = "uid", length = 255)
	    private String uid;

	    @Column(name = "epicno", length = 255)
	    private String epicNo;

	    @Column(name = "panno", length = 255)
	    private String panNo;

	    @Column(name = "ph", length = 255)
	    private String ph;

	    @Column(name = "disability_certificate_details", length = 255)
	    private String disabilityCertificateDetails;

	    @Column(name = "disability_percentage", length = 255)
	    private String disabilityPercentage;

	    @Column(name = "merital_status", length = 255)
	    private String maritalStatus;

	    @Column(name = "identification_mark1", length = 255)
	    private String identificationMark1;

	    @Column(name = "identification_mark2", length = 255)
	    private String identificationMark2;

	    @Column(name = "height", length = 255)
	    private String height;

	    @Column(name = "gpfno", length = 255)
	    private String gpfNo;

	    @Column(name = "remarks", length = 255)
	    private String remarks;

	    @Column(name = "permanent_landmark", length = 255)
	    private String permanentLandmark;

	    @Column(name = "perm_locality", length = 255)
	    private String permLocality;

	    @Column(name = "perm_road", length = 255)
	    private String permRoad;

	    @Column(name = "perm_city_town", length = 255)
	    private String permCityTown;

	    @Column(name = "perm_pin_code", length = 255)
	    private String permPinCode;

	    @Column(name = "perm_scode", length = 255)
	    private String permScode;

	    @Column(name = "perm_dcode", length = 255)
	    private String permDcode;

	    @Column(name = "perm_pscode", length = 255)
	    private String permPscode;

	    @Column(name = "perm_others", length = 255)
	    private String permOthers;

	    @Column(name = "comm_landmark", length = 255)
	    private String commLandmark;

	    @Column(name = "comm_locality", length = 255)
	    private String commLocality;

	    @Column(name = "comm_road", length = 255)
	    private String commRoad;

	    @Column(name = "comm_city_town", length = 255)
	    private String commCityTown;

	    @Column(name = "comm_pin_code", length = 255)
	    private String commPinCode;

	    @Column(name = "comm_scode", length = 255)
	    private String commScode;

	    @Column(name = "comm_dcode", length = 255)
	    private String commDcode;

	    @Column(name = "comm_pscode", length = 255)
	    private String commPscode;

	    @Column(name = "comm_others", length = 255)
	    private String commOthers;

	    @Column(name = "status", length = 255)
	    private String status;

	    @Column(name = "specialist_group_id", length = 255)
	    private String specialistGroupId;

	    @Column(name = "slno", length = 255)
	    private String slNo;

	    @Column(name = "default_clinic_id", length = 255)
	    private String defaultClinicId;

	    @Column(name = "default_dept_id", length = 255)
	    private String defaultDeptId;

	    @Column(name = "default_ward_id", length = 255)
	    private String defaultWardId;

	    @Column(name = "default_unit_id", length = 255)
	    private String defaultUnitId;

	    @Column(name = "unicode_emp_name", length = 255)
	    private String unicodeEmpName;

	    @Column(name = "doctor_signature", length = 255)
	    private String doctorSignature;

	    @Column(name = "areas_speciality", length = 255)
	    private String areasSpeciality;

	    @Column(name = "profile_url", length = 255)
	    private String profileUrl;

	    @Column(name = "cdac_emp_name", length = 255)
	    private String cdacEmpName;

	    @Column(name = "cdac_designation", length = 255)
	    private String cdacDesignation;

	    @Column(name = "cdac_department", length = 255)
	    private String cdacDepartment;

	    @Column(name = "cdac_dob", length = 255)
	    private String cdacDob;

	    @Column(name = "cdac_doj", length = 255)
	    private String cdacDoj;

	    @Column(name = "cdac_dor", length = 255)
	    private String cdacDor;

	    @Column(name = "cdac_emp_no", length = 255)
	    private String cdacEmpNo;

	    @Column(name = "email_id", length = 255)
	    private String emailId;

	    @Column(name = "pan_verified", length = 255)
	    private String panVerified;

	    @Column(name = "employee_type", length = 255)
	    private String employeeType;

	    @Column(name = "employer_name", length = 255)
	    private String employerName;

	    @Column(name = "is_active", length = 255)
	    private String isActive;

	    @Column(name = "deactive_msg", length = 255)
	    private String deactiveMsg;

	    @Column(name = "entry_os", length = 255)
	    private String entryOs;

	    @Column(name = "entry_os_version", length = 255)
	    private String entryOsVersion;

	    @Column(name = "entry_browser_name", length = 255)
	    private String entryBrowserName;

	    @Column(name = "entry_browser_ver", length = 255)
	    private String entryBrowserVer;

	    @Column(name = "version_no", length = 255)
	    private String versionNo;

	    @Column(name = "created_by", length = 255)
	    private String createdBy;

	    @Column(name = "created_from", length = 255)
	    private String createdFrom;

	    @Column(name = "created_on", length = 255)
	    private String createdOn;

		public String getEmployeeId() {
			return employeeId;
		}

		public void setEmployeeId(String employeeId) {
			this.employeeId = employeeId;
		}

		public String getHospitalId() {
			return hospitalId;
		}

		public void setHospitalId(String hospitalId) {
			this.hospitalId = hospitalId;
		}

		public String getGivenName() {
			return givenName;
		}

		public void setGivenName(String givenName) {
			this.givenName = givenName;
		}

		public String getGivenName2() {
			return givenName2;
		}

		public void setGivenName2(String givenName2) {
			this.givenName2 = givenName2;
		}

		public String getFamilyName() {
			return familyName;
		}

		public void setFamilyName(String familyName) {
			this.familyName = familyName;
		}

		public String getIniName() {
			return iniName;
		}

		public void setIniName(String iniName) {
			this.iniName = iniName;
		}

		public String getSubScript() {
			return subScript;
		}

		public void setSubScript(String subScript) {
			this.subScript = subScript;
		}

		public String getPostScript() {
			return postScript;
		}

		public void setPostScript(String postScript) {
			this.postScript = postScript;
		}

		public String getDescriptor() {
			return descriptor;
		}

		public void setDescriptor(String descriptor) {
			this.descriptor = descriptor;
		}

		public String getEntBy() {
			return entBy;
		}

		public void setEntBy(String entBy) {
			this.entBy = entBy;
		}

		public String getEntFrm() {
			return entFrm;
		}

		public void setEntFrm(String entFrm) {
			this.entFrm = entFrm;
		}

		public String getDesignationId() {
			return designationId;
		}

		public void setDesignationId(String designationId) {
			this.designationId = designationId;
		}

		public String getLandline() {
			return landline;
		}

		public void setLandline(String landline) {
			this.landline = landline;
		}

		public String getMobile() {
			return mobile;
		}

		public void setMobile(String mobile) {
			this.mobile = mobile;
		}

		public String getEntDate() {
			return entDate;
		}

		public void setEntDate(String entDate) {
			this.entDate = entDate;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getSpecialistId() {
			return specialistId;
		}

		public void setSpecialistId(String specialistId) {
			this.specialistId = specialistId;
		}

		public String getDob() {
			return dob;
		}

		public void setDob(String dob) {
			this.dob = dob;
		}

		public String getSex() {
			return sex;
		}

		public void setSex(String sex) {
			this.sex = sex;
		}

		public String getResidencePhone() {
			return residencePhone;
		}

		public void setResidencePhone(String residencePhone) {
			this.residencePhone = residencePhone;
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

		public String getGuardianName() {
			return guardianName;
		}

		public void setGuardianName(String guardianName) {
			this.guardianName = guardianName;
		}

		public String getRelation() {
			return relation;
		}

		public void setRelation(String relation) {
			this.relation = relation;
		}

		public String getCaste() {
			return caste;
		}

		public void setCaste(String caste) {
			this.caste = caste;
		}

		public String getReligion() {
			return religion;
		}

		public void setReligion(String religion) {
			this.religion = religion;
		}

		public String getNationality() {
			return nationality;
		}

		public void setNationality(String nationality) {
			this.nationality = nationality;
		}

		public String getNationalityDetails() {
			return nationalityDetails;
		}

		public void setNationalityDetails(String nationalityDetails) {
			this.nationalityDetails = nationalityDetails;
		}

		public String getExServiceman() {
			return exServiceman;
		}

		public void setExServiceman(String exServiceman) {
			this.exServiceman = exServiceman;
		}

		public String getUid() {
			return uid;
		}

		public void setUid(String uid) {
			this.uid = uid;
		}

		public String getEpicNo() {
			return epicNo;
		}

		public void setEpicNo(String epicNo) {
			this.epicNo = epicNo;
		}

		public String getPanNo() {
			return panNo;
		}

		public void setPanNo(String panNo) {
			this.panNo = panNo;
		}

		public String getPh() {
			return ph;
		}

		public void setPh(String ph) {
			this.ph = ph;
		}

		public String getDisabilityCertificateDetails() {
			return disabilityCertificateDetails;
		}

		public void setDisabilityCertificateDetails(String disabilityCertificateDetails) {
			this.disabilityCertificateDetails = disabilityCertificateDetails;
		}

		public String getDisabilityPercentage() {
			return disabilityPercentage;
		}

		public void setDisabilityPercentage(String disabilityPercentage) {
			this.disabilityPercentage = disabilityPercentage;
		}

		public String getMaritalStatus() {
			return maritalStatus;
		}

		public void setMaritalStatus(String maritalStatus) {
			this.maritalStatus = maritalStatus;
		}

		public String getIdentificationMark1() {
			return identificationMark1;
		}

		public void setIdentificationMark1(String identificationMark1) {
			this.identificationMark1 = identificationMark1;
		}

		public String getIdentificationMark2() {
			return identificationMark2;
		}

		public void setIdentificationMark2(String identificationMark2) {
			this.identificationMark2 = identificationMark2;
		}

		public String getHeight() {
			return height;
		}

		public void setHeight(String height) {
			this.height = height;
		}

		public String getGpfNo() {
			return gpfNo;
		}

		public void setGpfNo(String gpfNo) {
			this.gpfNo = gpfNo;
		}

		public String getRemarks() {
			return remarks;
		}

		public void setRemarks(String remarks) {
			this.remarks = remarks;
		}

		public String getPermanentLandmark() {
			return permanentLandmark;
		}

		public void setPermanentLandmark(String permanentLandmark) {
			this.permanentLandmark = permanentLandmark;
		}

		public String getPermLocality() {
			return permLocality;
		}

		public void setPermLocality(String permLocality) {
			this.permLocality = permLocality;
		}

		public String getPermRoad() {
			return permRoad;
		}

		public void setPermRoad(String permRoad) {
			this.permRoad = permRoad;
		}

		public String getPermCityTown() {
			return permCityTown;
		}

		public void setPermCityTown(String permCityTown) {
			this.permCityTown = permCityTown;
		}

		public String getPermPinCode() {
			return permPinCode;
		}

		public void setPermPinCode(String permPinCode) {
			this.permPinCode = permPinCode;
		}

		public String getPermScode() {
			return permScode;
		}

		public void setPermScode(String permScode) {
			this.permScode = permScode;
		}

		public String getPermDcode() {
			return permDcode;
		}

		public void setPermDcode(String permDcode) {
			this.permDcode = permDcode;
		}

		public String getPermPscode() {
			return permPscode;
		}

		public void setPermPscode(String permPscode) {
			this.permPscode = permPscode;
		}

		public String getPermOthers() {
			return permOthers;
		}

		public void setPermOthers(String permOthers) {
			this.permOthers = permOthers;
		}

		public String getCommLandmark() {
			return commLandmark;
		}

		public void setCommLandmark(String commLandmark) {
			this.commLandmark = commLandmark;
		}

		public String getCommLocality() {
			return commLocality;
		}

		public void setCommLocality(String commLocality) {
			this.commLocality = commLocality;
		}

		public String getCommRoad() {
			return commRoad;
		}

		public void setCommRoad(String commRoad) {
			this.commRoad = commRoad;
		}

		public String getCommCityTown() {
			return commCityTown;
		}

		public void setCommCityTown(String commCityTown) {
			this.commCityTown = commCityTown;
		}

		public String getCommPinCode() {
			return commPinCode;
		}

		public void setCommPinCode(String commPinCode) {
			this.commPinCode = commPinCode;
		}

		public String getCommScode() {
			return commScode;
		}

		public void setCommScode(String commScode) {
			this.commScode = commScode;
		}

		public String getCommDcode() {
			return commDcode;
		}

		public void setCommDcode(String commDcode) {
			this.commDcode = commDcode;
		}

		public String getCommPscode() {
			return commPscode;
		}

		public void setCommPscode(String commPscode) {
			this.commPscode = commPscode;
		}

		public String getCommOthers() {
			return commOthers;
		}

		public void setCommOthers(String commOthers) {
			this.commOthers = commOthers;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public String getSpecialistGroupId() {
			return specialistGroupId;
		}

		public void setSpecialistGroupId(String specialistGroupId) {
			this.specialistGroupId = specialistGroupId;
		}

		public String getSlNo() {
			return slNo;
		}

		public void setSlNo(String slNo) {
			this.slNo = slNo;
		}

		public String getDefaultClinicId() {
			return defaultClinicId;
		}

		public void setDefaultClinicId(String defaultClinicId) {
			this.defaultClinicId = defaultClinicId;
		}

		public String getDefaultDeptId() {
			return defaultDeptId;
		}

		public void setDefaultDeptId(String defaultDeptId) {
			this.defaultDeptId = defaultDeptId;
		}

		public String getDefaultWardId() {
			return defaultWardId;
		}

		public void setDefaultWardId(String defaultWardId) {
			this.defaultWardId = defaultWardId;
		}

		public String getDefaultUnitId() {
			return defaultUnitId;
		}

		public void setDefaultUnitId(String defaultUnitId) {
			this.defaultUnitId = defaultUnitId;
		}

		public String getUnicodeEmpName() {
			return unicodeEmpName;
		}

		public void setUnicodeEmpName(String unicodeEmpName) {
			this.unicodeEmpName = unicodeEmpName;
		}

		public String getDoctorSignature() {
			return doctorSignature;
		}

		public void setDoctorSignature(String doctorSignature) {
			this.doctorSignature = doctorSignature;
		}

		public String getAreasSpeciality() {
			return areasSpeciality;
		}

		public void setAreasSpeciality(String areasSpeciality) {
			this.areasSpeciality = areasSpeciality;
		}

		public String getProfileUrl() {
			return profileUrl;
		}

		public void setProfileUrl(String profileUrl) {
			this.profileUrl = profileUrl;
		}

		public String getCdacEmpName() {
			return cdacEmpName;
		}

		public void setCdacEmpName(String cdacEmpName) {
			this.cdacEmpName = cdacEmpName;
		}

		public String getCdacDesignation() {
			return cdacDesignation;
		}

		public void setCdacDesignation(String cdacDesignation) {
			this.cdacDesignation = cdacDesignation;
		}

		public String getCdacDepartment() {
			return cdacDepartment;
		}

		public void setCdacDepartment(String cdacDepartment) {
			this.cdacDepartment = cdacDepartment;
		}

		public String getCdacDob() {
			return cdacDob;
		}

		public void setCdacDob(String cdacDob) {
			this.cdacDob = cdacDob;
		}

		public String getCdacDoj() {
			return cdacDoj;
		}

		public void setCdacDoj(String cdacDoj) {
			this.cdacDoj = cdacDoj;
		}

		public String getCdacDor() {
			return cdacDor;
		}

		public void setCdacDor(String cdacDor) {
			this.cdacDor = cdacDor;
		}

		public String getCdacEmpNo() {
			return cdacEmpNo;
		}

		public void setCdacEmpNo(String cdacEmpNo) {
			this.cdacEmpNo = cdacEmpNo;
		}

		public String getEmailId() {
			return emailId;
		}

		public void setEmailId(String emailId) {
			this.emailId = emailId;
		}

		public String getPanVerified() {
			return panVerified;
		}

		public void setPanVerified(String panVerified) {
			this.panVerified = panVerified;
		}

		public String getEmployeeType() {
			return employeeType;
		}

		public void setEmployeeType(String employeeType) {
			this.employeeType = employeeType;
		}

		public String getEmployerName() {
			return employerName;
		}

		public void setEmployerName(String employerName) {
			this.employerName = employerName;
		}

		public String getIsActive() {
			return isActive;
		}

		public void setIsActive(String isActive) {
			this.isActive = isActive;
		}

		public String getDeactiveMsg() {
			return deactiveMsg;
		}

		public void setDeactiveMsg(String deactiveMsg) {
			this.deactiveMsg = deactiveMsg;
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

		public String getVersionNo() {
			return versionNo;
		}

		public void setVersionNo(String versionNo) {
			this.versionNo = versionNo;
		}

		public String getCreatedBy() {
			return createdBy;
		}

		public void setCreatedBy(String createdBy) {
			this.createdBy = createdBy;
		}

		public String getCreatedFrom() {
			return createdFrom;
		}

		public void setCreatedFrom(String createdFrom) {
			this.createdFrom = createdFrom;
		}

		public String getCreatedOn() {
			return createdOn;
		}

		public void setCreatedOn(String createdOn) {
			this.createdOn = createdOn;
		}

		public MasEmployee() {
			super();
			// TODO Auto-generated constructor stub
		}

		public MasEmployee(String employeeId, String hospitalId, String givenName, String givenName2, String familyName,
				String iniName, String subScript, String postScript, String descriptor, String entBy, String entFrm,
				String designationId, String landline, String mobile, String entDate, String email, String specialistId,
				String dob, String sex, String residencePhone, String fatherName, String motherName,
				String guardianName, String relation, String caste, String religion, String nationality,
				String nationalityDetails, String exServiceman, String uid, String epicNo, String panNo, String ph,
				String disabilityCertificateDetails, String disabilityPercentage, String maritalStatus,
				String identificationMark1, String identificationMark2, String height, String gpfNo, String remarks,
				String permanentLandmark, String permLocality, String permRoad, String permCityTown, String permPinCode,
				String permScode, String permDcode, String permPscode, String permOthers, String commLandmark,
				String commLocality, String commRoad, String commCityTown, String commPinCode, String commScode,
				String commDcode, String commPscode, String commOthers, String status, String specialistGroupId,
				String slNo, String defaultClinicId, String defaultDeptId, String defaultWardId, String defaultUnitId,
				String unicodeEmpName, String doctorSignature, String areasSpeciality, String profileUrl,
				String cdacEmpName, String cdacDesignation, String cdacDepartment, String cdacDob, String cdacDoj,
				String cdacDor, String cdacEmpNo, String emailId, String panVerified, String employeeType,
				String employerName, String isActive, String deactiveMsg, String entryOs, String entryOsVersion,
				String entryBrowserName, String entryBrowserVer, String versionNo, String createdBy, String createdFrom,
				String createdOn) {
			super();
			this.employeeId = employeeId;
			this.hospitalId = hospitalId;
			this.givenName = givenName;
			this.givenName2 = givenName2;
			this.familyName = familyName;
			this.iniName = iniName;
			this.subScript = subScript;
			this.postScript = postScript;
			this.descriptor = descriptor;
			this.entBy = entBy;
			this.entFrm = entFrm;
			this.designationId = designationId;
			this.landline = landline;
			this.mobile = mobile;
			this.entDate = entDate;
			this.email = email;
			this.specialistId = specialistId;
			this.dob = dob;
			this.sex = sex;
			this.residencePhone = residencePhone;
			this.fatherName = fatherName;
			this.motherName = motherName;
			this.guardianName = guardianName;
			this.relation = relation;
			this.caste = caste;
			this.religion = religion;
			this.nationality = nationality;
			this.nationalityDetails = nationalityDetails;
			this.exServiceman = exServiceman;
			this.uid = uid;
			this.epicNo = epicNo;
			this.panNo = panNo;
			this.ph = ph;
			this.disabilityCertificateDetails = disabilityCertificateDetails;
			this.disabilityPercentage = disabilityPercentage;
			this.maritalStatus = maritalStatus;
			this.identificationMark1 = identificationMark1;
			this.identificationMark2 = identificationMark2;
			this.height = height;
			this.gpfNo = gpfNo;
			this.remarks = remarks;
			this.permanentLandmark = permanentLandmark;
			this.permLocality = permLocality;
			this.permRoad = permRoad;
			this.permCityTown = permCityTown;
			this.permPinCode = permPinCode;
			this.permScode = permScode;
			this.permDcode = permDcode;
			this.permPscode = permPscode;
			this.permOthers = permOthers;
			this.commLandmark = commLandmark;
			this.commLocality = commLocality;
			this.commRoad = commRoad;
			this.commCityTown = commCityTown;
			this.commPinCode = commPinCode;
			this.commScode = commScode;
			this.commDcode = commDcode;
			this.commPscode = commPscode;
			this.commOthers = commOthers;
			this.status = status;
			this.specialistGroupId = specialistGroupId;
			this.slNo = slNo;
			this.defaultClinicId = defaultClinicId;
			this.defaultDeptId = defaultDeptId;
			this.defaultWardId = defaultWardId;
			this.defaultUnitId = defaultUnitId;
			this.unicodeEmpName = unicodeEmpName;
			this.doctorSignature = doctorSignature;
			this.areasSpeciality = areasSpeciality;
			this.profileUrl = profileUrl;
			this.cdacEmpName = cdacEmpName;
			this.cdacDesignation = cdacDesignation;
			this.cdacDepartment = cdacDepartment;
			this.cdacDob = cdacDob;
			this.cdacDoj = cdacDoj;
			this.cdacDor = cdacDor;
			this.cdacEmpNo = cdacEmpNo;
			this.emailId = emailId;
			this.panVerified = panVerified;
			this.employeeType = employeeType;
			this.employerName = employerName;
			this.isActive = isActive;
			this.deactiveMsg = deactiveMsg;
			this.entryOs = entryOs;
			this.entryOsVersion = entryOsVersion;
			this.entryBrowserName = entryBrowserName;
			this.entryBrowserVer = entryBrowserVer;
			this.versionNo = versionNo;
			this.createdBy = createdBy;
			this.createdFrom = createdFrom;
			this.createdOn = createdOn;
		}
	    
	    
	    


}
