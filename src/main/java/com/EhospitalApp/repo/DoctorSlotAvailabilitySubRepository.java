package com.EhospitalApp.repo;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.DoctorSlotAvailabilitySub;
import com.EhospitalApp.models.DoctorSlotAvailabilitySubId;

@Repository
public interface DoctorSlotAvailabilitySubRepository extends JpaRepository<DoctorSlotAvailabilitySub, DoctorSlotAvailabilitySubId> {
	
	
	@Query("""
		    SELECT d 
		    FROM DoctorSlotAvailabilitySub d
		    WHERE d.id.hospitalId = :hospitalId
		      AND d.id.appType = :appType
		      AND d.id.deptId = :deptId
		      AND d.isAvailable = true
		      AND d.id.appDate BETWEEN :startDate AND :endDate
		      AND (d.validUpto IS NULL OR d.id.appDate < d.validUpto)
		""")
		List<DoctorSlotAvailabilitySub> findSlotsForRange(
		        @Param("hospitalId") int hospitalId,
		        @Param("deptId") int deptId,
		        @Param("appType") int appType,
		        @Param("startDate") LocalDate startDate,
		        @Param("endDate") LocalDate endDate
		);
	
	
	@Procedure(name = "FollowUpAppointment.saveAppointment")
	Map<String, Object> saveFollowUpAppointment(

	        @Param("in_hospital_id") Integer hospitalId,
	        @Param("in_dept_id") Integer deptId,
	        @Param("in_unit_id") Integer unitId,
	        @Param("in_clinic_id") Integer clinicId,
	        @Param("in_room_id") Integer roomId,
	        @Param("in_doc_id") Integer docId,
	        @Param("in_app_date") Date appDate,
	        @Param("in_reg_no") String regNo,
	        @Param("in_tmp_appid") String tmpAppId,
	        @Param("in_uid") Integer uid,
	        @Param("in_ent_system") String entSystem,
	        @Param("in_app_type") Integer appType,
	        @Param("in_app_cat") Integer appCat,
	        @Param("in_app_time_str") String appTimeStr,
	        @Param("in_is_auto_doc") String isAutoDoc,
	        @Param("in_is_with_uhid") String isWithUhid,
	        @Param("in_entry_source") Integer entrySource
	);

	
	
	
	

	


}
