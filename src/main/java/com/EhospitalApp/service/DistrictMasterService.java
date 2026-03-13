package com.EhospitalApp.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.DistrictMasterDTO;
import com.EhospitalApp.models.DistrictMaster;
import com.EhospitalApp.repo.DistrictMasterRepository;

@Service
public class DistrictMasterService {

	private final DistrictMasterRepository repository;

	public DistrictMasterService(DistrictMasterRepository repository) {
		this.repository = repository;
	}

	public Optional<DistrictMaster> getDistrictByLgdCode(Integer lgdCode) {
		return repository.findByDistrictLgdCode(lgdCode);
	}

	public List<DistrictMasterDTO> getDistrictsByStateCode(Integer stateCode) {
		return repository.findByStateCode(stateCode).stream()
				.map(d -> new DistrictMasterDTO(d.getDistrictLgdCode(), d.getDistrictNameEnglish()))
				.collect(Collectors.toList());
	}
}
