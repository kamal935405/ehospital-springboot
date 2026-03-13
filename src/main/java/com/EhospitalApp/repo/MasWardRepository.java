package com.EhospitalApp.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasWard;
import com.EhospitalApp.models.MasWardPK;

@Repository
public interface MasWardRepository extends JpaRepository<MasWard, MasWardPK>{
	
	MasWard findByHospitalIdAndWardId(Integer hospitalId, java.math.BigDecimal wardId);

}
