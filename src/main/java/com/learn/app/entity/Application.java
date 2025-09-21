package com.learn.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class Application {

	@Id
	@GeneratedValue
	private Long id;
	
	@NotBlank (message = "Application Name should not be empty")
	private String appName;
	
}
