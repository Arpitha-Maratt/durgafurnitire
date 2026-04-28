package com.durga.orderservices.dto;

import lombok.Data;

@Data
public class OrderItemDTO {
//    private long productId;// optional
//    private int quantity;

    private String productName;
    private String category; // optional
    private int quantity;



}
