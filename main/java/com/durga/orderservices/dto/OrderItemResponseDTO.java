package com.durga.orderservices.dto;

import lombok.Data;

@Data
public class OrderItemResponseDTO {
    private String productName;
    private Double price;
    private Integer quantity;
    private Double total;
}
