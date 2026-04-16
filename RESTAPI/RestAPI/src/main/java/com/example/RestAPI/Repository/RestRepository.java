package com.example.RestAPI.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.RestAPI.Entity.Employees;

@Repository
public interface RestRepository extends JpaRepository<Employees, Integer> {
	List<Employees> findByNameContaining(String name);

}
