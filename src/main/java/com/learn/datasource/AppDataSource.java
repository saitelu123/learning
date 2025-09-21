package com.learn.datasource;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "com.learn.app.repo", entityManagerFactoryRef = "AppEntitySourceManager",
transactionManagerRef = "AppTransactionManager")
public class AppDataSource {

	@Bean(name = "AppDataSourceBuild")
	@ConfigurationProperties(value = "spring.datasource.app")
	public DataSource getAppDataSource() {
		return DataSourceBuilder.create().build();
	}
	
	@Bean(name = "AppEntitySourceManager")
	public LocalContainerEntityManagerFactoryBean createFactoryBean(EntityManagerFactoryBuilder builder,
			@Qualifier("AppDataSourceBuild") DataSource dataSource) {
		return builder.dataSource(dataSource).packages("com.learn.app.entity").persistenceUnit("app")
				.build();
	}
	
	@Bean(name = "AppTransactionManager")
	public PlatformTransactionManager transactionManager(
			@Qualifier("AppEntitySourceManager") EntityManagerFactory builder) {
		return new JpaTransactionManager(builder);
	}
}
