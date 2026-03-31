package kh.edu.bbu.firstspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping({"","/"})
    public String index() {
        return "admin/layout";
    }
    @GetMapping("/home")
    public String home(){
        return "admin/home";
    }
}
