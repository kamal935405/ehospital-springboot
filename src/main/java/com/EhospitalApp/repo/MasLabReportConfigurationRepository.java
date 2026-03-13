package com.EhospitalApp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.EhospitalApp.models.MasLabReportConfiguration;
import java.util.Optional;

public interface MasLabReportConfigurationRepository extends JpaRepository<MasLabReportConfiguration, Long> {

	Optional<MasLabReportConfiguration> findByHospitalIdAndLabCentreId(int hospitalId, int labCentreId);

}
