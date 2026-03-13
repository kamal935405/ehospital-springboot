package com.EhospitalApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.LabNormalRangeProjection;
import com.EhospitalApp.repo.LabNomalRangesIdicationsRepository;

@Service
public class LabNormalRangesIndicationsService {

	@Autowired
	private LabNomalRangesIdicationsRepository idicationsRepository;

	public List<LabNormalRangeProjection> getLabNormalRanges(int testId, int subTestId, int hospitalId, int sexInt,
			boolean isGenderAll) {
		return idicationsRepository.findRangesWithGenderCheck(testId, subTestId, hospitalId, sexInt, isGenderAll);
	}

}
