package com.ems.service;

import com.ems.model.Employee;
import java.util.List;

public interface EmployeeService {

    void addEmployee(Employee employee);

    void updateEmployee(Employee employee);

    void deleteEmployee(int id);

    void saveEmployee(Employee employee);

    Employee getEmployeeById(int id);

    List<Employee> getAllEmployees();
}