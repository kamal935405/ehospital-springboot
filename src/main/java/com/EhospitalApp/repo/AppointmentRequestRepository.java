package com.EhospitalApp.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.AppointmentRequest;

@Repository
public interface AppointmentRequestRepository  extends JpaRepository<AppointmentRequest, BigDecimal> {

    @Query("SELECT a FROM AppointmentRequest a " +
           "WHERE a.mobileNo = :mobileNo " +
           "AND a.appDate < CURRENT_DATE " +
           "ORDER BY a.reqDate DESC")
    List<AppointmentRequest> findPastAppointments(@Param("mobileNo") String mobileNo);
    
    
    @Query("SELECT a FROM AppointmentRequest a " +
    	       "WHERE a.mobileNo = :mobileNo " +
    	       "AND a.appDate > CURRENT_DATE " +
    	       "ORDER BY a.reqDate ASC")
    List<Object> findUpcomingAppointments(@Param("mobileNo") String mobileNo);
    
    
    @Query("SELECT a FROM AppointmentRequest a WHERE a.regNo = :regNo AND a.appDate < CURRENT_DATE")
    List<AppointmentRequest> findPastAppointmentsByRegNo(@Param("regNo") String regNo);
    
    
    @Query("SELECT a FROM AppointmentRequest a " +
    	       "WHERE a.regNo = :regNo " +
    	       "AND a.appDate >= CURRENT_DATE " +
    	       "ORDER BY a.reqDate ASC")
    	List<AppointmentRequest> findTodayAndUpcomingAppointmentsByRegNo(@Param("regNo") String regNo);


    @Query("""
    	    SELECT a FROM AppointmentRequest a
    	    WHERE a.mobileNo = :mobileNo
    	      AND a.appDate >= CURRENT_DATE
    	    ORDER BY a.reqDate ASC
    	""")
    	List<AppointmentRequest> findUpcomingAppointmentsByMobile(@Param("mobileNo") String mobileNo);






}
