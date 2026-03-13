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
    basePackages = "com.EhospitalApp.radiology.repo", 
    entityManagerFactoryRef = "radiologyEntityManagerFactory",
    transactionManagerRef = "radiologyTransactionManager"
)
public class RadiologyDbConfig {
	
	
	 @Autowired
	    @Qualifier("radiologyDataSource")
	    private DataSource radiologyDataSource;

	    @Bean(name = "radiologyEntityManagerFactory")
	    public LocalContainerEntityManagerFactoryBean radiologyEntityManagerFactory(
	            EntityManagerFactoryBuilder builder) {
	        return builder
	                .dataSource(radiologyDataSource)
	                .packages("com.EhospitalApp.radiology.models") // Change this to your entity package
	                .persistenceUnit("radiology")
	                .build();
	    }

	    @Bean(name = "radiologyTransactionManager")
	    public PlatformTransactionManager radiologyTransactionManager(
	            @Qualifier("radiologyEntityManagerFactory") EntityManagerFactory radiologyEntityManagerFactory) {
	        return new JpaTransactionManager(radiologyEntityManagerFactory);
	    }

}
