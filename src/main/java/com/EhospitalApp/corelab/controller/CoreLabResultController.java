package com.EhospitalApp.corelab.controller;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.corelab.service.CoreLabResultService;

//@RestController
@RequestMapping("/api/corelab")
public class CoreLabResultController {

	@Autowired
	private CoreLabResultService coreLabResultService;
	
	
	@GetMapping("/report")
    public String getCoreLabReport(
        @RequestParam("slno") BigDecimal slno,
        @RequestParam("year") Integer year,
        @RequestParam("hospitalId") Integer hospitalId
    ) {
        Optional<String> reportStr = coreLabResultService.getReportPdf(slno, year, hospitalId);
        return reportStr.orElse("Report not found");
    }

}
