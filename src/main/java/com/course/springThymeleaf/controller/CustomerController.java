package com.course.springThymeleaf.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.course.springThymeleaf.model.Customer;
import com.course.springThymeleaf.model.Student;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class CustomerController {

    @GetMapping("/customerForm")
    public String getCustomerForm(Model theModel) {
        theModel.addAttribute("customer",new Customer());

        return "customerForm";
    }
    
    @PostMapping("/customerProcess")
    public String getCustomerProcess(@Valid @ModelAttribute("customer") Customer customer,
                                    BindingResult bindingResult,
                                    Model theModel) {

        if (bindingResult.hasErrors()) return "customerForm"; 
        return "customerProcess";
    }
    
}
