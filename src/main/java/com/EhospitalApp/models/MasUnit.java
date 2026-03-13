package com.EhospitalApp.models;


import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.EhospitalApp.dto.MasUnitId;

@Entity
@Table(name = "mas_unit", schema = "public")
public class MasUnit {

    @EmbeddedId
    private MasUnitId id;

    @Column(name = "unit_name")
    private String unitName;

    @Column(name = "dept_id")
    private Integer deptId;

    @Column(name = "unit_incharge")
    private String unitIncharge;

    @Column(name = "d7")
    private Integer d7;

    @Column(name = "d1")
    private Integer d1;

    @Column(name = "d2")
    private Integer d2;

    @Column(name = "d3")
    private Integer d3;

    @Column(name = "d4")
    private Integer d4;

    @Column(name = "d5")
    private Integer d5;

    @Column(name = "d6")
    private Integer d6;

    @Column(name = "unit_incharge_id")
    private Integer unitInchargeId;

    @Column(name = "isactive")
    private String isActive;

    @Column(name = "unicode_unit_desc")
    private String unicodeUnitDesc;

   
   

    public MasUnitId getId() {
        return id;
    }

    public void setId(MasUnitId id) {
        this.id = id;
    }

    public String getUnitName() {
        return unitName;
    }

    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    public Integer getDeptId() {
        return deptId;
    }

    public void setDeptId(Integer deptId) {
        this.deptId = deptId;
    }

    public String getUnitIncharge() {
        return unitIncharge;
    }

    public void setUnitIncharge(String unitIncharge) {
        this.unitIncharge = unitIncharge;
    }

    public Integer getUnitInchargeId() {
        return unitInchargeId;
    }

    public void setUnitInchargeId(Integer unitInchargeId) {
        this.unitInchargeId = unitInchargeId;
    }

    public String getIsActive() {
        return isActive;
    }

    public void setIsActive(String isActive) {
        this.isActive = isActive;
    }

    public String getUnicodeUnitDesc() {
        return unicodeUnitDesc;
    }

    public void setUnicodeUnitDesc(String unicodeUnitDesc) {
        this.unicodeUnitDesc = unicodeUnitDesc;
    }

   
	public Integer getD7() {
		return d7;
	}

	public void setD7(Integer d7) {
		this.d7 = d7;
	}

	public Integer getD1() {
		return d1;
	}

	public void setD1(Integer d1) {
		this.d1 = d1;
	}

	public Integer getD2() {
		return d2;
	}

	public void setD2(Integer d2) {
		this.d2 = d2;
	}

	public Integer getD3() {
		return d3;
	}

	public void setD3(Integer d3) {
		this.d3 = d3;
	}

	public Integer getD4() {
		return d4;
	}

	public void setD4(Integer d4) {
		this.d4 = d4;
	}

	public Integer getD5() {
		return d5;
	}

	public void setD5(Integer d5) {
		this.d5 = d5;
	}

	public Integer getD6() {
		return d6;
	}

	public void setD6(Integer d6) {
		this.d6 = d6;
	}

	public MasUnit(MasUnitId id, String unitName, Integer deptId, String unitIncharge, Integer d7, Integer d1,
			Integer d2, Integer d3, Integer d4, Integer d5, Integer d6, Integer unitInchargeId, String isActive,
			String unicodeUnitDesc) {
		super();
		this.id = id;
		this.unitName = unitName;
		this.deptId = deptId;
		this.unitIncharge = unitIncharge;
		this.d7 = d7;
		this.d1 = d1;
		this.d2 = d2;
		this.d3 = d3;
		this.d4 = d4;
		this.d5 = d5;
		this.d6 = d6;
		this.unitInchargeId = unitInchargeId;
		this.isActive = isActive;
		this.unicodeUnitDesc = unicodeUnitDesc;
	}

	public MasUnit() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}

