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
    basePackages = "com.EhospitalApp.lab.repo",
    entityManagerFactoryRef = "labEntityManagerFactory",
    transactionManagerRef = "labTransactionManager"
)
public class LabDbConfig {
	
	 @Autowired
	    @Qualifier("labDataSource")
	    private DataSource labDataSource;

	    @Bean(name = "labEntityManagerFactory")
	    public LocalContainerEntityManagerFactoryBean labEntityManagerFactory(
	            EntityManagerFactoryBuilder builder) {
	        return builder
	                .dataSource(labDataSource)
	                .packages("com.EhospitalApp.lab.models")
	                .persistenceUnit("lab")
	                .build();
	    }

	    @Bean(name = "labTransactionManager")
	    public PlatformTransactionManager labTransactionManager(
	            @Qualifier("labEntityManagerFactory") EntityManagerFactory labEntityManagerFactory) {
	        return new JpaTransactionManager(labEntityManagerFactory);
	    }

}
