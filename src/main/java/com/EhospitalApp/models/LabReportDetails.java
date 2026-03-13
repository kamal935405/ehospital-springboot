package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.time.LocalDateTime;
import org.hibernate.annotations.Type;

@Entity
@Table(name = "lab_report_details", schema = "laboratory")
public class LabReportDetails {

    @EmbeddedId
    private LabReportDetailsId id;


    @Column(name = "sample_no")
    private BigDecimal sampleNo;

    @Column(name = "sample_year")
    private Integer sampleYear;

    @Column(name = "lab_id")
    private Integer labId;

    @Column(name = "sub_centre_id")
    private Integer subCentreId;

    @Lob
    @Column(name = "report_str")
    private String reportStr;

    @Column(name = "is_annalizer")
    private Integer isAnnalizer;

    @Column(name = "sample_collection_date")
    private OffsetDateTime sampleCollectionDate;

    @Column(name = "lab_name")
    private String labName;

    @Column(name = "lab_report_data", columnDefinition = "json")
    private String labReportData;

    @Column(name = "entry_time")
    private OffsetDateTime entryTime;

    @Column(name = "update_file_time")
    private LocalDateTime updateFileTime;

    @Column(name = "update_reason")
    private String updateReason;

    @Column(name = "pdf_report_done")
    private Integer pdfReportDone;

    @Column(name = "p_mobile_no")
    private String pMobileNo;

    @Column(name = "p_visit_no")
    private Integer pVisitNo;

    @Column(name = "obs_entry_time")
    private LocalDateTime obsEntryTime;

    @Column(name = "verify_time")
    private OffsetDateTime verifyTime;

    @Column(name = "report_status")
    private Integer reportStatus;

    @Column(name = "sample_received_time")
    private OffsetDateTime sampleReceivedTime;

    @Column(name = "p_name")
    private String pName;

    @Column(name = "p_address")
    private String pAddress;

    @Column(name = "p_age")
    private String pAge;

    @Column(name = "p_sex")
    private String pSex;

    @Column(name = "sample_type_desc")
    private String sampleTypeDesc;

    @Column(name = "obs_receive_user")
    private Integer obsReceiveUser;

    @Column(name = "obs_entry_user")
    private Integer obsEntryUser;

    @Column(name = "obs_verify_user")
    private Integer obsVerifyUser;

    @Column(name = "over_all_comment")
    private String overAllComment;

    // Getters and setters

    public LabReportDetailsId getId() {
        return id;
    }

    public void setId(LabReportDetailsId id) {
        this.id = id;
    }

  

    public BigDecimal getSampleNo() {
        return sampleNo;
    }

    public void setSampleNo(BigDecimal sampleNo) {
        this.sampleNo = sampleNo;
    }

    public Integer getSampleYear() {
        return sampleYear;
    }

    public void setSampleYear(Integer sampleYear) {
        this.sampleYear = sampleYear;
    }

    public Integer getLabId() {
        return labId;
    }

    public void setLabId(Integer labId) {
        this.labId = labId;
    }

    public Integer getSubCentreId() {
        return subCentreId;
    }

    public void setSubCentreId(Integer subCentreId) {
        this.subCentreId = subCentreId;
    }

    public String getReportStr() {
        return reportStr;
    }

    public void setReportStr(String reportStr) {
        this.reportStr = reportStr;
    }

    public Integer getIsAnnalizer() {
        return isAnnalizer;
    }

    public void setIsAnnalizer(Integer isAnnalizer) {
        this.isAnnalizer = isAnnalizer;
    }

    public OffsetDateTime getSampleCollectionDate() {
        return sampleCollectionDate;
    }

    public void setSampleCollectionDate(OffsetDateTime sampleCollectionDate) {
        this.sampleCollectionDate = sampleCollectionDate;
    }

    public String getLabName() {
        return labName;
    }

    public void setLabName(String labName) {
        this.labName = labName;
    }

    public String getLabReportData() {
        return labReportData;
    }

    public void setLabReportData(String labReportData) {
        this.labReportData = labReportData;
    }

    public OffsetDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(OffsetDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public LocalDateTime getUpdateFileTime() {
        return updateFileTime;
    }

    public void setUpdateFileTime(LocalDateTime updateFileTime) {
        this.updateFileTime = updateFileTime;
    }

    public String getUpdateReason() {
        return updateReason;
    }

    public void setUpdateReason(String updateReason) {
        this.updateReason = updateReason;
    }

    public Integer getPdfReportDone() {
        return pdfReportDone;
    }

    public void setPdfReportDone(Integer pdfReportDone) {
        this.pdfReportDone = pdfReportDone;
    }

    public String getPMobileNo() {
        return pMobileNo;
    }

    public void setPMobileNo(String pMobileNo) {
        this.pMobileNo = pMobileNo;
    }

    public Integer getPVisitNo() {
        return pVisitNo;
    }

    public void setPVisitNo(Integer pVisitNo) {
        this.pVisitNo = pVisitNo;
    }

    public LocalDateTime getObsEntryTime() {
        return obsEntryTime;
    }

    public void setObsEntryTime(LocalDateTime obsEntryTime) {
        this.obsEntryTime = obsEntryTime;
    }

    public OffsetDateTime getVerifyTime() {
        return verifyTime;
    }

    public void setVerifyTime(OffsetDateTime verifyTime) {
        this.verifyTime = verifyTime;
    }

    public Integer getReportStatus() {
        return reportStatus;
    }

    public void setReportStatus(Integer reportStatus) {
        this.reportStatus = reportStatus;
    }

    public OffsetDateTime getSampleReceivedTime() {
        return sampleReceivedTime;
    }

    public void setSampleReceivedTime(OffsetDateTime sampleReceivedTime) {
        this.sampleReceivedTime = sampleReceivedTime;
    }

    public String getPName() {
        return pName;
    }

    public void setPName(String pName) {
        this.pName = pName;
    }

    public String getPAddress() {
        return pAddress;
    }

    public void setPAddress(String pAddress) {
        this.pAddress = pAddress;
    }

    public String getPAge() {
        return pAge;
    }

    public void setPAge(String pAge) {
        this.pAge = pAge;
    }

    public String getPSex() {
        return pSex;
    }

    public void setPSex(String pSex) {
        this.pSex = pSex;
    }

    public String getSampleTypeDesc() {
        return sampleTypeDesc;
    }

    public void setSampleTypeDesc(String sampleTypeDesc) {
        this.sampleTypeDesc = sampleTypeDesc;
    }

    public Integer getObsReceiveUser() {
        return obsReceiveUser;
    }

    public void setObsReceiveUser(Integer obsReceiveUser) {
        this.obsReceiveUser = obsReceiveUser;
    }

    public Integer getObsEntryUser() {
        return obsEntryUser;
    }

    public void setObsEntryUser(Integer obsEntryUser) {
        this.obsEntryUser = obsEntryUser;
    }

    public Integer getObsVerifyUser() {
        return obsVerifyUser;
    }

    public void setObsVerifyUser(Integer obsVerifyUser) {
        this.obsVerifyUser = obsVerifyUser;
    }

    public String getOverAllComment() {
        return overAllComment;
    }

    public void setOverAllComment(String overAllComment) {
        this.overAllComment = overAllComment;
    }
}
