package com.durga.orderservices.repository;

import com.durga.orderservices.model.Order;
import com.durga.orderservices.model.OrderItem;

import java.util.List;

public interface OrderRepository {
   long saveOrder(Order order);
   void saveOrderItem(OrderItem item);
   List<Order> findAllOrders();
   }
