package com.EhospitalApp.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.EhospitalApp.dto.DischargeTemplateId;
import com.EhospitalApp.models.DischargeTemplate;

@Repository
public interface DischargeTemplateRepository extends JpaRepository<DischargeTemplate, DischargeTemplateId> {
    
    Optional<DischargeTemplate> findByHospitalIdAndTemplateId(Integer hospitalId, Integer templateId);
}
