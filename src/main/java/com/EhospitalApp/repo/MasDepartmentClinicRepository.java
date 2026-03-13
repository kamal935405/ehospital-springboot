package com.EhospitalApp.repo;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasDepartmentClinic;
import com.EhospitalApp.models.MasDepartmentClinicId;

@Repository
public interface MasDepartmentClinicRepository extends JpaRepository<MasDepartmentClinic, MasDepartmentClinicId> {
	
	

	@Query(value = "SELECT clinic_id, get_clinic_name(hospital_id, clinic_id) AS clinic_name "
			+ "FROM appointment.mas_department_clinic "
			+ "WHERE hospital_id = :hospitalId AND dept_id = :deptId", nativeQuery = true)
	List<Map<String, Object>> findClinicsByDeptAndHospital(@Param("hospitalId") Integer hospitalId,
			@Param("deptId") Integer deptId);

}
