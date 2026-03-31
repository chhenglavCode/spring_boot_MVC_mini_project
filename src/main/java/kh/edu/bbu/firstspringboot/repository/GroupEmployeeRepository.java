package kh.edu.bbu.firstspringboot.repository;

import kh.edu.bbu.firstspringboot.models.GroupEmployee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GroupEmployeeRepository extends JpaRepository <GroupEmployee, Integer>{
    List<GroupEmployee> findAllByGroup_Id(int groupId);
    int countByGroup_Id(int groupId);
}
