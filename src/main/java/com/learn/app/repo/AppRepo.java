package com.learn.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learn.app.entity.Application;

@Repository
public interface AppRepo extends JpaRepository<Application, Long>{

}
