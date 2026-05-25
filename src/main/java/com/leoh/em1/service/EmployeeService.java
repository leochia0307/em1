package com.leoh.em1.service;

import com.leoh.em1.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

/**
 * 員工業務邏輯層介面 (Service Interface)
 */
public interface EmployeeService {

    /**
     * 保存新員工
     * @param employee 員工實體物件
     */
    void save(Employee employee);

    /**
     * 更新員工資訊
     * @param employee 員工實體物件
     */
    void update(Employee employee);

    /**
     * 查詢全部員工（不分頁，供傳統網頁使用）
     * @return 完整的員工清單
     */
    List<Employee> getAll();

    /**
     * 透過 ID 查詢特定員工
     * @param id 員工ID
     * @return 員工實體物件，若找不到則回傳 null
     */
    Employee getEmployeeById(Integer id);

    /**
     * 刪除員工
     * @param id 員工ID
     */
    void delete(Integer id);

    /**
     * 查詢員工列表（支援分頁，供 RESTful API 使用）
     * @param pageable 分頁參數物件（包含當前頁碼、每頁幾筆）
     * @return 帶有分頁資訊的員工封裝物件
     */
    Page<Employee> getAll(Pageable pageable);
}