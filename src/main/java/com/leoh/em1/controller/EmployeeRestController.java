package com.leoh.em1.controller;

import com.leoh.em1.entity.Employee;
import com.leoh.em1.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // 🟢 宣告為 RESTful 接口，所有方法回傳值都會自動轉為 JSON
@RequestMapping("/api/v1") // 🟢 業界標準：加上版本號路由
public class EmployeeRestController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * 1. 查詢員工列表（支援進階分頁與預設值）
     * 測試網址：GET http://localhost:8080/api/v1/emps?page=0&size=2
     * @param page 當前頁碼（從 0 開始算，預設為第 0 頁）
     * @param size 每頁顯示幾筆（預設為 5 筆）
     */
    @GetMapping("/emps")
    public Page<Employee> getAllEmployees(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "3") int size) {

        // 將前端傳來的參數 page 和 size 封裝成 JPA 專用的 Pageable 物件，並傳給 Service
        Pageable pageable = PageRequest.of(page, size);

        // 呼叫分頁功能的Service
        return employeeService.getAll(pageable);
    }

    /**
     * 2. 查詢特定 ID 的單一員工
     * 測試網址：GET http://localhost:8080/api/v1/emp/2
     */
    @GetMapping("/emp/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Integer id) {
        // 對應 Service 裡定義的真正方法名 getEmployeeById
        Employee employee = employeeService.getEmployeeById(id);

        if (employee != null) {
            return ResponseEntity.ok(employee); // 狀態碼 200 OK，並帶上員工 JSON
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 狀態碼 404 Not Found
        }
    }

    /**
     * 3. 新增員工
     * 測試網址：POST http://localhost:8080/api/v1/emp
     */
    @PostMapping("/emp")
    public ResponseEntity<String> addEmployee(@RequestBody Employee employee) {
        // @RequestBody 用於接收前端傳來的標準 JSON 格式資料
        employeeService.save(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body("員工新增成功！"); // 狀態碼 201 Created
    }

    /**
     * 4. 修改員工資料
     * 測試網址：PUT http://localhost:8080/api/v1/emp
     */
    @PutMapping("/emp")
    public ResponseEntity<String> updateEmployee(@RequestBody Employee employee) {
        employeeService.update(employee);
        return ResponseEntity.ok("員工修改成功！"); // 狀態碼 200 OK
    }

    /**
     * 5. 刪除員工
     * 測試網址：DELETE http://localhost:8080/api/v1/emp/3
     */
    @DeleteMapping("/emp/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Integer id) {
        employeeService.delete(id);
        return ResponseEntity.status(HttpStatus.OK).body("員工刪除成功！"); // 狀態碼 200 OK
    }
}