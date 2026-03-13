package com.EhospitalApp.dto;


import java.math.BigDecimal;

public class FixAppointmentFollowUpResponseFinalDTO {

    private int errorCode;
    private BigDecimal appointmentId;
    private int queueNo;
    private String deptName;
    private String clinicName;
    private String doctorName;
    private String errorString;
    private String roomName;
    private String appDate;
    private String appTime;
    private String hid;
    private String unitName;
    private String patientName;
    private String sexId;
    private String pDob;
    private String patientCurrentAge;
    private String pAddress;
    private String scode;
    private String pSubCatId;
    private String raceId;
    private String emailAddr;
    private String pMobileNo;
    private String fathersName;
    private String mothersName;
    private String guardianRel;

    public FixAppointmentFollowUpResponseFinalDTO() {
    }

    public FixAppointmentFollowUpResponseFinalDTO(
            int errorCode,
            BigDecimal appointmentId,
            int queueNo,
            String deptName,
            String clinicName,
            String doctorName,
            String errorString,
            String roomName,
            String appDate,
            String appTime,
            String hid,
            String unitName,
            String patientName,
            String sexId,
            String pDob,
            String patientCurrentAge,
            String pAddress,
            String scode,
            String pSubCatId,
            String raceId,
            String emailAddr,
            String pMobileNo,
            String fathersName,
            String mothersName,
            String guardianRel
    ) {
        this.errorCode = errorCode;
        this.appointmentId = appointmentId;
        this.queueNo = queueNo;
        this.deptName = deptName;
        this.clinicName = clinicName;
        this.doctorName = doctorName;
        this.errorString = errorString;
        this.roomName = roomName;
        this.appDate = appDate;
        this.appTime = appTime;
        this.hid = hid;
        this.unitName = unitName;
        this.patientName = patientName;
        this.sexId = sexId;
        this.pDob = pDob;
        this.patientCurrentAge = patientCurrentAge;
        this.pAddress = pAddress;
        this.scode = scode;
        this.pSubCatId = pSubCatId;
        this.raceId = raceId;
        this.emailAddr = emailAddr;
        this.pMobileNo = pMobileNo;
        this.fathersName = fathersName;
        this.mothersName = mothersName;
        this.guardianRel = guardianRel;
    }

    // ⭐ Getters and Setters (generate using IDE if needed)
    
    public int getErrorCode() { return errorCode; }
    public void setErrorCode(int errorCode) { this.errorCode = errorCode; }

    public BigDecimal getAppointmentId() { return appointmentId; }
    public void setAppointmentId(BigDecimal appointmentId) { this.appointmentId = appointmentId; }

    public int getQueueNo() { return queueNo; }
    public void setQueueNo(int queueNo) { this.queueNo = queueNo; }

    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }

    public String getClinicName() { return clinicName; }
    public void setClinicName(String clinicName) { this.clinicName = clinicName; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public String getErrorString() { return errorString; }
    public void setErrorString(String errorString) { this.errorString = errorString; }

    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }

    public String getAppDate() { return appDate; }
    public void setAppDate(String appDate) { this.appDate = appDate; }

    public String getAppTime() { return appTime; }
    public void setAppTime(String appTime) { this.appTime = appTime; }

    public String getHid() { return hid; }
    public void setHid(String hid) { this.hid = hid; }

    public String getUnitName() { return unitName; }
    public void setUnitName(String unitName) { this.unitName = unitName; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getSexId() { return sexId; }
    public void setSexId(String sexId) { this.sexId = sexId; }

    public String getPDob() { return pDob; }
    public void setPDob(String pDob) { this.pDob = pDob; }

    public String getPatientCurrentAge() { return patientCurrentAge; }
    public void setPatientCurrentAge(String patientCurrentAge) { this.patientCurrentAge = patientCurrentAge; }

    public String getPAddress() { return pAddress; }
    public void setPAddress(String pAddress) { this.pAddress = pAddress; }

    public String getScode() { return scode; }
    public void setScode(String scode) { this.scode = scode; }

    public String getPSubCatId() { return pSubCatId; }
    public void setPSubCatId(String pSubCatId) { this.pSubCatId = pSubCatId; }

    public String getRaceId() { return raceId; }
    public void setRaceId(String raceId) { this.raceId = raceId; }

    public String getEmailAddr() { return emailAddr; }
    public void setEmailAddr(String emailAddr) { this.emailAddr = emailAddr; }

    public String getPMobileNo() { return pMobileNo; }
    public void setPMobileNo(String pMobileNo) { this.pMobileNo = pMobileNo; }

    public String getFathersName() { return fathersName; }
    public void setFathersName(String fathersName) { this.fathersName = fathersName; }

    public String getMothersName() { return mothersName; }
    public void setMothersName(String mothersName) { this.mothersName = mothersName; }

    public String getGuardianRel() { return guardianRel; }
    public void setGuardianRel(String guardianRel) { this.guardianRel = guardianRel; }
}

