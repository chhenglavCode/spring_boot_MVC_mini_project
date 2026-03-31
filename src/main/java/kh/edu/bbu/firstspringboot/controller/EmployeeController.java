package kh.edu.bbu.firstspringboot.controller;
import kh.edu.bbu.firstspringboot.models.Employee;
import kh.edu.bbu.firstspringboot.models.respone.ItemKeyValue;
import kh.edu.bbu.firstspringboot.service.EmployeeService;
import kh.edu.bbu.firstspringboot.service.PositionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


@RequestMapping("/employees")
@Controller
public class EmployeeController {
    private final EmployeeService employeeService;
    private final PositionService positionService;

    public EmployeeController(EmployeeService employeeService, PositionService positionService) {
        this.employeeService = employeeService;
        this.positionService = positionService;
    }

    // List all employees
    @GetMapping("/list")
    public String index(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployeeActive());
        return "admin/employee/index";
    }

    // Add a new employee
    @GetMapping("/add")
    public String add(Model model) {
        var listPosition = positionService.getAllPositions();
        var employee = new Employee();
        employee.setPositionList(listPosition);
        employee.setGenderList(new ItemKeyValue().getAllGenders());
        model.addAttribute("employee",employee);
        return "admin/employee/form";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute("employee") Employee req) {
        employeeService.insertEmployee(req);
        return "redirect:/employees/list";
    }


    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") int id,Model model){
        var listPosition = positionService.getAllPositions();
        var employee = employeeService.getEmployeeId(id);
        employee.setPositionList(listPosition);
        employee.setGenderList(new ItemKeyValue().getAllGenders());
        model.addAttribute("employee", employee);
        return "admin/employee/form";
    }

    // Delete an employee
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees/list";
    }
}

