package com.EhospitalApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasClinic;

@Repository
public interface MasClinicRepository extends JpaRepository<MasClinic, Integer>{
	
	@Query("SELECT c FROM MasClinic c WHERE c.defaultDept = :deptId AND c.isActive = '1'")
    List<MasClinic> findByDepartmentId(@Param("deptId") Integer deptId);

}
