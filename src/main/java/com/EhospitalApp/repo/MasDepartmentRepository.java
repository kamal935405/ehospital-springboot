package com.EhospitalApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.Department;

@Repository
public interface MasDepartmentRepository extends JpaRepository<Department, Integer> {

}
