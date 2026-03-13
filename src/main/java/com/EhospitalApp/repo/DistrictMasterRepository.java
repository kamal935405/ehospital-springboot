package com.EhospitalApp.repo;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.DistrictMaster;

@Repository
public interface DistrictMasterRepository extends JpaRepository<DistrictMaster, Integer> {

    Optional<DistrictMaster> findByDistrictLgdCode(Integer districtLgdCode);
    
    List<DistrictMaster> findByStateCode(Integer stateCode);

}

