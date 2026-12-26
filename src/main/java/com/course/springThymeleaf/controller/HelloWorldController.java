package com.course.springThymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {
    
    @RequestMapping("/showForm")
    public String showForm(Model showFormModel) {
        return "showForm";
    }
    

    @RequestMapping("/processForm")
    public String processForm(Model processFormodel) {
        return "processForm";
    }
}
