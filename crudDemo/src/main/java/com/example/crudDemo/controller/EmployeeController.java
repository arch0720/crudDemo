/*
package com.example.crudDemo.controller;

import com.example.crudDemo.model.Employee;
import com.example.crudDemo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

   @PostMapping("/save")
    public Employee createEmployee(@RequestBody Employee employee){

        return employeeService.createEmployee(employee);
    }

    @GetMapping("getEmployee/{id}")
    public Employee getEmployeeByID(@PathVariable String id){
       return employeeService.getEmployeeById(id);
    }

    @GetMapping("/getAllEmployee")
    public List<Employee> getAllEmployee(){
       return employeeService.getAllEmployee();
    }

    @PutMapping("/update/{id}")
    public Employee updateEmployee(@PathVariable String id, @RequestBody Employee employee){
       return employeeService.updateEmployee(id,employee);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEmployeeById(@PathVariable String id){
        employeeService.deleteEmployeeById(id);
    }

}
*/
