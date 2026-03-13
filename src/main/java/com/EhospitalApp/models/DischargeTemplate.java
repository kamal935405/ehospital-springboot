package com.EhospitalApp.models;

import java.util.Date;

import com.EhospitalApp.dto.DischargeTemplateId;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "discharge_template", schema = "config")
@IdClass(DischargeTemplateId.class)
public class DischargeTemplate {

    @Id
    @Column(name = "template_id")
    private Integer templateId;

    @Id
    @Column(name = "hospital_id")
    private Integer hospitalId;

    @Column(name = "template_caption")
    private String templateCaption;

    @Column(name = "dept_ids")
    private String deptIds;

    @Column(name = "dept_names")
    private String deptNames;

    @Column(name = "ent_date")
    private Date entDate;

    @Column(name = "create_by")
    private Integer createBy;

    @Column(name = "view_order")
    private Integer viewOrder;

    @Column(name = "template_header")
    private String templateHeader;

    @Column(name = "is_active")
    private String isActive;

    @Column(name = "deleted_by")
    private Integer deletedBy;

    @Column(name = "delete_date")
    private Date deleteDate;

    @Column(name = "template_subheader")
    private String templateSubheader = "DISCHARGE REPORT";

    @Column(name = "left_align")
    private Integer leftAlign = 49;

    @Column(name = "right_align")
    private Integer rightAlign = 49;

    @Column(name = "is_print_logo")
    private Character isPrintLogo = 'Y';

    @Column(name = "is_print_hospital_det")
    private Character isPrintHospitalDet = 'Y';

    @Column(name = "is_print_temp_header")
    private Character isPrintTempHeader = 'Y';

    @Column(name = "is_print_temp_sub_header")
    private Character isPrintTempSubHeader = 'Y';

    @Column(name = "template_footer")
    private String templateFooter;

    // Getters and Setters
    public Integer getTemplateId() {
        return templateId;
    }

    public void setTemplateId(Integer templateId) {
        this.templateId = templateId;
    }

    public Integer getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Integer hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getTemplateCaption() {
        return templateCaption;
    }

    public void setTemplateCaption(String templateCaption) {
        this.templateCaption = templateCaption;
    }

    public String getDeptIds() {
        return deptIds;
    }

    public void setDeptIds(String deptIds) {
        this.deptIds = deptIds;
    }

    public String getDeptNames() {
        return deptNames;
    }

    public void setDeptNames(String deptNames) {
        this.deptNames = deptNames;
    }

    public Date getEntDate() {
        return entDate;
    }

    public void setEntDate(Date entDate) {
        this.entDate = entDate;
    }

    public Integer getCreateBy() {
        return createBy;
    }

    public void setCreateBy(Integer createBy) {
        this.createBy = createBy;
    }

    public Integer getViewOrder() {
        return viewOrder;
    }

    public void setViewOrder(Integer viewOrder) {
        this.viewOrder = viewOrder;
    }

    public String getTemplateHeader() {
        return templateHeader;
    }

    public void setTemplateHeader(String templateHeader) {
        this.templateHeader = templateHeader;
    }

    public String getIsActive() {
        return isActive;
    }

    public void setIsActive(String isActive) {
        this.isActive = isActive;
    }

    public Integer getDeletedBy() {
        return deletedBy;
    }

    public void setDeletedBy(Integer deletedBy) {
        this.deletedBy = deletedBy;
    }

    public Date getDeleteDate() {
        return deleteDate;
    }

    public void setDeleteDate(Date deleteDate) {
        this.deleteDate = deleteDate;
    }

    public String getTemplateSubheader() {
        return templateSubheader;
    }

    public void setTemplateSubheader(String templateSubheader) {
        this.templateSubheader = templateSubheader;
    }

    public Integer getLeftAlign() {
        return leftAlign;
    }

    public void setLeftAlign(Integer leftAlign) {
        this.leftAlign = leftAlign;
    }

    public Integer getRightAlign() {
        return rightAlign;
    }

    public void setRightAlign(Integer rightAlign) {
        this.rightAlign = rightAlign;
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
