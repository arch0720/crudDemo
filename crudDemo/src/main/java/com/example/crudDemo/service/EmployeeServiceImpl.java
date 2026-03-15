/*
package com.example.crudDemo.service;


import com.example.crudDemo.model.Employee;
import com.example.crudDemo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public Employee getEmployeeById(String id) {
        return repository.findById(id).orElseThrow(()->new RuntimeException("Employee not found with id"+id));
    }

    @Override
    public List<Employee> getAllEmployee() {
        return repository.findAll();
    }

    @Override
    public void deleteEmployeeById(String id) {
        repository.deleteById(id);
    }

    @Override
    public Employee updateEmployee(String id, Employee employee) {
        Employee existing=getEmployeeById(id);
        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());
        return repository.save(existing);
    }
}
*/
