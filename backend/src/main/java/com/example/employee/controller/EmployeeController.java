package com.example.employee.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@Tag(name = "员工管理")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    @Operation(summary = "获取所有员工")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.list());
    }

    @GetMapping("/page")
    @Operation(summary = "分页获取员工")
    public ResponseEntity<IPage<Employee>> getEmployeesPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Employee> page = new Page<>(pageNum, pageSize);
        return ResponseEntity.ok(employeeService.page(page));
    }

    @GetMapping("/{id}")
    @Operation(summary = "根据ID获取员工")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getById(id);
        if (employee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employee);
    }

    @PostMapping
    @Operation(summary = "创建员工")
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
        validateEmployee(employee);
        return ResponseEntity.ok(employeeService.save(employee));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新员工")
    public ResponseEntity<Map<String, Object>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {
        employee.setId(id);
        validateEmployee(employee);
        boolean success = employeeService.updateById(employee);
        Map<String, Object> response = new HashMap<>();
        response.put("success", success);
        response.put("message", success ? "更新成功" : "更新失败");
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除员工")
    public ResponseEntity<Map<String, Object>> deleteEmployee(@PathVariable Long id) {
        boolean success = employeeService.removeById(id);
        Map<String, Object> response = new HashMap<>();
        response.put("success", success);
        response.put("message", success ? "删除成功" : "删除失败");
        return ResponseEntity.ok(response);
    }

    private void validateEmployee(Employee employee) {
        if (employee.getEmail() != null && !employee.getEmail().isEmpty()
                && !employee.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.[a-z]{2,}$")) {
            throw new IllegalArgumentException("邮箱格式不正确");
        }
        if (employee.getPhone() != null && !employee.getPhone().isEmpty()
                && !employee.getPhone().matches("^1[3-9]\\d{9}$")) {
            throw new IllegalArgumentException("手机号格式不正确");
        }
    }
}