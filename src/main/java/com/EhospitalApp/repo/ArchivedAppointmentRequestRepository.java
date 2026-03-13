package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.ArchivedAppointmentRequest;

@Repository
public interface ArchivedAppointmentRequestRepository extends JpaRepository<ArchivedAppointmentRequest, BigDecimal> {

	@Query("SELECT a FROM ArchivedAppointmentRequest a " + "WHERE a.mobileNo = :mobileNo "
			+ "AND a.appDate < CURRENT_DATE " + "ORDER BY a.appDate DESC")
	List<ArchivedAppointmentRequest> findPastAppointments(@Param("mobileNo") String mobileNo);

	@Query("SELECT a FROM ArchivedAppointmentRequest a WHERE a.regNo = :regNo AND a.appDate < CURRENT_DATE")
	List<ArchivedAppointmentRequest> findPastAppointmentsByRegNo(@Param("regNo") String regNo);

}
