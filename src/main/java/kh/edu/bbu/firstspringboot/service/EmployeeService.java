package kh.edu.bbu.firstspringboot.service;

import kh.edu.bbu.firstspringboot.models.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getAllEmployees();
    List<Employee> getAllEmployeeActive();

    Employee getEmployeeId(int id);

    void insertEmployee(Employee employee);
    void updateEmployee(Employee employee);
    void deleteEmployee(int id);



}
