package com.EhospitalApp.repo;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.OpdCenterVsDepartment;
import com.EhospitalApp.models.OpdCenterVsDepartmentId;

@Repository
public interface OpdCenterVsDepartmentRepository extends JpaRepository<OpdCenterVsDepartment, OpdCenterVsDepartmentId> {

	
	
	@Query(value = "SELECT dept_id, dept_name, centre_id, centre_name " + "FROM opd_center_vs_department "
			+ "WHERE hospital_id = :hospitalId AND centre_id = :centreId " + "ORDER BY dept_name", nativeQuery = true)
	List<Map<String, Object>> findDepartmentsByCentreId(@Param("hospitalId") Integer hospitalId,
			@Param("centreId") Integer centreId);

}
