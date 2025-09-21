package com.learn.user.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.user.entity.UserDetails;
import com.learn.user.repo.UserRepo;
import com.learn.utils.InvalidDataException;
import com.learn.utils.NotFoundException;

@Service
public class UserService {

	@Autowired
	UserRepo repo;

	public List<UserDetails> getAllUserDetails() {
		return repo.findAll();
	}

	public UserDetails createUser(UserDetails user) {
		if (user == null) {
			throw new InvalidDataException("Invalid user details");
		} 
		if (repo.findByUserName(user.getUserName()) != null) {
			throw new InvalidDataException("User details already exists");
		}

		return repo.saveAndFlush(user);
	}

	public UserDetails updateUser(Long id, UserDetails user) {
		if (user == null || user.getId() == null) {
			throw new InvalidDataException("Invalid user details");
		}
		if (repo.existsById(id)) {
			UserDetails updateUserDetails = repo.getReferenceById(id);
			updateUserDetails.setUserName(user.getUserName());
			repo.saveAndFlush(updateUserDetails);
		} else {
			throw new NotFoundException("User Details Not Found");
		}
		return getUserById(id);
	}

	public String deleteUser(Long id) {
		if (repo.existsById(id)) {
			repo.deleteById(id);
			return "User Details deleted Successfully";
		} else {
			throw new NotFoundException("User Details Not Found");
		}

	}

	public UserDetails getUserById(Long id) {

		return repo.findById(id).orElseThrow(() -> new NotFoundException("User Details Not Found " + id));
	}

}
