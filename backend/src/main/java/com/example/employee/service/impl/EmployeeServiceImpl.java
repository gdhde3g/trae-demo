package com.example.employee.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.employee.entity.Employee;
import com.example.employee.mapper.EmployeeMapper;
import com.example.employee.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    
    private final EmployeeMapper employeeMapper;
    
    public EmployeeServiceImpl(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }
    
    @Override
    public Employee save(Employee employee) {
        employeeMapper.insert(employee);
        return employee;
    }
    
    @Override
    public Employee getById(Long id) {
        return employeeMapper.selectById(id);
    }
    
    @Override
    public List<Employee> list() {
        return employeeMapper.selectList(null);
    }
    
    @Override
    public IPage<Employee> page(Page<Employee> page) {
        return employeeMapper.selectPage(page, null);
    }
    
    @Override
    public boolean updateById(Employee employee) {
        return employeeMapper.updateById(employee) > 0;
    }
    
    @Override
    public boolean removeById(Long id) {
        return employeeMapper.deleteById(id) > 0;
    }
}