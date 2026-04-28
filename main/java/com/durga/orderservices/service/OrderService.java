package com.durga.orderservices.service;

import com.durga.orderservices.dto.OrderRequestDTO;
import com.durga.orderservices.dto.OrderResponseDTO;
import com.durga.orderservices.repository.OrderRepository;

import java.util.List;

public interface OrderService {
    OrderResponseDTO placeOrder(OrderRequestDTO dto);
    List<?> getAllOrders();

}
