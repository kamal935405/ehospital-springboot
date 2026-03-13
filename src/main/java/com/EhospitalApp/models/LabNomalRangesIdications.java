package com.EhospitalApp.models;

import java.math.BigDecimal;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mas_lab_nomal_range_idications")
public class LabNomalRangesIdications {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long template_sl_no;

	private int header_grp_no;
	private int observation_caption_no;
	private short display_order;
	private BigDecimal sl_no;
	private BigDecimal normal_lower_range;
	private BigDecimal normal_upper_range;
	private int unit_id;
	private String unit;
	private String age_dependent_yn;
	private short age_low;
	private String age_low_unit;
	private short age_up;
	private String age_up_unit;
	private String sex_dependent_yn;
	private short sex;
	private String other_constrain_yn;
	private String other_constrain;
	private String spcl_remark;
	private String normal_range_flg;
	private String other_constrain_text;
	private int test_id;
	private int subtest_id;
	private String other_comment;
	public long getTemplate_sl_no() {
		return template_sl_no;
	}
	public void setTemplate_sl_no(long template_sl_no) {
		this.template_sl_no = template_sl_no;
	}
	public int getHeader_grp_no() {
		return header_grp_no;
	}
	public void setHeader_grp_no(int header_grp_no) {
		this.header_grp_no = header_grp_no;
	}
	public int getObservation_caption_no() {
		return observation_caption_no;
	}
	public void setObservation_caption_no(int observation_caption_no) {
		this.observation_caption_no = observation_caption_no;
	}
	public short getDisplay_order() {
		return display_order;
	}
	public void setDisplay_order(short display_order) {
		this.display_order = display_order;
	}
	public BigDecimal getSl_no() {
		return sl_no;
	}
	public void setSl_no(BigDecimal sl_no) {
		this.sl_no = sl_no;
	}
	public BigDecimal getNormal_lower_range() {
		return normal_lower_range;
	}
	public void setNormal_lower_range(BigDecimal normal_lower_range) {
		this.normal_lower_range = normal_lower_range;
	}
	public BigDecimal getNormal_upper_range() {
		return normal_upper_range;
	}
	public void setNormal_upper_range(BigDecimal normal_upper_range) {
		this.normal_upper_range = normal_upper_range;
	}
	public int getUnit_id() {
		return unit_id;
	}
	public void setUnit_id(int unit_id) {
		this.unit_id = unit_id;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	public String getAge_dependent_yn() {
		return age_dependent_yn;
	}
	public void setAge_dependent_yn(String age_dependent_yn) {
		this.age_dependent_yn = age_dependent_yn;
	}
	public short getAge_low() {
		return age_low;
	}
	public void setAge_low(short age_low) {
		this.age_low = age_low;
	}
	public String getAge_low_unit() {
		return age_low_unit;
	}
	public void setAge_low_unit(String age_low_unit) {
		this.age_low_unit = age_low_unit;
	}
	public short getAge_up() {
		return age_up;
	}
	public void setAge_up(short age_up) {
		this.age_up = age_up;
	}
	public String getAge_up_unit() {
		return age_up_unit;
	}
	public void setAge_up_unit(String age_up_unit) {
		this.age_up_unit = age_up_unit;
	}
	public String getSex_dependent_yn() {
		return sex_dependent_yn;
	}
	public void setSex_dependent_yn(String sex_dependent_yn) {
		this.sex_dependent_yn = sex_dependent_yn;
	}
	public short getSex() {
		return sex;
	}
	public void setSex(short sex) {
		this.sex = sex;
	}
	public String getOther_constrain_yn() {
		return other_constrain_yn;
	}
	public void setOther_constrain_yn(String other_constrain_yn) {
		this.other_constrain_yn = other_constrain_yn;
	}
	public String getOther_constrain() {
		return other_constrain;
	}
	public void setOther_constrain(String other_constrain) {
		this.other_constrain = other_constrain;
	}
	public String getSpcl_remark() {
		return spcl_remark;
	}
	public void setSpcl_remark(String spcl_remark) {
		this.spcl_remark = spcl_remark;
	}
	public String getNormal_range_flg() {
		return normal_range_flg;
	}
	public void setNormal_range_flg(String normal_range_flg) {
		this.normal_range_flg = normal_range_flg;
	}
	public String getOther_constrain_text() {
		return other_constrain_text;
	}
	public void setOther_constrain_text(String other_constrain_text) {
		this.other_constrain_text = other_constrain_text;
	}
	public int getTest_id() {
		return test_id;
	}
	public void setTest_id(int test_id) {
		this.test_id = test_id;
	}
	public int getSubtest_id() {
		return subtest_id;
	}
	public void setSubtest_id(int subtest_id) {
		this.subtest_id = subtest_id;
	}
	public String getOther_comment() {
		return other_comment;
	}
	public void setOther_comment(String other_comment) {
		this.other_comment = other_comment;
	}
	
	

}
