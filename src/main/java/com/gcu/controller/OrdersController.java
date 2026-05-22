package com.gcu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.gcu.business.OrdersBusinessInterface;
import com.gcu.model.OrderModel;

@Controller
public class OrdersController {

    @Autowired
    OrdersBusinessInterface service;

    @GetMapping("/orders")
    public String display(Model model) {

        List<OrderModel> orders = service.getOrders();

        model.addAttribute("orders", orders);

        return "orders";
    }
}