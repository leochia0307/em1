package com.leoh.em1.controller;

import com.leoh.em1.entity.Department;
import com.leoh.em1.entity.Employee;
import com.leoh.em1.service.DepartmentService;
import com.leoh.em1.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/emps")
    public String list(Model model) {
        List<Employee> employees = employeeService.getAll();
        model.addAttribute("emps", employees);
        return "list";
    }

    @GetMapping("/emp")
    public String toAddPage(Model model) {
        List<Department> departments = departmentService.getDepartments();
        model.addAttribute("dpts", departments);
        return "add";
    }

    @PostMapping("/emp")
    public String addEmp(Employee employee) {
        // 防呆：如果前端傳來的部門 ID 為空，或是為了解決 JPA 的級聯問題
        if (employee.getDepartment() != null && employee.getDepartment().getId() == null) {
            employee.setDepartment(null); // 避免帶入空物件報錯
        }
        employeeService.save(employee);
        return "redirect:/emps";
    }

    @GetMapping("/emp/{id}")
    public String toUpdatePage(@PathVariable("id") Integer id, Model model) {
        Employee employee = employeeService.getEmployeeById(id);
        if (employee == null) {
            return "redirect:/error404";
        }
        model.addAttribute("employee", employee);
        List<Department> departments = departmentService.getDepartments();
        model.addAttribute("dpts", departments);
        return "update";
    }

    @PostMapping("/emp/update")
    public String updateEmp(Employee employee) {
        if (employee.getDepartment() != null && employee.getDepartment().getId() == null) {
            employee.setDepartment(null);
        }
        employeeService.update(employee);
        return "redirect:/emps";
    }

    @GetMapping("/emp/delete/{id}")
    public String deleteEmp(@PathVariable("id") Integer id) {
        employeeService.delete(id);
        return "redirect:/emps";
    }
}
