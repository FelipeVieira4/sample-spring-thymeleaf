package com.course.springThymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class HelloWorldController {
    
    @GetMapping("/showForm")
    public String showForm(Model showFormModel) {
        return "showForm";
    }
    

    @RequestMapping("/processForm")
    public String processForm(HttpServletRequest request,Model processFormodel) {
        
        String mensage = request.getParameter("studentName").toUpperCase();
        processFormodel.addAttribute("mensage", mensage);
        return "processForm";
    }

    @PostMapping("/processForm2")
    public String processForm(@RequestParam("studentName") String studentName,Model processFormodel) {
        
        String mensage = studentName.toUpperCase();
        processFormodel.addAttribute("mensage", mensage);
        return "processForm";
    }
}
