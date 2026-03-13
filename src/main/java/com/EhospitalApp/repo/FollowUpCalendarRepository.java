package com.EhospitalApp.repo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.util.SqlFileReader;

import io.jsonwebtoken.io.IOException;

@Repository
public class FollowUpCalendarRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbc;

    public List<Map<String, Object>> getCalendarData(
            int hospitalId,
            int deptId,
            int appType,
            int unitId,
            int clinicId,
            int docId,
            int calMonth
    ) throws IOException, java.io.IOException {

        // Load SQL from file
        String sql = SqlFileReader.loadSql("static/sql/followUpGetCelenderQuery.sql");

        // Create parameters
        Map<String, Object> params = new HashMap<>();
        params.put("hospitalId", hospitalId);
        params.put("deptId", deptId);
        params.put("appType", appType);
        params.put("unitId", unitId);
        params.put("clinicId", clinicId);
        params.put("docId", docId);
        params.put("calMonth", calMonth);

        return jdbc.queryForList(sql, params);
    }
}

