package com.learn.user.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.user.entity.UserDetails;

@Repository
public interface UserRepo extends JpaRepository<UserDetails, Long> {
	
	UserDetails findByUserName(String name);

}
