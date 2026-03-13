package com.EhospitalApp.dto;

public class PatientAdmissionProjection {
	
	private Long ipdAdmissionId;
    private String regNo;
    private Integer wardId;
    private String wardname;
    private String gender;
    private String pMobileNo;
    private String name;
    private String admDate;
    private String age;
    private String healthId;
    private String healthIdNo;

    // ✅ Constructor (must match mapping in repository)
    public PatientAdmissionProjection(Long ipdAdmissionId, String regNo, Integer wardId, String wardname,
                                      String gender, String pMobileNo, String name, String admDate,
                                      String age, String healthId, String healthIdNo) {
        this.ipdAdmissionId = ipdAdmissionId;
        this.regNo = regNo;
        this.wardId = wardId;
        this.wardname = wardname;
        this.gender = gender;
        this.pMobileNo = pMobileNo;
        this.name = name;
        this.admDate = admDate;
        this.age = age;
        this.healthId = healthId;
        this.healthIdNo = healthIdNo;
    }

    // ✅ Getters (needed for JSON serialization)
    public Long getIpdAdmissionId() { return ipdAdmissionId; }
    public String getRegNo() { return regNo; }
    public Integer getWardId() { return wardId; }
    public String getWardname() { return wardname; }
    public String getGender() { return gender; }
    public String getPMobileNo() { return pMobileNo; }
    public String getName() { return name; }
    public String getAdmDate() { return admDate; }
    public String getAge() { return age; }
    public String getHealthId() { return healthId; }
    public String getHealthIdNo() { return healthIdNo; }

}
