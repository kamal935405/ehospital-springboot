package com.EhospitalApp.repo;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.NotVisitedDeptProjection;
import com.EhospitalApp.models.Department;

@Repository
public interface DepartmentsRepository extends JpaRepository<Department, String> {

	List<Department> findByHospitalId(int hospitalId);

	@Query(value = """
			SELECT
			    c.centre_name,
			    d.dept_name,
			    d.dept_id, 
			    c.centre_id
			FROM mas_department d
			JOIN mas_hospital_centre c
			    ON c.centre_id = d.default_centre
			WHERE c.centre_id = :centreId
			ORDER BY d.dept_name
			""", nativeQuery = true)
	List<Map<String, Object>> findDepartmentsByCentreId(@Param("centreId") Integer centreId);
	
	@Query(
		    value = "SELECT dept_name FROM mas_department " +
		            "WHERE hospital_id = :hospitalId AND dept_id = :deptId",
		    nativeQuery = true
		)
		String getDeptName(@Param("hospitalId") Integer hospitalId,
		                   @Param("deptId") Integer deptId);

	
	
	
	 @Query(value = """
		        SELECT md.dept_id, md.dept_name as deptName 
		        FROM mas_department md 
		        WHERE md.op_dept_yn = 'Y' 
		        AND md.hospital_id = :hospitalId 
		        AND md.dept_id > 0 
		        AND md.is_clinic = 1
		        AND md.medi_dept_yn = 'Y' 
		        AND md.is_new_appointment_dept = 1 
		        AND md.dept_id NOT IN (
		            SELECT department_id FROM (
		                SELECT RANK() OVER (PARTITION BY department_id, clinic_id ORDER BY t.p_visit_no DESC) as row_num, department_id 
		                FROM (
		                    SELECT pvd.p_visit_no, 
		                           CASE 
		                               WHEN pvd.clinic_id IS NULL THEN COALESCE(appointment.get_pat_clinic_id(pvd.dept_id, pvd.unit_id, pvd.visit_date::DATE, pvd.hospital_id), 0)
		                               WHEN pvd.clinic_id = 0 THEN COALESCE(appointment.get_pat_clinic_id(pvd.dept_id, pvd.unit_id, pvd.visit_date::DATE, pvd.hospital_id), 0)
		                               ELSE COALESCE(pvd.clinic_id, 0) 
		                           END as clinic_id,
		                           COALESCE(pvd.dept_id, 0) as department_id 
		                    FROM patient_visit_detail pvd 
		                    INNER JOIN patient_detail pd ON pd.reg_no = pvd.reg_no AND pd.hospital_id = pvd.hospital_id  
		                    WHERE pvd.reg_no = :regNo 
		                    AND pvd.process_step_id < 10 
		                    AND pd.hospital_id = :hospitalId
		                ) t
		            ) t1 
		            WHERE row_num = 1
		        ) 
		        ORDER BY md.dept_name
		        """, nativeQuery = true)
		    List<NotVisitedDeptProjection> findNotVisitedDepartments(@Param("hospitalId") Integer hospitalId, 
		                                                            @Param("regNo") String regNo);

	 Department findByDeptId(Integer deptId);
}
