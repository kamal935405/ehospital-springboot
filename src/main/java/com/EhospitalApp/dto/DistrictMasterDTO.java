package com.EhospitalApp.dto;

public class DistrictMasterDTO {

	private Integer districtLgdCode;
	private String districtNameEnglish;

	public DistrictMasterDTO(Integer districtLgdCode, String districtNameEnglish) {
	        this.districtLgdCode = districtLgdCode;
	        this.districtNameEnglish = districtNameEnglish;
	    }

	public Integer getDistrictLgdCode() {
		return districtLgdCode;
	}

	public String getDistrictNameEnglish() {
		return districtNameEnglish;
	}

}
