package com.EhospitalApp.service;

import org.springframework.stereotype.Service;

import com.EhospitalApp.models.MasSubtest;
import com.EhospitalApp.repo.MasSubtestRepository;

@Service
public class MasSubtestService {

	private final MasSubtestRepository masSubtestRepository;

	public MasSubtestService(MasSubtestRepository masSubtestRepository) {
		this.masSubtestRepository = masSubtestRepository;
	}
	
	public String getSubTestName(Integer testId, Integer subTestId, Integer hospitalId) {

	    return masSubtestRepository
	            .findByIdTestIdAndIdSubTestIdAndIdHospitalId(testId, subTestId, hospitalId)
	            .map(MasSubtest::getSubTestName)
	            .orElse(null);
	}

}
