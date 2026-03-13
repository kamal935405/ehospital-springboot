package com.EhospitalApp.util;

import org.springframework.stereotype.Component;

import com.EhospitalApp.dto.LabSampleHeaderDTO;
import com.EhospitalApp.dto.LabSampleHeaderProjection;

@Component
public class LabSampleHeaderMapper {

    public LabSampleHeaderDTO toDto(LabSampleHeaderProjection p) {
    	
        LabSampleHeaderDTO dto = new LabSampleHeaderDTO();

        String mobile = p.getPContactdetails();
        if (mobile != null) {
            mobile = mobile.replace("^", "");
            if (mobile.length() > 10) {
                mobile = mobile.substring(0, 10);
            }
        }

        String orderByName = p.getOrderByName();
        if (orderByName != null && orderByName.contains("~")) {
            orderByName = orderByName.split("~")[1];
        }

        dto.setDailySampleNo(p.getDailySamplenoStr());
        dto.setSampleYear(p.getSampleYear());
        dto.setStatus(p.getStatus());

        dto.setLabCentreId(p.getLabCentreId());
        dto.setLabCentreName(p.getLabCentreName());
        dto.setLabName(p.getLabName());
        dto.setLabId(p.getLabId());
        dto.setLabReferenceNo(p.getLabReferenceNo());

        dto.setReceiveTime(p.getReceiveTime());
        dto.setOrderDate(p.getOrderDate());

        dto.setRegNo(p.getRegNo());
        dto.setPatientName(p.getPatientName());
        dto.setPatientAddress(p.getPAddress());
        dto.setSex(p.getSex());
        dto.setMobileNo(mobile);
        dto.setMrdNo(p.getMrdNo());
        dto.setFilePosition(p.getPFilePosition());
        dto.setDob(p.getPDob() != null ? p.getPDob().toString() : null);

        dto.setDeptId(p.getDeptId());
        dto.setDeptName(p.getDeptName());
        dto.setWardId(p.getWardId());
        dto.setWardName(p.getWardName());
        dto.setUnitId(p.getUnitId());
        dto.setUnitName(p.getUnitName());
        dto.setUnitInCharge(p.getUnitIncharge());

        dto.setOrderByName(orderByName);
        dto.setIsShared(p.getIsShared());
        dto.setSrfId(p.getSrfId());

        return dto;
    }
}
