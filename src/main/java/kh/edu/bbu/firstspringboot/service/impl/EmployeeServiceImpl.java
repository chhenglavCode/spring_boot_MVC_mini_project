package kh.edu.bbu.firstspringboot.service.impl;

import kh.edu.bbu.firstspringboot.models.Employee;
import kh.edu.bbu.firstspringboot.repository.EmployeeRepository;
import kh.edu.bbu.firstspringboot.service.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
   }

    @Override
    public Employee getEmployeeId(int id) {
        return employeeRepository.findById(id).orElse(null);
    }

    @Override
    public void insertEmployee(Employee employee) {
        employee.setStatus("ACTIVE");
        employeeRepository.save(employee);
    }

    @Override
    public void updateEmployee(Employee employee) {
        employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(int id) {
        var employee = getEmployeeId(id);
        employee.setStatus("DELETED");
        employeeRepository.save(employee);
    }

    @Override
    public List<Employee> getAllEmployeeActive() {
       return employeeRepository.findAllByStatusOrderByIdDesc("ACTIVE");
    }



}