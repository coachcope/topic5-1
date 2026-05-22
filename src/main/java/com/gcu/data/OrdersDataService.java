package com.gcu.data;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.gcu.data.entity.OrderEntity;
import com.gcu.model.OrderModel;

@Service
public class OrdersDataService implements DataAccessInterface<OrderModel> {

    private final OrdersRepository ordersRepository;

    public OrdersDataService(OrdersRepository ordersRepository) {
        this.ordersRepository = ordersRepository;
    }

    @Override
    public List<OrderModel> findAll() {

        List<OrderModel> orders = new ArrayList<OrderModel>();

        for (OrderEntity entity : ordersRepository.findAll()) {

            orders.add(new OrderModel(
                    entity.getId(),
                    entity.getOrderNo(),
                    entity.getProductName(),
                    entity.getPrice(),
                    entity.getQuantity()));
        }

        return orders;
    }

    @Override
    public OrderModel findById(String id) {

        OrderEntity entity = ordersRepository.getOrderById(id);

        if (entity == null) {
            return null;
        }

        return new OrderModel(
                entity.getId(),
                entity.getOrderNo(),
                entity.getProductName(),
                entity.getPrice(),
                entity.getQuantity());
    }

    @Override
    public boolean create(OrderModel order) {

        OrderEntity entity = new OrderEntity();

        entity.setOrderNo(order.getOrderNo());
        entity.setProductName(order.getProductName());
        entity.setPrice(order.getPrice());
        entity.setQuantity(order.getQuantity());

        ordersRepository.save(entity);

        return true;
    }

    @Override
    public boolean update(OrderModel order) {
        return false;
    }

    @Override
    public boolean delete(OrderModel order) {
        return false;
    }
}