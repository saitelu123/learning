package com.learn.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
public class UserDetails {

	@Id
	@GeneratedValue
	private Long id;

	@NotBlank(message = "User Name should not be empty")
	private String userName;
}
