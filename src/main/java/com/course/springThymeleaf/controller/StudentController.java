package com.course.springThymeleaf.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.course.springThymeleaf.model.Student;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class StudentController {

    @GetMapping("/showStudentForm")
    public String getMethodName(Model theModel) {
        theModel.addAttribute("student",new Student());

        List<String> countries = new ArrayList<String>();
        countries.add("Brasil");
        countries.add("Alemanha");
        countries.add("Suécia");
        theModel.addAttribute("countries",countries);

        return "studentForm";
    }
    
    @PostMapping("/showStudentProcess")
    public String showStudentProcess(@ModelAttribute("student") Student student, Model theModel) {
        //theModel.addAttribute("student", student);

        return "studentProcess";
    }
    
}
