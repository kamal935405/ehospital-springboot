package com.EhospitalApp.radiology.service;

import org.springframework.stereotype.Service;

import com.EhospitalApp.radiology.dto.RadiologyReportDTO;
import com.EhospitalApp.radiology.models.DiagnosticReportRadiology;
import com.EhospitalApp.radiology.repo.DiagnosticReportRadiologyRepo;
import com.EhospitalApp.util.ApiResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;


import jakarta.persistence.criteria.Predicate;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class RadiologyReportService {
	
	@Autowired
    private DiagnosticReportRadiologyRepo diagnosticReportRadiologyRepo;
	
	
	 public ApiResponse<List<RadiologyReportDTO>> getReportsByRegNo(String regNo) {
	        try {
	            Specification<DiagnosticReportRadiology> spec = (root, query, cb) -> {
	                List<Predicate> predicates = new ArrayList<>();
	                predicates.add(cb.equal(root.get("regNo"), regNo));
	                return cb.and(predicates.toArray(new Predicate[0]));
	            };

	            List<DiagnosticReportRadiology> allReports = this.diagnosticReportRadiologyRepo.findAll(spec);

	            Map<String, DiagnosticReportRadiology> latestReports = allReports.stream().collect(Collectors.toMap(
	                    report -> report.getReportId() + "-" + report.getAccNo(),
	                    Function.identity(),
	                    (existing, replacement) -> existing.getId() > replacement.getId() ? existing : replacement
	            ));

	            List<RadiologyReportDTO> reportDTOs = latestReports.values().stream()
	                    .map(this::toDto)
	                    .collect(Collectors.toList());

	            return new ApiResponse<>(true, "Reports fetched successfully", reportDTOs);

	        } catch (Exception ex) {
	            ex.printStackTrace();
	            return new ApiResponse<>(false, "Error fetching reports: " + ex.getMessage(), null);
	        }
	    }
	
	
	 private RadiologyReportDTO toDto(DiagnosticReportRadiology entity) {
	        RadiologyReportDTO dto = new RadiologyReportDTO();
	        dto.setId(entity.getId());
	        dto.setHospitalId(entity.getHospitalId());
	        dto.setRegNo(entity.getRegNo());
	        dto.setNationalHealthId(entity.getNationalHealthId());
	        dto.setNationalHealthIdNo(entity.getNationalHealthIdNo());
	        dto.setAbhaPatName(entity.getAbhaPatName());
	        dto.setGender(entity.getGender());
	        dto.setAbhaYob(entity.getAbhaYob());
	        dto.setMobileNo(entity.getMobileNo());
	        dto.setPatFName(entity.getPatFName());
	        dto.setPatMName(entity.getPatMName());
	        dto.setPatLName(entity.getPatLName());
	        dto.setCreatedBy(entity.getCreatedBy());
	        dto.setCreatedById(entity.getCreatedById());
	        dto.setCreatedOn(entity.getCreatedOn());
	        dto.setReportId(entity.getReportId());
	        dto.setReportYear(entity.getReportYear());
	        dto.setEntryTime(entity.getEntryTime());
	        dto.setTestDetails(entity.getTestDetails());
	        dto.setProcedureName(entity.getProcedureName());
	        dto.setAccNo(entity.getAccNo());
	       
	        return dto;
	    }


	 public ApiResponse<RadiologyReportDTO> getReportByReportIdOrAccNo(Integer hospitalId, Integer reportId, Integer accNo) {
		    try {
		        Optional<DiagnosticReportRadiology> optional = Optional.empty();
		        if (hospitalId != null) {
		            if (reportId != null) {
		                optional = diagnosticReportRadiologyRepo.findTop1ByHospitalIdAndReportIdOrderByIdDesc(hospitalId, reportId);
		            } else if (accNo != null) {
		                optional = diagnosticReportRadiologyRepo.findTop1ByHospitalIdAndAccNoOrderByIdDesc(hospitalId, accNo);
		            }
		        }

		        if (optional.isPresent()) {
		            RadiologyReportDTO dto = toDto(optional.get()); // Use your mapping method
		            return new ApiResponse<>(true, "Report found", dto);
		        } else {
		            return new ApiResponse<>(false, "No report found with given parameters", null);
		        }
		    } catch (Exception ex) {
		        ex.printStackTrace();
		        return new ApiResponse<>(false, "Error occurred: " + ex.getMessage(), null);
		    }
		}


		/*
		 * public DiagnosticReportRadiology getRawReportByReportIdOrAccNo(Integer
		 * hospitalId, Integer reportId, Integer accNo) {
		 * Optional<DiagnosticReportRadiology> optional = Optional.empty(); if
		 * (hospitalId != null) { if (reportId != null) { optional =
		 * diagnosticReportRadiologyRepo.findTop1ByHospitalIdAndReportIdOrderByIdDesc(
		 * hospitalId, reportId); } else if (accNo != null) { optional =
		 * diagnosticReportRadiologyRepo.findTop1ByHospitalIdAndAccNoOrderByIdDesc(
		 * hospitalId, accNo); } } return optional.orElse(null); }
		 */

	 
	 public String getRawReportByReportIdOrAccNo(Integer hospitalId, Integer reportId, Integer accNo) {
		    Optional<String> optionalReportStr = Optional.empty();

		    if (hospitalId != null) {
		        if (reportId != null) {
		            optionalReportStr = diagnosticReportRadiologyRepo.findTopReportStrByHospitalIdAndReportId(hospitalId, reportId);
		        } else if (accNo != null) {
		            optionalReportStr = diagnosticReportRadiologyRepo.findTopReportStrByHospitalIdAndAccNo(hospitalId, accNo);
		        }
		    }

		    return optionalReportStr.orElse(null);
		}

}
