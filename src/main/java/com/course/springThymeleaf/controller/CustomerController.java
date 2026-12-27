package com.course.springThymeleaf.controller;

import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import com.course.springThymeleaf.model.Customer;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class CustomerController {

    @InitBinder
    public void initBinder(WebDataBinder dataBinder){
        StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
        dataBinder.registerCustomEditor(String.class,stringTrimmerEditor);
    }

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
