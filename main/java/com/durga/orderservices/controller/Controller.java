package com.durga.orderservices.controller;
import com.durga.orderservices.dto.OrderRequestDTO;
import com.durga.orderservices.dto.OrderResponseDTO;
import com.durga.orderservices.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
public class Controller {
    private final OrderService orderService;

    public Controller(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponseDTO> placeOrder(@RequestBody OrderRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.placeOrder(dto));
    }
}
