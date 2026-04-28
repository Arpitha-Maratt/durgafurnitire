package com.durga.orderservices.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {
    private String customerName;
    private String address;
    private List<OrderItemDTO> items;
}
