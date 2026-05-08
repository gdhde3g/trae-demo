package com.example.employee.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@TableName("employee")
public class Employee {
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @NotBlank(message = "姓名不能为空")
    @Size(max = 100, message = "姓名长度不能超过100个字符")
    @TableField("name")
    private String name;

    @Email(message = "邮箱格式不正确")
    @TableField("email")
    private String email;

    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    @TableField("phone")
    private String phone;

    @Size(max = 100, message = "部门长度不能超过100个字符")
    @TableField("department")
    private String department;

    @Size(max = 100, message = "职位长度不能超过100个字符")
    @TableField("position")
    private String position;

    @TableField("hire_date")
    private LocalDate hireDate;

    @DecimalMin(value = "0", message = "薪资不能为负数")
    @TableField("salary")
    private Double salary;
}