package com.sadhik.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sadhik.demo.entity.UserEntity;


@Repository
public interface UserRepo extends JpaRepository<UserEntity, Long> {


    
} 
