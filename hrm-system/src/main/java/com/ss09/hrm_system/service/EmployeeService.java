package com.ss09.hrm_system.service;

import com.ss09.hrm_system.dto.EmployeeCreateDTO;
import com.ss09.hrm_system.entity.Department;
import com.ss09.hrm_system.entity.Employee;
import com.ss09.hrm_system.exception.DuplicateResourceException;
import com.ss09.hrm_system.exception.ResourceNotFoundException;
import com.ss09.hrm_system.repository.DepartmentRepository;
import com.ss09.hrm_system.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public Employee createEmployee(EmployeeCreateDTO dto) {

        if (employeeRepository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Email đã được sử dụng");
        }


        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Phòng ban không tồn tại"));


        Employee employee = new Employee();
        employee.setFullName(dto.getFullName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setSalary(dto.getSalary());
        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }
}