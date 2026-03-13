package com.EhospitalApp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.EhospitalApp.repo.DepartmentsRepository;

@Service
public class DepartmentsService {

	@Autowired
	private DepartmentsRepository departmentRepository;

	/*
	 * public List<String> getAllDepartmentsNames() { return
	 * departmentRepository.findAllDepartmentNames(); }
	 */

}
