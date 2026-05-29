package com.ss09.hrm_system.controller;

import com.ss09.hrm_system.dto.ApiResponse;
import com.ss09.hrm_system.dto.EmployeeCreateDTO;
import com.ss09.hrm_system.entity.Department;
import com.ss09.hrm_system.entity.Employee;
import com.ss09.hrm_system.repository.DepartmentRepository;
import com.ss09.hrm_system.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @PostMapping
    public ResponseEntity<ApiResponse<Object>> createEmployee(@Valid @RequestBody EmployeeCreateDTO dto) {

        Department department = departmentRepository.findById(dto.getDepartmentId()).orElse(null);

        if (department == null) {
            ApiResponse<Object> failResponse = new ApiResponse<>(
                    "FAIL",
                    "Dữ liệu không hợp lệ",
                    "Mã phòng ban với id " + dto.getDepartmentId() + " không tồn tại"
            );
            return new ResponseEntity<>(failResponse, HttpStatus.BAD_REQUEST);
        }


        Employee employee = new Employee();
        employee.setFullName(dto.getFullName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);


        ApiResponse<Object> successResponse = new ApiResponse<>(
                "SUCCESS",
                "Thêm mới nhân viên thành công",
                savedEmployee
        );

        return new ResponseEntity<>(successResponse, HttpStatus.CREATED);
    }
}