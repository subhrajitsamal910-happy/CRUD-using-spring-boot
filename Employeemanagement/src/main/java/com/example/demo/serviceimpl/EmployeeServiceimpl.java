package com.example.demo.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.entity.EmployeeEntity;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.service.EmployeeService;

@Service
public class EmployeeServiceimpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public EmployeeDto saveEmployee(EmployeeDto dto) {

        EmployeeEntity entity = new EmployeeEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setEmail(dto.getEmail());
        entity.setSalary(dto.getSalary());

        EmployeeEntity emp=repository.save(entity);
        EmployeeDto empDto=new EmployeeDto();
        
        empDto.setId(emp.getId());
        empDto.setName(emp.getName());
        empDto.setEmail(emp.getEmail());
        empDto.setSalary(emp.getSalary());
        

        return empDto;
    }

    @Override
    public List<EmployeeDto> getAllEmployees() {

        List<EmployeeEntity> entities = repository.findAll();

        List<EmployeeDto> dtos = new ArrayList<>();

        for (EmployeeEntity entity : entities) {

            EmployeeDto dto = new EmployeeDto();

            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dto.setEmail(entity.getEmail());
            dto.setSalary(entity.getSalary());

            dtos.add(dto);
        }

        return dtos;
    }

    @Override
    public EmployeeDto getEmployeeById(int id) {

        EmployeeEntity entity = repository.findById(id).orElse(null);

        if (entity == null) {
            return null;
        }

        EmployeeDto dto = new EmployeeDto();

        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setEmail(entity.getEmail());
        dto.setSalary(entity.getSalary());

        return dto;
    }

    @Override
    public EmployeeDto updateEmployee(int id, EmployeeDto dto) {

        EmployeeEntity entity = repository.findById(id).orElse(null);

        if (entity != null) {

            entity.setName(dto.getName());
            entity.setEmail(dto.getEmail());
            entity.setSalary(dto.getSalary());

            repository.save(entity);
        }

        return dto;
    }

    @Override
    public String deleteEmployee(int id) {

        repository.deleteById(id);

        return "Employee Deleted Successfully";
    }
}