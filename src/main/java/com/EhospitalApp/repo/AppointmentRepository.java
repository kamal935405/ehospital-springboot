package com.EhospitalApp.repo;

import java.math.BigDecimal;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.FixAppointmentResult;
import com.EhospitalApp.dto.PatientAppointmentRequestDTO;
import com.EhospitalApp.models.AppointmentEntity;

@Repository
public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long>{
	
	
	@Procedure(name = "save_fix_appointment")
    FixAppointmentResult saveFixAppointment(
            Integer hosId,
            Integer deptId,
            Integer unitId,
            Integer clinicId,
            Integer roomId,
            Integer docId,
            String appDate,
            String regNo,
            String tmpAppId,
            Integer uid,
            String entSystem,
            Integer appType,
            Integer appCat,
            String appTimeStr,
            String isAutoDoc,
            String isWithUhid,
            Integer entrySource,
            BigDecimal aadhaarId,
            String blankText,
            String hid,
            Integer webEntSource,
            String preRegNo,
            String aadhaarImg
    );
	
	
	
	
	//BigDecimal registerNewPatientAppointment(PatientAppointmentRequestDTO dto);
	
}
 