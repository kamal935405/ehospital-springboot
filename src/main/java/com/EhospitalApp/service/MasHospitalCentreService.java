package com.EhospitalApp.service;


import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.EhospitalApp.models.MasHospitalCentre;
import com.EhospitalApp.models.OpdCenterVsDepartment;
import com.EhospitalApp.repo.MasHospitalCentreRepository;
import com.EhospitalApp.repo.OpdCenterVsDepartmentRepository;

@Service
public class MasHospitalCentreService {

    private final MasHospitalCentreRepository repository;
    
    private final OpdCenterVsDepartmentRepository opdCenterVsDepartmentRepository;

    public MasHospitalCentreService(MasHospitalCentreRepository repository,OpdCenterVsDepartmentRepository opdCenterVsDepartmentRepository) {
        this.repository = repository;
        this.opdCenterVsDepartmentRepository=opdCenterVsDepartmentRepository;
    }

   
	public Map<String, List<Map<String, Object>>> getAllCentres() {

		List<OpdCenterVsDepartment> centres = opdCenterVsDepartmentRepository.findAll();

		List<Map<String, Object>> centreList = centres.stream()
				.collect(Collectors.toMap(OpdCenterVsDepartment::getCentreId, c -> c, (a, b) -> a, LinkedHashMap::new))
				.values().stream().map(c -> {
					Map<String, Object> map = new LinkedHashMap<>();
					map.put("centre_id", c.getCentreId());
					map.put("centre_name", c.getCentreName());
					return map;
				}).collect(Collectors.toList());

		Map<String, List<Map<String, Object>>> response = new LinkedHashMap<>();
		response.put("centrelist", centreList);
		return response;
	}
}

