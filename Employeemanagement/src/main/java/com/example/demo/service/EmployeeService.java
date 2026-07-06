package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.EmployeeDto;

public interface EmployeeService {

    EmployeeDto saveEmployee(EmployeeDto employeeDto);

    List<EmployeeDto> getAllEmployees();

    EmployeeDto getEmployeeById(int id);

    EmployeeDto updateEmployee(int id, EmployeeDto employeeDto);

    String deleteEmployee(int id);
}