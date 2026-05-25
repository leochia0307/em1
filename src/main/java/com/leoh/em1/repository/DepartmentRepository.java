package com.leoh.em1.repository;

import com.leoh.em1.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    // 這裡什麼都不用寫，自動擁有 findAll(), findById(), save(), deleteById() 等功能！
}