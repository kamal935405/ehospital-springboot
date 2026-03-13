package com.EhospitalApp.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface LabSampleHeaderProjection {

    BigDecimal getSampleNo();
    Integer getSampleYear();
    String getDailySamplenoStr();
    String getStatus();

    Integer getLabCentreId();
    String getLabCentreName();

    String getReceiveTime();
    String getEntryUser();

    String getRegNo();
    BigDecimal getPatientId();
    String getPatientName();
    String getPAddress();
    String getSex();

    Integer getDeptId();
    String getDeptName();
    Integer getWardId();
    String getWardName();
    Integer getUnitId();
    String getUnitName();
    String getUnitIncharge();

    Integer getIsShared();
    String getPContactdetails();
    String getPFilePosition();
    String getMrdNo();

    String getOrderDate();
    String getOrderByName();

    String getLabName();
    Integer getLabId();
    String getLabReferenceNo();
    LocalDate getPDob();
    String getSrfId();
}

