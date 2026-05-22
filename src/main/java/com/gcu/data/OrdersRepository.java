package com.gcu.data;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.gcu.data.entity.OrderEntity;

public interface OrdersRepository extends MongoRepository<OrderEntity, String> {
    OrderEntity getOrderById(String id);
}