package com.gcu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.gcu.business.OrdersBusinessInterface;

@SpringBootApplication
public class Topic62Application {

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                SpringApplication.run(Topic62Application.class, args);

        // 🔥 FORCE MULTIPLE CREATIONS
        OrdersBusinessInterface service1 = context.getBean(OrdersBusinessInterface.class);
        OrdersBusinessInterface service2 = context.getBean(OrdersBusinessInterface.class);
    }
}