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
    basePackages = "com.EhospitalApp.corelab.repo",
    entityManagerFactoryRef = "corelabEntityManagerFactory",
    transactionManagerRef = "corelabTransactionManager"
)
public class CoreLabDbConfig {
	
	
	 @Autowired
	    @Qualifier("corelabDataSource")
	    private DataSource corelabDataSource;

	    @Bean(name = "corelabEntityManagerFactory")
	    public LocalContainerEntityManagerFactoryBean corelabEntityManagerFactory(
	            EntityManagerFactoryBuilder builder) {
	        return builder
	                .dataSource(corelabDataSource)
	                .packages("com.EhospitalApp.corelab.models")  
	                .persistenceUnit("corelab")
	                .build();
	    }

	    @Bean(name = "corelabTransactionManager")
	    public PlatformTransactionManager corelabTransactionManager(
	            @Qualifier("corelabEntityManagerFactory") EntityManagerFactory corelabEntityManagerFactory) {
	        return new JpaTransactionManager(corelabEntityManagerFactory);
	    }

}
