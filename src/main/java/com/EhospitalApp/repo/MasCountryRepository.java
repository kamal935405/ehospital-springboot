package com.EhospitalApp.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasCountry;

@Repository
public interface MasCountryRepository extends JpaRepository<MasCountry, Integer>{
	
	

    @Query("SELECT c.countryName FROM MasCountry c WHERE c.countryCode = :countryCode")
    Optional<String> findCountryNameByCountryCode(@Param("countryCode") Integer countryCode);

}
	