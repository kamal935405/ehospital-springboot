package com.EhospitalApp.models;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "mas_ward", schema = "public")
@IdClass(MasWardPK.class)
public class MasWard implements Serializable{
	
	 @Id
	    @Column(name = "hospital_id", nullable = false)
	    private Integer hospitalId;

	    @Id
	    @Column(name = "ward_id", nullable = false)
	    private BigDecimal wardId;

	    @Column(name = "ward_name")
	    private String wardName;

	    @Column(name = "location_id")
	    private BigDecimal locationId;

	    @Column(name = "sex_id")
	    private String sexId;

	    @Column(name = "tot_bed_no")
	    private BigDecimal totBedNo;

	    @Column(name = "is_casualty")
	    private Integer isCasualty = 0;

	    @Column(name = "bed_mandatory")
	    private Integer bedMandatory = 1;

	    @Column(name = "tot_asosiative_bed_no")
	    private BigDecimal totAsosiativeBedNo;

	    @Column(name = "is_block")
	    private Integer isBlock = 0;

	    @Column(name = "dietary_group")
	    private Integer dietaryGroup = 0;

	    @Column(name = "dp_p_cat_id")
	    private Integer dpPCatId = 0;

	    @Column(name = "dp_p_sub_cat_id")
	    private Integer dpPSubCatId = 0;

	    @Column(name = "dietary_super_group")
	    private Integer dietarySuperGroup = 1;

	    @Column(name = "ward_type")
	    private Integer wardType = 2;

	    @Column(name = "auto_diet_sheet")
	    private Boolean autoDietSheet = false;

	    @Column(name = "centre_id")
	    private Integer centreId = 0;

	    @Column(name = "centre_name", length = 200)
	    private String centreName;

		public Integer getHospitalId() {
			return hospitalId;
		}

		public void setHospitalId(Integer hospitalId) {
			this.hospitalId = hospitalId;
		}

		public BigDecimal getWardId() {
			return wardId;
		}

		public void setWardId(BigDecimal wardId) {
			this.wardId = wardId;
		}

		public String getWardName() {
			return wardName;
		}

		public void setWardName(String wardName) {
			this.wardName = wardName;
		}

		public BigDecimal getLocationId() {
			return locationId;
		}

		public void setLocationId(BigDecimal locationId) {
			this.locationId = locationId;
		}

		public String getSexId() {
			return sexId;
		}

		public void setSexId(String sexId) {
			this.sexId = sexId;
		}

		public BigDecimal getTotBedNo() {
			return totBedNo;
		}

		public void setTotBedNo(BigDecimal totBedNo) {
			this.totBedNo = totBedNo;
		}

		public Integer getIsCasualty() {
			return isCasualty;
		}

		public void setIsCasualty(Integer isCasualty) {
			this.isCasualty = isCasualty;
		}

		public Integer getBedMandatory() {
			return bedMandatory;
		}

		public void setBedMandatory(Integer bedMandatory) {
			this.bedMandatory = bedMandatory;
		}

		public BigDecimal getTotAsosiativeBedNo() {
			return totAsosiativeBedNo;
		}

		public void setTotAsosiativeBedNo(BigDecimal totAsosiativeBedNo) {
			this.totAsosiativeBedNo = totAsosiativeBedNo;
		}

		public Integer getIsBlock() {
			return isBlock;
		}

		public void setIsBlock(Integer isBlock) {
			this.isBlock = isBlock;
		}

		public Integer getDietaryGroup() {
			return dietaryGroup;
		}

		public void setDietaryGroup(Integer dietaryGroup) {
			this.dietaryGroup = dietaryGroup;
		}

		public Integer getDpPCatId() {
			return dpPCatId;
		}

		public void setDpPCatId(Integer dpPCatId) {
			this.dpPCatId = dpPCatId;
		}

		public Integer getDpPSubCatId() {
			return dpPSubCatId;
		}

		public void setDpPSubCatId(Integer dpPSubCatId) {
			this.dpPSubCatId = dpPSubCatId;
		}

		public Integer getDietarySuperGroup() {
			return dietarySuperGroup;
		}

		public void setDietarySuperGroup(Integer dietarySuperGroup) {
			this.dietarySuperGroup = dietarySuperGroup;
		}

		public Integer getWardType() {
			return wardType;
		}

		public void setWardType(Integer wardType) {
			this.wardType = wardType;
		}

		public Boolean getAutoDietSheet() {
			return autoDietSheet;
		}

		public void setAutoDietSheet(Boolean autoDietSheet) {
			this.autoDietSheet = autoDietSheet;
		}

		public Integer getCentreId() {
			return centreId;
		}

		public void setCentreId(Integer centreId) {
			this.centreId = centreId;
		}

		public String getCentreName() {
			return centreName;
		}

		public void setCentreName(String centreName) {
			this.centreName = centreName;
		}
	
	    
	    

}
