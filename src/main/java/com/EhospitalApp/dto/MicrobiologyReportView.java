package com.EhospitalApp.dto;

import java.time.OffsetDateTime;

public interface MicrobiologyReportView {

    String getRegNo();
    String getPname();
    String getAge();
    String getPsex();
    String getContactDetails();
    String getTemplateUsed();
    String getSubTestName();
    Integer getTestId();
    Integer getSubTestId();
    Integer getSubTestDisplayOrder();
    String getLoincCode();
    Integer getLabCentreId();

    String getSampleCollectionDateTime();
    String getSampleDate();
    String getVerifyDateTime();
    String getEntryDate();
    String getRequiDate();
    String getPregDate();
    String getSampleReceivedTime();
    String getFinalVerifyDateTime();

    String getIsDescriptiveTemplate();
    Integer getTemplateSlNo();
    String getTemplateCaption();
    String getDescriptiveContents();

    String getSubtestResult();
    String getSubtestResultUnit();
    String getNormalLowerRange();
    String getNormalUpperRange();

    String getDailySampleNoStr();
    Integer getSampleNo();
    Integer getSampleYear();
    String getSampleTypeDesc();
    String getSampleComment();
    Integer getSampleTypeId();

    Integer getLabId();
    String getLabName();

    Integer getPackageTestId();
    Integer getPackageSubTestId();
    String getLabReferenceNo();

    String getObsIndicator();
    Integer getRequiId();
    Integer getRequiYear();

    String getHospitalName();
    String getHospitalAddress1();
    String getHospitalAddress2();
    String getHospitalPin();

    String getPAddress();
    String getMrdNo();
    String getPatientId();
    String getPFilePosition();

    String getWardName();
    Integer getIpdAdmissionId();
    String getBedNo();

    String getEnteredBy();
    String getVerifiedBy();

    String getVerificationComment();
    String getVerifyDoctor();
    String getVerifyDoctorEmpId();

    Integer getLevel1DoctId();
    String getLevel1DoctComment();

    Integer getLevel2DoctId();
    String getLevel2DoctComment();

    String getIsMicrobiology();
    String getDisplayColNameMicroBioType2();
    String getDisplayAntibioticsNameMicroBioType2();

    String getLabSubCentre();
    String getCollectionCenter();

    Integer getProcessStepId();
    String getVerifyYn();

    String getOrderByName();
    OffsetDateTime getExaminationDate();

    Integer getSlNo();
    Integer getSlYear();

    Integer getPsexId();
    Integer getPVisitNo();

    String getRequiComments();
    
    String getUnitName();
    String getUnitIncharge();
    String getDepartment();
    
    String getSpecimenSite();
	String getTestName();
}


