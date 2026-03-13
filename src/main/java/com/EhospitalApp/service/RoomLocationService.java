package com.EhospitalApp.service;

import java.sql.CallableStatement;
import java.sql.Types;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class RoomLocationService {

    private final JdbcTemplate jdbcTemplate;

    public RoomLocationService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String getRoomLocation(Integer hospitalId, Integer roomId) {

        return jdbcTemplate.execute(
                "{ ? = call get_room_name_slip(?, ?) }",
                (CallableStatement cs) -> {
                    cs.registerOutParameter(1, Types.VARCHAR);
                    cs.setInt(2, hospitalId);
                    cs.setInt(3, roomId);
                    cs.execute();
                    return cs.getString(1);
                }
        );
    }
}

