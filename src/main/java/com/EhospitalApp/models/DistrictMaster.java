package com.EhospitalApp.models;


import jakarta.persistence.*;

@Entity
@Table(name = "district_master")
public class DistrictMaster {

    @Id
    @Column(name = "s_no")
    private Integer sNo;

    @Column(name = "state_code")
    private Integer stateCode;

    @Column(name = "state_name")
    private String stateName;

    @Column(name = "district_lgd_code")
    private Integer districtLgdCode;

    @Column(name = "district_name_english")
    private String districtNameEnglish;

    @Column(name = "district_name_local")
    private String districtNameLocal;

    @Column(name = "hierarchy")
    private String hierarchy;

    @Column(name = "short_name")
    private String shortName;

    // Getters and Setters
    public Integer getsNo() { return sNo; }
    public void setsNo(Integer sNo) { this.sNo = sNo; }
    public Integer getStateCode() { return stateCode; }
    public void setStateCode(Integer stateCode) { this.stateCode = stateCode; }
    public String getStateName() { return stateName; }
    public void setStateName(String stateName) { this.stateName = stateName; }
    public Integer getDistrictLgdCode() { return districtLgdCode; }
    public void setDistrictLgdCode(Integer districtLgdCode) { this.districtLgdCode = districtLgdCode; }
    public String getDistrictNameEnglish() { return districtNameEnglish; }
    public void setDistrictNameEnglish(String districtNameEnglish) { this.districtNameEnglish = districtNameEnglish; }
    public String getDistrictNameLocal() { return districtNameLocal; }
    public void setDistrictNameLocal(String districtNameLocal) { this.districtNameLocal = districtNameLocal; }
    public String getHierarchy() { return hierarchy; }
    public void setHierarchy(String hierarchy) { this.hierarchy = hierarchy; }
    public String getShortName() { return shortName; }
    public void setShortName(String shortName) { this.shortName = shortName; }
	public DistrictMaster(Integer sNo, Integer stateCode, String stateName, Integer districtLgdCode,
			String districtNameEnglish, String districtNameLocal, String hierarchy, String shortName) {
		super();
		this.sNo = sNo;
		this.stateCode = stateCode;
		this.stateName = stateName;
		this.districtLgdCode = districtLgdCode;
		this.districtNameEnglish = districtNameEnglish;
		this.districtNameLocal = districtNameLocal;
		this.hierarchy = hierarchy;
		this.shortName = shortName;
	}
	public DistrictMaster() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
    
}

