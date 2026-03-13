package com.EhospitalApp.repo;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.EhospitalApp.models.AppointmentRequestMainTable;

@Repository
public interface AppointmentRequestMainTableRepository extends JpaRepository<AppointmentRequestMainTable, BigDecimal>{

	
	@Query(value = "SELECT * FROM appointment.app_cancel_appointment(:hosId, :appNo, :uid, :entrySystem)", nativeQuery = true)
	Object callCancelAppointment(@Param("hosId") Integer hosId, @Param("appNo") BigDecimal appNo,
			@Param("uid") Integer uid, @Param("entrySystem") String entrySystem);
}
