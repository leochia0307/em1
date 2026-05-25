package com.leoh.em1.config;

import com.leoh.em1.entity.Department;
import com.leoh.em1.entity.Employee;
import com.leoh.em1.repository.DepartmentRepository;
import com.leoh.em1.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Date;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(DepartmentRepository deptRepo, EmployeeRepository empRepo) {
        return args -> {
            // 1. 如果部門表是空的，就初始化部門資料
            if (deptRepo.count() == 0) {
                Department d1 = deptRepo.save(new Department(null, "研發部"));
                Department d2 = deptRepo.save(new Department(null, "市場部"));
                Department d3 = deptRepo.save(new Department(null, "人事部"));
                Department d4 = deptRepo.save(new Department(null, "財務部"));

                // 2. 順便初始化一兩名員工，讓列表頁一開始就有東西看
                if (empRepo.count() == 0) {
                    empRepo.save(new Employee(null, "張三", "zhangsan@leoh.com", 1, d1, new Date()));
                    empRepo.save(new Employee(null, "李四", "lisi@leoh.com", 0, d2, new Date()));
                }
                System.out.println("測試資料初始化成功！");
            }
        };
    }
}