package com.ems.dao;

import com.ems.model.Employee;
import java.util.List;

public interface EmployeeDao {

    void saveEmployee(Employee employee);

    void updateEmployee(Employee employee);

    void deleteEmployee(int id);

    Employee getEmployeeById(int id);

    List<Employee> getAllEmployees();
}