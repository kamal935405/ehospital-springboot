package com.EhospitalApp.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.EhospitalApp.repo.MasDepartmentClinicRepository;

@Service
public class MasClinicService {

	@Autowired
	private MasDepartmentClinicRepository masDepartmentClinicRepository;

	public Map<String, Object> getClinicsByDepartmentId(Integer deptId) {

		List<Map<String, Object>> findClinicsByDeptAndHospital = masDepartmentClinicRepository
				.findClinicsByDeptAndHospital(4, deptId);

		List<Map<String, Object>> clinicList = findClinicsByDeptAndHospital.stream().map(c -> {
			Map<String, Object> map = new HashMap<>();
			map.put("clinic_id", c.get("clinic_id"));
			map.put("clinic_name", c.get("clinic_name"));
			return map;
		}).collect(Collectors.toList());

		Map<String, Object> response = new HashMap<>();
		response.put("cliniclist", clinicList);
		return response;
	}

}
