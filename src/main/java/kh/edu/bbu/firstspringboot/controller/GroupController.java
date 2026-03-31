package kh.edu.bbu.firstspringboot.controller;

import kh.edu.bbu.firstspringboot.constants.Constants;
import kh.edu.bbu.firstspringboot.models.Group;
import kh.edu.bbu.firstspringboot.repository.EmployeeRepository;
import kh.edu.bbu.firstspringboot.repository.GroupEmployeeRepository;
import kh.edu.bbu.firstspringboot.repository.GroupRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class GroupController {
    private final EmployeeRepository employeeRepository;
    private final GroupRepository groupRepository;
    private final GroupEmployeeRepository groupEmployeeRepository;

    public GroupController(EmployeeRepository employeeRepository, GroupRepository groupRepository, GroupEmployeeRepository groupEmployeeRepository) {
        this.employeeRepository = employeeRepository;
        this.groupRepository = groupRepository;
        this.groupEmployeeRepository = groupEmployeeRepository;
    }

    @GetMapping("/groups/list")
    public String index( Model model) {
        List<Group> groupList = new ArrayList<>();
        groupRepository.findAllByStatus(Constants.STATUS_ACTIVE).forEach(data->{
            data.setTotalEmployee(groupEmployeeRepository.countByGroup_Id(data.getId()));
            groupList.add(data);
        });
        model.addAttribute("groups", groupList);
        return "admin/group/index";
    }
}
