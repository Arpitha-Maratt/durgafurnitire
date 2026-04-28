package com.durga.orderservices.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderResponseDTO {
    private Long orderId;
    private Double totalAmount;
    private List<OrderItemResponseDTO> items;
}
