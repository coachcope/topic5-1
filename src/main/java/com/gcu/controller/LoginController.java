package com.gcu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.gcu.business.OrdersBusinessInterface;
import com.gcu.business.SecurityBusinessService;
import com.gcu.model.LoginModel;

import jakarta.validation.Valid;

@Controller
public class LoginController {

    @Autowired
    OrdersBusinessInterface service;

    @Autowired
    SecurityBusinessService security;

    // SHOW LOGIN PAGE
    @GetMapping("/login")
    public String display(Model model) {
        model.addAttribute("loginModel", new LoginModel());
        return "login";
    }

    // HANDLE LOGIN
    @PostMapping("/loginForm")
    public String login(@Valid LoginModel loginModel, BindingResult bindingResult, Model model) {

        // call services
        service.test();
        security.authenticate(loginModel.getUsername(), loginModel.getPassword());

        // validation check
        if (bindingResult.hasErrors()) {
            return "login";
        }

        // ✅ THIS IS WHAT YOU WERE MISSING
        model.addAttribute("orders", service.getOrders());

        return "orders";
    }
}