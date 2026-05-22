package com.gcu.business;

import java.util.ArrayList;
import java.util.List;

import com.gcu.model.OrderModel;

public class AnotherOrdersBusinessService implements OrdersBusinessInterface {

    @Override
    public void test() {
        System.out.println("Hello from AnotherOrdersBusinessService");
    }

    @Override
    public List<OrderModel> getOrders() {
        List<OrderModel> orders = new ArrayList<OrderModel>();

        orders.add(new OrderModel("4", "0004", "Monitor", 199.99f, 1));
        orders.add(new OrderModel("5", "0005", "Headset", 79.99f, 1));

        return orders;
    }

    @Override
    public void init() {
        System.out.println("AnotherOrdersBusinessService: init()");
    }

    @Override
    public void destroy() {
        System.out.println("AnotherOrdersBusinessService: destroy()");
    }
}