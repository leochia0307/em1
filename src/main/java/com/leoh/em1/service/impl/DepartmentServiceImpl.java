package com.leoh.em1.service.impl;

import com.leoh.em1.entity.Department;
import com.leoh.em1.entity.Employee;
import com.leoh.em1.repository.DepartmentRepository;
import com.leoh.em1.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<Department> getDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getDepartmentById(Integer id) {
        // 使用 findById 查詢，若找不到則回傳 null
        return departmentRepository.findById(id).orElse(null);
    }
}
