package com.EhospitalApp.repo;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.EhospitalApp.dto.AppointmentRequestDTO;

import java.math.BigDecimal;
import java.sql.SQLException;


public interface AppointmentFunctionRepository {

	BigDecimal saveAppointment(AppointmentRequestDTO dto) throws SQLException;

}
