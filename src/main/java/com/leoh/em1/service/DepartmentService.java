package com.leoh.em1.service;

import com.leoh.em1.entity.Department;
import java.util.List;

public interface DepartmentService {

    /**
     * 獲得所有部門資訊
     * @return 部門列表
     */
    List<Department> getDepartments();

    /**
     * 透過 ID 查詢特定部門
     * @param id 部門ID
     * @return 部門實體物件
     */
    Department getDepartmentById(Integer id);
}