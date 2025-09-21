package com.learn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.user.entity.UserDetails;
import com.learn.user.service.UserService;

public interface UserDetailsController {

	List<UserDetails> getAllUserDetails();

	UserDetails createUser(UserDetails user);

	UserDetails updateUser(Long id, UserDetails user);

	String deleteUser(Long id);

	UserDetails getUserById(Long id);

	@RestController
	@RequestMapping(value = "userDetails")
	class UserDetailsControllerImpl implements UserDetailsController {

		@Autowired
		UserService service;

		@GetMapping("/")
		public List<UserDetails> getAllUserDetails() {
			return service.getAllUserDetails();
		}

		@PostMapping("/")
		public UserDetails createUser(UserDetails user) {
			return service.createUser(user);
		}

		@PutMapping("/{id}")
		public UserDetails updateUser(@PathVariable Long id, UserDetails user) {
			return service.updateUser(id, user);
		}

		@DeleteMapping("/{id}")
		public String deleteUser(@PathVariable Long id) {
			return service.deleteUser(id);
		}

		@GetMapping("/{id}")
		public UserDetails getUserById(@PathVariable Long id) {
			return service.getUserById(id);
		}

	}

}
