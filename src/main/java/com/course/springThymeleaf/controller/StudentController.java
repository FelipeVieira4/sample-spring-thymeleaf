package com.course.springThymeleaf.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.course.springThymeleaf.model.Student;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class StudentController {

    @GetMapping("/showStudentForm")
    public String showStudentForm(Model theModel) {
        theModel.addAttribute("student",new Student());

        List<String> countries = new ArrayList<String>();
        countries.add("Brasil");
        countries.add("Alemanha");
        countries.add("Suécia");
        theModel.addAttribute("countries",countries);

        List<String> favoriteSystemsList = new ArrayList<String>();
        favoriteSystemsList.add("Unix");
        favoriteSystemsList.add("Linux");
        favoriteSystemsList.add("Windows");
        favoriteSystemsList.add("MacOS");
        favoriteSystemsList.add("FreeBSD");
        theModel.addAttribute("systems",favoriteSystemsList);

        List<String> favoriteLanguageList = new ArrayList<String>();
        favoriteLanguageList.add("C");
        favoriteLanguageList.add("C++");
        favoriteLanguageList.add("C#");
        favoriteLanguageList.add("Java");
        favoriteLanguageList.add("Perl");
        favoriteLanguageList.add("Dart");
        favoriteLanguageList.add("Ruby");
        favoriteLanguageList.add("Rust");
        favoriteLanguageList.add("Python");
        favoriteLanguageList.add("Go");
        favoriteLanguageList.add("Lua");
        theModel.addAttribute("languages",favoriteLanguageList);

        return "studentForm";
    }
    
    @PostMapping("/showStudentProcess")
    public String showStudentProcess(@Valid @ModelAttribute("student") Student student,
                                    BindingResult bindingResult,
                                    Model theModel) {
        //theModel.addAttribute("student", student);

        if (bindingResult.hasErrors()) return "studentForm"; 
        return "studentProcess";
    }
    
}
