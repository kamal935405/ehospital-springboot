package com.EhospitalApp.config;

import jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
    basePackages = "com.EhospitalApp.medicine.repo",
    entityManagerFactoryRef = "medicineEntityManagerFactory",
    transactionManagerRef = "medicineTransactionManager"
)
public class MedicineDbConfig {
	
	
	 @Autowired
	    @Qualifier("medicineDataSource")
	    private DataSource medicineDataSource;

	    @Bean(name = "medicineEntityManagerFactory")
	    public LocalContainerEntityManagerFactoryBean medicineEntityManagerFactory(
	            EntityManagerFactoryBuilder builder) {
	        return builder
	                .dataSource(medicineDataSource)
	                .packages("com.EhospitalApp.medicine.models")
	                .persistenceUnit("medicine")
	                .build();
	    }

	    @Bean(name = "medicineTransactionManager")
	    public PlatformTransactionManager medicineTransactionManager(
	            @Qualifier("medicineEntityManagerFactory") EntityManagerFactory medicineEntityManagerFactory) {
	        return new JpaTransactionManager(medicineEntityManagerFactory);
	    }
	

}
