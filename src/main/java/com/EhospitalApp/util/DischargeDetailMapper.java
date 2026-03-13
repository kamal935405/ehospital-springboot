package com.EhospitalApp.util;

import java.util.List;
import java.util.stream.Collectors;

import com.EhospitalApp.dto.DischargeDetailDto;

public class DischargeDetailMapper {

    public static DischargeDetailDto mapToDto(Object[] result) {
        
    	DischargeDetailDto dto = new DischargeDetailDto();
       
        dto.setEntryTime((String) result[0]);
        dto.setTodayDate((String) result[1]);
        dto.setUserIdNotify((String) result[2]);
        dto.setUserId((String) result[3]);
        dto.setRegNo((String) result[4]);
        dto.setDisMoName((String) result[5]);
        dto.setReleaseCause((String) result[6]);
        dto.setIpdAdmissionIdByGroup((String) result[7]);
        dto.setPatientName((String) result[8]);
        dto.setDeptName((String) result[9]);
        dto.setSexName((String) result[10]);
        dto.setPatientAge((String) result[11]);
        dto.setUnitName((String) result[12]);
        dto.setWardName((String) result[13]);
        dto.setAddress((String) result[14]);
        dto.setDischargeTime((String) result[15]);
        dto.setAdmissionDate((String) result[16]);
        dto.setMobileNo((String) result[17]);
        dto.setNotifyDoctorName((String) result[18]);
        dto.setIsTempId((Integer) result[19]);
        return dto;
    }

    public static List<DischargeDetailDto> mapToDtoList(List<Object[]> results) {
        return results.stream()
                .map(DischargeDetailMapper::mapToDto)
                .collect(Collectors.toList());
    }
}
