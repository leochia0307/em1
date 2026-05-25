package com.leoh.em1.service.impl;

import com.leoh.em1.entity.Employee;
import com.leoh.em1.repository.EmployeeRepository;
import com.leoh.em1.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * 員工業務邏輯層實作類別 (Service Implementation)
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public void save(Employee employee) {
        // JPA 的 save 方法會自動判斷：傳入物件若無 ID 則執行 INSERT
        employeeRepository.save(employee);
    }

    @Override
    public void update(Employee employee) {
        // JPA 的 save 方法會自動判斷：傳入物件若帶有 ID 則執行 UPDATE
        employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAll() {
        // 呼叫 JPA 內建的 findAll()，撈出全部資料
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Integer id) {
        // findById 回傳的是 Optional 防空容器，使用 .orElse(null) 代表找不到時安全回傳 null
        return employeeRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(Integer id) {
        // 呼叫 JPA 內建的 deleteById() 執行刪除
        employeeRepository.deleteById(id);
    }

    @Override
    public Page<Employee> getAll(Pageable pageable) {
        // 🟢 關鍵實作：將分頁物件直接傳給 Repository
        // Spring Data JPA 會自動在幕後幫你拼接出 "LIMIT ?, ?" 的分頁 SQL 語句
        return employeeRepository.findAll(pageable);
    }
}