package com.EhospitalApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.EhospitalApp.models.BedOccupancy;
import com.EhospitalApp.dto.BedOccupancyProjection;

public interface BedOccupancyRepository extends JpaRepository<BedOccupancy, Long> {

    @Query(value = """
        SELECT 
            coalesce(pre_bed_index,'') || '' || coalesce(bed_index,'') AS bedno
        FROM bed_occupancy 
        INNER JOIN mas_bed 
            ON bed_occupancy.bedid = mas_bed.bedid
            AND bed_occupancy.hospital_id = mas_bed.hospital_id
        WHERE bed_occupancy.releasedate IS NULL
          AND bed_occupancy.reg_no = :regNo
          AND bed_occupancy.ipd_admission_id = :admissionId
          AND bed_occupancy.hospital_id = :hospitalId
        """, nativeQuery = true)
    BedOccupancyProjection findBedDetails(
            @Param("hospitalId") Integer hospitalId,
            @Param("regNo") String regNo,
            @Param("admissionId") Long admissionId
    );
}

