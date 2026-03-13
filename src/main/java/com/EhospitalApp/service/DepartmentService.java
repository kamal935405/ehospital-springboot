package com.EhospitalApp.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.EhospitalApp.dto.NotVisitedDeptProjection;
import com.EhospitalApp.dto.NotVisitedDeptResponse;
import com.EhospitalApp.models.Department;
import com.EhospitalApp.repo.DepartmentsRepository;
import com.EhospitalApp.repo.OpdCenterVsDepartmentRepository;

@Service
public class DepartmentService {

	private final DepartmentsRepository departmentRepository;

	private final OpdCenterVsDepartmentRepository opdCenterVsDepartmentRepository;

	public DepartmentService(DepartmentsRepository departmentRepository,
			OpdCenterVsDepartmentRepository opdCenterVsDepartmentRepository) {
		
		this.departmentRepository = departmentRepository;
		this.opdCenterVsDepartmentRepository = opdCenterVsDepartmentRepository;
	}

	public List<Department> getDepartments(int hospitalId) {
		return departmentRepository.findByHospitalId(hospitalId);
	}

	public Map<String, List<Map<String, Object>>> getDepartmentsByCentreId(Integer centreId) {
		
		List<Map<String, Object>> deptList = opdCenterVsDepartmentRepository.findDepartmentsByCentreId(4,centreId);

		Map<String, List<Map<String, Object>>> response = new LinkedHashMap<>();
		response.put("departmentlist", deptList);
		return response;
	}

	public List<NotVisitedDeptResponse> getNotVisitedDepartments(Integer hospitalId, String regNo) {
		List<NotVisitedDeptProjection> projections = departmentRepository
				.findNotVisitedDepartments(hospitalId, regNo);

		return projections.stream().map(proj -> new NotVisitedDeptResponse(proj.getDeptId(), proj.getDeptName()))
				.collect(Collectors.toList());
	}

}
