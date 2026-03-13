package com.EhospitalApp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.models.MasHospitalCentre;

@Repository
public interface MasHospitalCentreRepository extends JpaRepository<MasHospitalCentre, Integer> {

    List<MasHospitalCentre> findByHospitalIdOrderByCentreNameAsc(Integer hospitalId);
}
