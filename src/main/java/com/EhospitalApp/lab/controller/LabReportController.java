package com.EhospitalApp.lab.controller;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.dto.AnalyzerReportProjection;
import com.EhospitalApp.lab.models.LabObservationEntryMain;
import com.EhospitalApp.service.LabReportService;

//@RestController
//@RequestMapping("/lab-reports-main")
public class LabReportController {
	
	
	@Autowired
	private LabReportService service;
	
	
	@GetMapping("/records")
	public List<AnalyzerReportProjection> getRecords(@RequestParam("sampleQualitySlno") BigDecimal sampleQualitySlno,
			@RequestParam("sampleQualitySlYear") int sampleQualitySlYear, @RequestParam("hospitalId") int hospitalId) {
		 List<AnalyzerReportProjection> recordDetailsForReport = service.getRecordDetailsForReport(sampleQualitySlno, sampleQualitySlYear, hospitalId);
		 return recordDetailsForReport;
	}

}
