package kh.edu.bbu.firstspringboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {
    @GetMapping("/login")
    public String login(){
        return "admin/auth/login";
    }

    @GetMapping("/register")
    public String register(){
        return "admin/auth/register";
    }
}
