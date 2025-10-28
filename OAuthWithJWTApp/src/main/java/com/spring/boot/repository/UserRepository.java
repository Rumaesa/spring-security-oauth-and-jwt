package com.spring.boot.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.boot.entity.Employee;

public interface UserRepository extends JpaRepository<Employee, Integer> {
	Optional<Employee> findByUsername(String username);
}
