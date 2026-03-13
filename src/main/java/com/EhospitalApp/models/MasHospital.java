package com.EhospitalApp.models;



import jakarta.persistence.*;

@Entity
@Table(name = "mas_hospital")
public class MasHospital {

    @Id
    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "hospital_uid", length = 100, nullable = false)
    private String hospitalUid;

    @Column(name = "hospital_name", length = 100, nullable = false)
    private String hospitalName;

    @Column(name = "subdivcode")
    private Integer subdivCode;

    @Column(name = "blockcode")
    private Integer blockCode;

    @Column(name = "dcode")
    private Integer dCode;

    @Column(name = "scode")
    private Integer sCode;

    @Column(name = "address1", length = 100)
    private String address1;

    @Column(name = "address2", length = 100)
    private String address2;

    @Column(name = "pin", length = 6)
    private String pin;

    @Column(name = "hospital_type_id")
    private Integer hospitalTypeId;

    @Column(name = "country_code")
    private Integer countryCode;

    @Column(name = "landline", length = 15)
    private String landline;

    @Column(name = "fax", length = 15)
    private String fax;

    @Column(name = "is_available")
    private Integer isAvailable = 1;

    @Column(name = "email", length = 50)
    private String email;

    @Column(name = "state_central")
    private Integer stateCentral;

    @Column(name = "hospital_name_desc", length = 500)
    private String hospitalNameDesc;

    @Column(name = "logo_src", length = 500)
    private String logoSrc;

    @Column(name = "isdefault", length = 1)
    private String isDefault;

    @Column(name = "is_cloud", length = 5)
    private String isCloud = "N";

    @Column(name = "ninid")
    private Long ninId;

    @Column(name = "facility_id", length = 100)
    private String facilityId;

    // ------------------ GETTERS AND SETTERS ------------------

    public Integer getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Integer hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalUid() {
        return hospitalUid;
    }

    public void setHospitalUid(String hospitalUid) {
        this.hospitalUid = hospitalUid;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public Integer getSubdivCode() {
        return subdivCode;
    }

    public void setSubdivCode(Integer subdivCode) {
        this.subdivCode = subdivCode;
    }

    public Integer getBlockCode() {
        return blockCode;
    }

    public void setBlockCode(Integer blockCode) {
        this.blockCode = blockCode;
    }

    public Integer getDCode() {
        return dCode;
    }

    public void setDCode(Integer dCode) {
        this.dCode = dCode;
    }

    public Integer getSCode() {
        return sCode;
    }

    public void setSCode(Integer sCode) {
        this.sCode = sCode;
    }

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public String getPin() {
        return pin;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public Integer getHospitalTypeId() {
        return hospitalTypeId;
    }

    public void setHospitalTypeId(Integer hospitalTypeId) {
        this.hospitalTypeId = hospitalTypeId;
    }

    public Integer getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(Integer countryCode) {
        this.countryCode = countryCode;
    }

    public String getLandline() {
        return landline;
    }

    public void setLandline(String landline) {
        this.landline = landline;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public Integer getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(Integer isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getStateCentral() {
        return stateCentral;
    }

    public void setStateCentral(Integer stateCentral) {
        this.stateCentral = stateCentral;
    }

    public String getHospitalNameDesc() {
        return hospitalNameDesc;
    }

    public void setHospitalNameDesc(String hospitalNameDesc) {
        this.hospitalNameDesc = hospitalNameDesc;
    }

    public String getLogoSrc() {
        return logoSrc;
    }

    public void setLogoSrc(String logoSrc) {
        this.logoSrc = logoSrc;
    }

    public String getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(String isDefault) {
        this.isDefault = isDefault;
    }

    public String getIsCloud() {
        return isCloud;
    }

    public void setIsCloud(String isCloud) {
        this.isCloud = isCloud;
    }

    public Long getNinId() {
        return ninId;
    }

    public void setNinId(Long ninId) {
        this.ninId = ninId;
    }

    public String getFacilityId() {
        return facilityId;
    }

    public void setFacilityId(String facilityId) {
        this.facilityId = facilityId;
    }

	public MasHospital() {
		super();
		// TODO Auto-generated constructor stub
	}

	public MasHospital(Integer hospitalId, String hospitalUid, String hospitalName, Integer subdivCode,
			Integer blockCode, Integer dCode, Integer sCode, String address1, String address2, String pin,
			Integer hospitalTypeId, Integer countryCode, String landline, String fax, Integer isAvailable, String email,
			Integer stateCentral, String hospitalNameDesc, String logoSrc, String isDefault, String isCloud, Long ninId,
			String facilityId) {
		super();
		this.hospitalId = hospitalId;
		this.hospitalUid = hospitalUid;
		this.hospitalName = hospitalName;
		this.subdivCode = subdivCode;
		this.blockCode = blockCode;
		this.dCode = dCode;
		this.sCode = sCode;
		this.address1 = address1;
		this.address2 = address2;
		this.pin = pin;
		this.hospitalTypeId = hospitalTypeId;
		this.countryCode = countryCode;
		this.landline = landline;
		this.fax = fax;
		this.isAvailable = isAvailable;
		this.email = email;
		this.stateCentral = stateCentral;
		this.hospitalNameDesc = hospitalNameDesc;
		this.logoSrc = logoSrc;
		this.isDefault = isDefault;
		this.isCloud = isCloud;
		this.ninId = ninId;
		this.facilityId = facilityId;
	}
    
    
}

