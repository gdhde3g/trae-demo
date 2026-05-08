package com.example.employee.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.employee.entity.Employee;

import java.util.List;

public interface EmployeeService {
    Employee save(Employee employee);
    
    Employee getById(Long id);
    
    List<Employee> list();
    
    IPage<Employee> page(Page<Employee> page);
    
    boolean updateById(Employee employee);
    
    boolean removeById(Long id);
}