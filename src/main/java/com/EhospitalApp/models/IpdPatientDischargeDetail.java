package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ipd_patient_discharge_detail")
@IdClass(IpdPatientDischargeDetailId.class)
public class IpdPatientDischargeDetail {

    @Id
    @Column(name = "hospital_id", nullable = false)
    private Integer hospitalId;

    @Id
    @Column(name = "ipd_admission_id", nullable = false, precision = 18)
    private BigDecimal ipdAdmissionId;

    @Id
    @Column(name = "reg_no", nullable = false, length = 50)
    private String regNo;

    @Column(name = "dis_date")
    private LocalDateTime disDate;

    @Column(name = "dis_time", length = 20)
    private String disTime;

    @Column(name = "icd", columnDefinition = "text")
    private String icd;

    @Column(name = "disease", columnDefinition = "text")
    private String disease;

    @Column(name = "treatment_given", columnDefinition = "text")
    private String treatmentGiven;

    @Column(name = "patient_cond_on_discharge", columnDefinition = "text")
    private String patientConditionOnDischarge;

    @Column(name = "dis_mo_name", length = 100)
    private String disMoName;

    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "entrytime")
    private LocalDateTime entryTime;

    @Column(name = "canceldate")
    private LocalDateTime cancelDate;

    @Column(name = "canceltime", length = 10)
    private String cancelTime;

    @Column(name = "opd_next_visit_date")
    private LocalDateTime opdNextVisitDate;

    @Column(name = "spl_clinic_next_visit_date")
    private LocalDateTime splClinicNextVisitDate;

    @Column(name = "advice_on_discharge", columnDefinition = "text")
    private String adviceOnDischarge;

    @Column(name = "flag_discharged", length = 1)
    private String flagDischarged = "F";

    @Column(name = "is_temp_id")
    private Integer isTempId = 0;

    @Column(name = "bedid")
    private Integer bedId;

    @Column(name = "bedno")
    private Integer bedNo;

    @Column(name = "ipd_admission_id_by_group", length = 20)
    private String ipdAdmissionIdByGroup;

    @Column(name = "p_initial", length = 10)
    private String pInitial;

    @Column(name = "p_fname", length = 30)
    private String pFname;

    @Column(name = "p_mname", length = 30)
    private String pMname;

    @Column(name = "p_lname", length = 30)
    private String pLname;

    @Column(name = "dis_p_dob")
    private LocalDate disPDob;

    @Column(name = "p_age", columnDefinition = "text")
    private String pAge;

    @Column(name = "dis_p_sex")
    private Integer disPSex;

    @Column(name = "sex_name", length = 10)
    private String sexName;

    @Column(name = "race_id")
    private Integer raceId;

    @Column(name = "race_name", length = 50)
    private String raceName;

    @Column(name = "p_address", length = 350)
    private String pAddress;

    @Column(name = "admission_date")
    private LocalDateTime admissionDate;

    @Column(name = "dept_id")
    private Integer deptId;

    @Column(name = "dept_name", length = 100)
    private String deptName;

    @Column(name = "ward_id")
    private Integer wardId;

    @Column(name = "ward_name", columnDefinition = "text")
    private String wardName;

    @Column(name = "unit_id")
    private Integer unitId;

    @Column(name = "unit_name", length = 40)
    private String unitName;

    @Column(name = "p_mobile_no", length = 20)
    private String pMobileNo;

    @Column(name = "release_cause", length = 10)
    private String releaseCause;

    @Column(name = "icddescr", columnDefinition = "text")
    private String icdDescription;

    @Column(name = "weight", length = 10)
    private String weight;

    @Column(name = "notify_doctor_name", columnDefinition = "text")
    private String notifyDoctorName;

    @Column(name = "consultant_id")
    private Integer consultantId;

    @Column(name = "nurse_remarks", columnDefinition = "text")
    private String nurseRemarks;

    @Column(name = "user_id_notify")
    private Integer userIdNotify = 0;

    @Column(name = "summary_prepared", length = 1)
    private String summaryPrepared = "Y";

    @Column(name = "is_notified", length = 1)
    private String isNotified = "N";

    @Column(name = "pat_age", length = 60)
    private String patientAge;

    @Column(name = "disc_certificate_date")
    private LocalDateTime discCertificateDate;

    @Column(name = "disc_certificate_time", length = 20)
    private String discCertificateTime;

    @Column(name = "certificate_done_by")
    private Integer certificateDoneBy;

    @Column(name = "sometct_diagnosis", columnDefinition = "text")
    private String someTctDiagnosis;

    @Column(name = "psubcatid")
    private Integer pSubCatId;

    @Column(name = "version")
    private Integer version = 1;

    @Column(name = "discharge_report_txt", columnDefinition = "text")
    private String dischargeReportText;

    @Column(name = "national_health_id", length = 50)
    private String nationalHealthId;

    @Column(name = "national_health_id_no", length = 50)
    private String nationalHealthIdNo;

    @Column(name = "p_visit_no")
    private Integer pVisitNo;

    @Column(name = "treating_doc_name", columnDefinition = "text")
    private String treatingDocName;

    @Column(name = "dis_mo_id")
    private Integer disMoId;

    @Column(name = "discharge_options", columnDefinition = "json")
    private String dischargeOptions;

    @Column(name = "summary", columnDefinition = "text")
    private String summary;

    @Column(name = "operative_finding", columnDefinition = "text")
    private String operativeFinding;

    @Column(name = "operation_date", columnDefinition = "text")
    private String operationDate;

    @Column(name = "surgeon_id", columnDefinition = "text")
    private String surgeonId;

    @Column(name = "asst_surgeon_id", columnDefinition = "text")
    private String asstSurgeonId;

    @Column(name = "procedure", columnDefinition = "text")
    private String procedure;

    @Column(name = "treating_doc_id")
    private Integer treatingDocId;

    @Column(name = "short_normal_discharge", length = 2)
    private String shortNormalDischarge;

    @Column(name = "addiction", columnDefinition = "text")
    private String addiction;

    @Column(name = "senior_resident", length = 300)
    private String seniorResident;

    @Column(name = "release_cause_label", columnDefinition = "text")
    private String releaseCauseLabel;

    @Column(name = "diagnosis_remarks", columnDefinition = "text")
    private String diagnosisRemarks;

    @Column(name = "treating_doctors", columnDefinition = "text")
    private String treatingDoctors;

    @Column(name = "concept_id", columnDefinition = "text")
    private String conceptId;

	public Integer getHospitalId() {
		return hospitalId;
	}

	public void setHospitalId(Integer hospitalId) {
		this.hospitalId = hospitalId;
	}

	public BigDecimal getIpdAdmissionId() {
		return ipdAdmissionId;
	}

	public void setIpdAdmissionId(BigDecimal ipdAdmissionId) {
		this.ipdAdmissionId = ipdAdmissionId;
	}

	public String getRegNo() {
		return regNo;
	}

	public void setRegNo(String regNo) {
		this.regNo = regNo;
	}

	public LocalDateTime getDisDate() {
		return disDate;
	}

	public void setDisDate(LocalDateTime disDate) {
		this.disDate = disDate;
	}

	public String getDisTime() {
		return disTime;
	}

	public void setDisTime(String disTime) {
		this.disTime = disTime;
	}

	public String getIcd() {
		return icd;
	}

	public void setIcd(String icd) {
		this.icd = icd;
	}

	public String getDisease() {
		return disease;
	}

	public void setDisease(String disease) {
		this.disease = disease;
	}

	public String getTreatmentGiven() {
		return treatmentGiven;
	}

	public void setTreatmentGiven(String treatmentGiven) {
		this.treatmentGiven = treatmentGiven;
	}

	public String getPatientConditionOnDischarge() {
		return patientConditionOnDischarge;
	}

	public void setPatientConditionOnDischarge(String patientConditionOnDischarge) {
		this.patientConditionOnDischarge = patientConditionOnDischarge;
	}

	public String getDisMoName() {
		return disMoName;
	}

	public void setDisMoName(String disMoName) {
		this.disMoName = disMoName;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public LocalDateTime getEntryTime() {
		return entryTime;
	}

	public void setEntryTime(LocalDateTime entryTime) {
		this.entryTime = entryTime;
	}

	public LocalDateTime getCancelDate() {
		return cancelDate;
	}

	public void setCancelDate(LocalDateTime cancelDate) {
		this.cancelDate = cancelDate;
	}

	public String getCancelTime() {
		return cancelTime;
	}

	public void setCancelTime(String cancelTime) {
		this.cancelTime = cancelTime;
	}

	public LocalDateTime getOpdNextVisitDate() {
		return opdNextVisitDate;
	}

	public void setOpdNextVisitDate(LocalDateTime opdNextVisitDate) {
		this.opdNextVisitDate = opdNextVisitDate;
	}

	public LocalDateTime getSplClinicNextVisitDate() {
		return splClinicNextVisitDate;
	}

	public void setSplClinicNextVisitDate(LocalDateTime splClinicNextVisitDate) {
		this.splClinicNextVisitDate = splClinicNextVisitDate;
	}

	public String getAdviceOnDischarge() {
		return adviceOnDischarge;
	}

	public void setAdviceOnDischarge(String adviceOnDischarge) {
		this.adviceOnDischarge = adviceOnDischarge;
	}

	public String getFlagDischarged() {
		return flagDischarged;
	}

	public void setFlagDischarged(String flagDischarged) {
		this.flagDischarged = flagDischarged;
	}

	public Integer getIsTempId() {
		return isTempId;
	}

	public void setIsTempId(Integer isTempId) {
		this.isTempId = isTempId;
	}

	public Integer getBedId() {
		return bedId;
	}

	public void setBedId(Integer bedId) {
		this.bedId = bedId;
	}

	public Integer getBedNo() {
		return bedNo;
	}

	public void setBedNo(Integer bedNo) {
		this.bedNo = bedNo;
	}

	public String getIpdAdmissionIdByGroup() {
		return ipdAdmissionIdByGroup;
	}

	public void setIpdAdmissionIdByGroup(String ipdAdmissionIdByGroup) {
		this.ipdAdmissionIdByGroup = ipdAdmissionIdByGroup;
	}

	public String getpInitial() {
		return pInitial;
	}

	public void setpInitial(String pInitial) {
		this.pInitial = pInitial;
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

	public LocalDate getDisPDob() {
		return disPDob;
	}

	public void setDisPDob(LocalDate disPDob) {
		this.disPDob = disPDob;
	}

	public String getpAge() {
		return pAge;
	}

	public void setpAge(String pAge) {
		this.pAge = pAge;
	}

	public Integer getDisPSex() {
		return disPSex;
	}

	public void setDisPSex(Integer disPSex) {
		this.disPSex = disPSex;
	}

	public String getSexName() {
		return sexName;
	}

	public void setSexName(String sexName) {
		this.sexName = sexName;
	}

	public Integer getRaceId() {
		return raceId;
	}

	public void setRaceId(Integer raceId) {
		this.raceId = raceId;
	}

	public String getRaceName() {
		return raceName;
	}

	public void setRaceName(String raceName) {
		this.raceName = raceName;
	}

	public String getpAddress() {
		return pAddress;
	}

	public void setpAddress(String pAddress) {
		this.pAddress = pAddress;
	}

	public LocalDateTime getAdmissionDate() {
		return admissionDate;
	}

	public void setAdmissionDate(LocalDateTime admissionDate) {
		this.admissionDate = admissionDate;
	}

	public Integer getDeptId() {
		return deptId;
	}

	public void setDeptId(Integer deptId) {
		this.deptId = deptId;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public Integer getWardId() {
		return wardId;
	}

	public void setWardId(Integer wardId) {
		this.wardId = wardId;
	}

	public String getWardName() {
		return wardName;
	}

	public void setWardName(String wardName) {
		this.wardName = wardName;
	}

	public Integer getUnitId() {
		return unitId;
	}

	public void setUnitId(Integer unitId) {
		this.unitId = unitId;
	}

	public String getUnitName() {
		return unitName;
	}

	public void setUnitName(String unitName) {
		this.unitName = unitName;
	}

	public String getpMobileNo() {
		return pMobileNo;
	}

	public void setpMobileNo(String pMobileNo) {
		this.pMobileNo = pMobileNo;
	}

	public String getReleaseCause() {
		return releaseCause;
	}

	public void setReleaseCause(String releaseCause) {
		this.releaseCause = releaseCause;
	}

	public String getIcdDescription() {
		return icdDescription;
	}

	public void setIcdDescription(String icdDescription) {
		this.icdDescription = icdDescription;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getNotifyDoctorName() {
		return notifyDoctorName;
	}

	public void setNotifyDoctorName(String notifyDoctorName) {
		this.notifyDoctorName = notifyDoctorName;
	}

	public Integer getConsultantId() {
		return consultantId;
	}

	public void setConsultantId(Integer consultantId) {
		this.consultantId = consultantId;
	}

	public String getNurseRemarks() {
		return nurseRemarks;
	}

	public void setNurseRemarks(String nurseRemarks) {
		this.nurseRemarks = nurseRemarks;
	}

	public Integer getUserIdNotify() {
		return userIdNotify;
	}

	public void setUserIdNotify(Integer userIdNotify) {
		this.userIdNotify = userIdNotify;
	}

	public String getSummaryPrepared() {
		return summaryPrepared;
	}

	public void setSummaryPrepared(String summaryPrepared) {
		this.summaryPrepared = summaryPrepared;
	}

	public String getIsNotified() {
		return isNotified;
	}

	public void setIsNotified(String isNotified) {
		this.isNotified = isNotified;
	}

	public String getPatientAge() {
		return patientAge;
	}

	public void setPatientAge(String patientAge) {
		this.patientAge = patientAge;
	}

	public LocalDateTime getDiscCertificateDate() {
		return discCertificateDate;
	}

	public void setDiscCertificateDate(LocalDateTime discCertificateDate) {
		this.discCertificateDate = discCertificateDate;
	}

	public String getDiscCertificateTime() {
		return discCertificateTime;
	}

	public void setDiscCertificateTime(String discCertificateTime) {
		this.discCertificateTime = discCertificateTime;
	}

	public Integer getCertificateDoneBy() {
		return certificateDoneBy;
	}

	public void setCertificateDoneBy(Integer certificateDoneBy) {
		this.certificateDoneBy = certificateDoneBy;
	}

	public String getSomeTctDiagnosis() {
		return someTctDiagnosis;
	}

	public void setSomeTctDiagnosis(String someTctDiagnosis) {
		this.someTctDiagnosis = someTctDiagnosis;
	}

	public Integer getpSubCatId() {
		return pSubCatId;
	}

	public void setpSubCatId(Integer pSubCatId) {
		this.pSubCatId = pSubCatId;
	}

	public Integer getVersion() {
		return version;
	}

	public void setVersion(Integer version) {
		this.version = version;
	}

	public String getDischargeReportText() {
		return dischargeReportText;
	}

	public void setDischargeReportText(String dischargeReportText) {
		this.dischargeReportText = dischargeReportText;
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

	public Integer getpVisitNo() {
		return pVisitNo;
	}

	public void setpVisitNo(Integer pVisitNo) {
		this.pVisitNo = pVisitNo;
	}

	public String getTreatingDocName() {
		return treatingDocName;
	}

	public void setTreatingDocName(String treatingDocName) {
		this.treatingDocName = treatingDocName;
	}

	public Integer getDisMoId() {
		return disMoId;
	}

	public void setDisMoId(Integer disMoId) {
		this.disMoId = disMoId;
	}

	public String getDischargeOptions() {
		return dischargeOptions;
	}

	public void setDischargeOptions(String dischargeOptions) {
		this.dischargeOptions = dischargeOptions;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public String getOperativeFinding() {
		return operativeFinding;
	}

	public void setOperativeFinding(String operativeFinding) {
		this.operativeFinding = operativeFinding;
	}

	public String getOperationDate() {
		return operationDate;
	}

	public void setOperationDate(String operationDate) {
		this.operationDate = operationDate;
	}

	public String getSurgeonId() {
		return surgeonId;
	}

	public void setSurgeonId(String surgeonId) {
		this.surgeonId = surgeonId;
	}

	public String getAsstSurgeonId() {
		return asstSurgeonId;
	}

	public void setAsstSurgeonId(String asstSurgeonId) {
		this.asstSurgeonId = asstSurgeonId;
	}

	public String getProcedure() {
		return procedure;
	}

	public void setProcedure(String procedure) {
		this.procedure = procedure;
	}

	public Integer getTreatingDocId() {
		return treatingDocId;
	}

	public void setTreatingDocId(Integer treatingDocId) {
		this.treatingDocId = treatingDocId;
	}

	public String getShortNormalDischarge() {
		return shortNormalDischarge;
	}

	public void setShortNormalDischarge(String shortNormalDischarge) {
		this.shortNormalDischarge = shortNormalDischarge;
	}

	public String getAddiction() {
		return addiction;
	}

	public void setAddiction(String addiction) {
		this.addiction = addiction;
	}

	public String getSeniorResident() {
		return seniorResident;
	}

	public void setSeniorResident(String seniorResident) {
		this.seniorResident = seniorResident;
	}

	public String getReleaseCauseLabel() {
		return releaseCauseLabel;
	}

	public void setReleaseCauseLabel(String releaseCauseLabel) {
		this.releaseCauseLabel = releaseCauseLabel;
	}

	public String getDiagnosisRemarks() {
		return diagnosisRemarks;
	}

	public void setDiagnosisRemarks(String diagnosisRemarks) {
		this.diagnosisRemarks = diagnosisRemarks;
	}

	public String getTreatingDoctors() {
		return treatingDoctors;
	}

	public void setTreatingDoctors(String treatingDoctors) {
		this.treatingDoctors = treatingDoctors;
	}

	public String getConceptId() {
		return conceptId;
	}

	public void setConceptId(String conceptId) {
		this.conceptId = conceptId;
	}

    
}
