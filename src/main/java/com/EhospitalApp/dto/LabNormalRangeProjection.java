package com.EhospitalApp.dto;

import java.math.BigDecimal;

public interface LabNormalRangeProjection {
	
	BigDecimal getNormalLowerRange();
    BigDecimal getNormalUpperRange();
    Integer getUnitId();
    String getUnit();
    String getAgeDependentYn();
    Short getAgeLow();
    String getAgeLowUnit();
    Short getAgeUp();
    String getAgeUpUnit();
    String getSexDependentYn();
    Short getSex();
    String getOtherConstrainYn();
    String getOtherConstrain();
    String getSpclRemark();
    String getNormalRangeFlg();
    String getOtherConstrainText();

}
