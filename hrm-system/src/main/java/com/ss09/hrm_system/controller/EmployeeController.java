package com.ss09.hrm_system.controller;

import com.ss09.hrm_system.dto.ApiResponse;
import com.ss09.hrm_system.dto.EmployeeCreateDTO;
import com.ss09.hrm_system.entity.Employee;
import com.ss09.hrm_system.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<Employee>> createEmployee(@Valid @RequestBody EmployeeCreateDTO dto) {

        Employee savedEmployee = employeeService.createEmployee(dto);

        ApiResponse<Employee> successResponse = new ApiResponse<>(
                "SUCCESS",
                "Thêm mới nhân viên thành công",
                savedEmployee
        );

        return new ResponseEntity<>(successResponse, HttpStatus.CREATED);
    }
}