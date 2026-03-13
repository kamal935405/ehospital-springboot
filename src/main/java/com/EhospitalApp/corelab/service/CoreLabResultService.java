package com.EhospitalApp.corelab.service;

import java.math.BigDecimal;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.corelab.repo.CoreLabResultRepository;

@Service
public class CoreLabResultService {
	

    @Autowired
    private CoreLabResultRepository coreLabResultRepository;
    

    public Optional<String> getReportPdf(BigDecimal slno, Integer year, Integer hospitalId) {
        return coreLabResultRepository.findReportPdfFile(slno, year, hospitalId);
    }

}
