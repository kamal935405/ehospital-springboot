package com.EhospitalApp.config;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.JdbcTemplate;

import com.EhospitalApp.service.DischargeTemplateService;
import com.EhospitalApp.service.IpdPatientBasicDetailService;
import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class DatabaseConfig {

	    @Primary
	    @Bean(name = "primaryDataSource")
	    @ConfigurationProperties(prefix = "spring.datasource")
	    public DataSource primaryDataSource() {
	        return DataSourceBuilder.create()
	                .type(HikariDataSource.class)
	                .build();
	    }

	    @Bean(name = "labDataSource")
	    @ConfigurationProperties(prefix = "lab.datasource")
	    public DataSource labDataSource() {
	        return DataSourceBuilder.create()
	                .type(HikariDataSource.class)
	                .build();
	    }
	    
	    @Bean(name = "medicineDataSource")
	    @ConfigurationProperties(prefix = "medicine.datasource")
	    public DataSource medicineDataSource() {
	        return DataSourceBuilder.create()
	                .type(HikariDataSource.class)
	                .build();
	    }
	    
	    @Bean(name = "radiologyDataSource")
	    @ConfigurationProperties(prefix = "radiology.datasource")
	    public DataSource radiologyDataSource() {
	        return DataSourceBuilder.create()
	                .type(HikariDataSource.class)
	                .build();
	    }
	    
	    @Bean(name = "corelabDataSource")
	    @ConfigurationProperties(prefix = "corelab.datasource")
	    public DataSource corelabDataSource() {
	        return DataSourceBuilder.create()
	                .type(HikariDataSource.class)
	                .build();
	    }
	    
	    @Bean
	    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
	        return new JdbcTemplate(dataSource);
	    }
	    
	    @Bean
	    public DischargeTemplateService dischargeTemplateService(JdbcTemplate jdbcTemplate) {
	        DischargeTemplateService service = new DischargeTemplateService();
	        service.setJdbcTemplate(jdbcTemplate);
	        return service;
	    }
	    
	    
	    @Bean
	    public IpdPatientBasicDetailService ipdPatientBasicDetailService(JdbcTemplate jdbcTemplate) {
	    	IpdPatientBasicDetailService service = new IpdPatientBasicDetailService();
	        service.setJdbcTemplate(jdbcTemplate);
	        return service;
	    }
	    

}
