package kh.edu.bbu.firstspringboot.repository;

import kh.edu.bbu.firstspringboot.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findAllByStatusOrderByIdDesc(String status);


}
