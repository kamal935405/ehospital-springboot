package com.EhospitalApp.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasEmployee;

@Repository
public interface MasEmployeeRepository extends JpaRepository<MasEmployee, String> {

	@Query("SELECT e FROM MasEmployee e WHERE CAST(e.employeeId AS string) = :employeeId")
	Optional<MasEmployee> findByEmployeeId(@Param("employeeId") String employeeId);

}
