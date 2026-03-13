package com.EhospitalApp.controller;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.EhospitalApp.dto.DepartmentSummaryDTO;
import com.EhospitalApp.models.Department;
import com.EhospitalApp.service.DepartmentService;

//@RestController
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping("/departments")
    public ResponseEntity<?> getDepartments(@RequestParam("hospitalId") int hospitalId) {
        List<Department> departments = departmentService.getDepartments(hospitalId);
        
        List<DepartmentSummaryDTO> result = departments.stream()
                .map(dept -> new DepartmentSummaryDTO(dept.getDeptId(), dept.getDeptName()))
                .collect(Collectors.toList());

        Map<String, Object> response = new HashMap<>();
        if (result.isEmpty()) {
            response.put("status", false);
            response.put("message", "No departments found for the given hospital ID.");
            response.put("data", Collections.emptyList());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response.put("status", true);
        response.put("message", "Departments found successfully.");
        response.put("data", result);
        return ResponseEntity.ok(response);
    }
}
