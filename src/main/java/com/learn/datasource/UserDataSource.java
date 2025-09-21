package com.learn.datasource;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "com.learn.user.repo", entityManagerFactoryRef = "UserEntitySourceManager",
transactionManagerRef = "UserTransactionManager")
public class UserDataSource {

	@Bean(name = "UserDataSourceBuild")
	@ConfigurationProperties(value = "spring.datasource.user")
	@Primary
	public DataSource getUserDataSource() {
		return DataSourceBuilder.create().build();
	}
	
	@Bean(name = "UserEntitySourceManager")
	@Primary
	public LocalContainerEntityManagerFactoryBean createFactoryBean(EntityManagerFactoryBuilder builder,
			@Qualifier("UserDataSourceBuild") DataSource dataSource) {
		return builder.dataSource(dataSource).packages("com.learn.user.entity").persistenceUnit("user")
				.build();
	}
	
	@Bean(name = "UserTransactionManager")
	@Primary
	public PlatformTransactionManager transactionManager(
			@Qualifier("UserEntitySourceManager") EntityManagerFactory builder) {
		return new JpaTransactionManager(builder);
	}
}
