package com.ems;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import com.ems.service.EmployeeServiceImpl;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeService service = new EmployeeServiceImpl();

        while (true) {

            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee By ID");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    Employee emp = new Employee();

                    System.out.print("Enter Name: ");
                    emp.setName(sc.next());

                    System.out.print("Enter Gmail: ");
                    emp.setGmail(sc.next());

                    System.out.print("Enter Department: ");
                    emp.setDepartment(sc.next());

                    System.out.print("Enter Salary: ");
                    emp.setSalary(sc.nextDouble());

                    System.out.print("Enter Role: ");
                    emp.setRole(sc.next());

                    service.addEmployee(emp);

                    System.out.println("Employee Added Successfully");
                    break;

                case 2:

                    List<Employee> employees = service.getAllEmployees();

                    if (employees.isEmpty()) {
                        System.out.println("No Employees Found");
                    } else {
                        for (Employee e : employees) {
                            System.out.println(e);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    Employee employee = service.getEmployeeById(id);

                    if (employee != null) {
                        System.out.println(employee);
                    } else {
                        System.out.println("Employee Not Found");
                    }

                    break;

                case 4:

                    System.out.print("Enter Employee ID to Update: ");
                    int updateId = sc.nextInt();

                    Employee updateEmp =
                            service.getEmployeeById(updateId);

                    if (updateEmp != null) {

                        System.out.print("Enter New Name: ");
                        updateEmp.setName(sc.next());

                        System.out.print("Enter New Salary: ");
                        updateEmp.setSalary(sc.nextDouble());

                        service.updateEmployee(updateEmp);

                        System.out.println("Employee Updated Successfully");

                    } else {
                        System.out.println("Employee Not Found");
                    }

                    break;

                case 5:

                    System.out.print("Enter Employee ID to Delete: ");
                    int deleteId = sc.nextInt();

                    service.deleteEmployee(deleteId);

                    System.out.println("Employee Deleted Successfully");

                    break;

                case 6:

                    System.out.println("Thank You");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}