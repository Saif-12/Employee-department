package com.javax.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.javax.entity.Department;

@Repository
public interface DepartmentRespository extends JpaRepository<Department, Long> {

}
