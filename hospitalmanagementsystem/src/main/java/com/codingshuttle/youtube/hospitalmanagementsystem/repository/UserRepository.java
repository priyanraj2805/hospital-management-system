package com.codingshuttle.youtube.hospitalmanagementsystem.repository;

import com.codingshuttle.youtube.hospitalmanagementsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {


  Optional<User> findByUsername(String username);
}