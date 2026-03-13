package com.EhospitalApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.MasUnitId;
import com.EhospitalApp.models.MasUnit;

@Repository
public interface MasUnitRepository extends JpaRepository<MasUnit, MasUnitId> {

    @Query("SELECT COUNT(m.id.unitId) FROM MasUnit m WHERE m.deptId = :deptId AND m.id.hospitalId = :hospitalId")
    Integer countUnitsByDeptAndHospital(@Param("deptId") Integer deptId,
                                        @Param("hospitalId") Integer hospitalId);
}
