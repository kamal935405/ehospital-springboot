package com.EhospitalApp.dto;

public class DischargeTemplateDto {
    private String templateHeader;
    private String templateSubheader;
    private Character isPrintLogo;
    private Character isPrintHospitalDet;
    private Character isPrintTempHeader;
    private Character isPrintTempSubHeader;
    private String templateFooter;

    public DischargeTemplateDto() {}

    public DischargeTemplateDto(String templateHeader, String templateSubheader, 
                              Character isPrintLogo, Character isPrintHospitalDet,
                              Character isPrintTempHeader, Character isPrintTempSubHeader,
                              String templateFooter) {
        this.templateHeader = templateHeader;
        this.templateSubheader = templateSubheader;
        this.isPrintLogo = isPrintLogo;
        this.isPrintHospitalDet = isPrintHospitalDet;
        this.isPrintTempHeader = isPrintTempHeader;
        this.isPrintTempSubHeader = isPrintTempSubHeader;
        this.templateFooter = templateFooter;
    }

    // Getters and Setters
    public String getTemplateHeader() {
        return templateHeader;
    }

    public void setTemplateHeader(String templateHeader) {
        this.templateHeader = templateHeader;
    }

    public String getTemplateSubheader() {
        return templateSubheader;
    }

    public void setTemplateSubheader(String templateSubheader) {
        this.templateSubheader = templateSubheader;
    }

    public Character getIsPrintLogo() {
        return isPrintLogo;
    }

    public void setIsPrintLogo(Character isPrintLogo) {
        this.isPrintLogo = isPrintLogo;
    }

    public Character getIsPrintHospitalDet() {
        return isPrintHospitalDet;
    }

    public void setIsPrintHospitalDet(Character isPrintHospitalDet) {
        this.isPrintHospitalDet = isPrintHospitalDet;
    }

    public Character getIsPrintTempHeader() {
        return isPrintTempHeader;
    }

    public void setIsPrintTempHeader(Character isPrintTempHeader) {
        this.isPrintTempHeader = isPrintTempHeader;
    }

    public Character getIsPrintTempSubHeader() {
        return isPrintTempSubHeader;
    }

    public void setIsPrintTempSubHeader(Character isPrintTempSubHeader) {
        this.isPrintTempSubHeader = isPrintTempSubHeader;
    }

    public String getTemplateFooter() {
        return templateFooter;
    }

    public void setTemplateFooter(String templateFooter) {
        this.templateFooter = templateFooter;
    }
}
