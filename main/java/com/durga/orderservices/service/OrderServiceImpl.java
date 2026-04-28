package com.durga.orderservices.service;

import com.durga.orderservices.dto.*;
import com.durga.orderservices.model.Order;
import com.durga.orderservices.model.OrderItem;
import com.durga.orderservices.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {

//    private final InventoryClient inventoryClient;


    private final OrderRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();

    public OrderServiceImpl( OrderRepository repository) {
        this.repository = repository;
    }



//    @Override
//    public OrderResponseDTO placeOrder(OrderRequestDTO dto) {
//
//        double totalAmount = 0;
//        List<OrderItemResponseDTO> responseItems = new ArrayList<>();
//
//        for (OrderItemDTO itemDTO : dto.getItems()) {
//
//            String url = "http://localhost:8080/api/products/" + itemDTO.getProductId();
//
//            Map product = restTemplate.getForObject(url, Map.class);
//
//            if (product == null) {
//                throw new ProductNotFoundException("Product not found with id: " + itemDTO.getProductId());
//            }
//
//            Double price = Double.valueOf(product.get("price").toString());
//            String name = product.get("name").toString();
//
//            double total = price * itemDTO.getQuantity();
//            totalAmount += total;
//
//            OrderItemResponseDTO res = new OrderItemResponseDTO();
//            res.setProductName(name);
//            res.setPrice(price);
//            res.setQuantity(itemDTO.getQuantity());
//            res.setTotal(total);
//
//            responseItems.add(res);
//        }
//
//        Order order = new Order(null, dto.getCustomerName(), dto.getAddress(), totalAmount);
//        Long orderId = repository.saveOrder(order);
//
//        OrderResponseDTO response = new OrderResponseDTO();
//        response.setOrderId(orderId);
//        response.setTotalAmount(totalAmount);
//        response.setItems(responseItems);
//
//        return response;
//    }

    @Override
    public OrderResponseDTO placeOrder(OrderRequestDTO dto) {


        double totalAmount = 0;
        List<OrderItemResponseDTO> responseItems = new ArrayList<>();
        List<OrderItem> orderItemsToSave = new ArrayList<>();

        for (OrderItemDTO itemDTO : dto.getItems()) {


            String url = "http://localhost:8080/api/products/name/" + itemDTO.getProductName();

            List<Map> products = restTemplate.getForObject(url, List.class);

            if (products == null || products.isEmpty()) {
                throw new RuntimeException("Product not found: " + itemDTO.getProductName());
            }

            // 🔥 Filter by category (if given)
            Map selectedProduct = null;

            for (Map p : products) {
                if (itemDTO.getCategory() == null ||
                        p.get("category").toString().equalsIgnoreCase(itemDTO.getCategory())) {
                    selectedProduct = p;
                    break;
                }
            }

            if (selectedProduct == null) {
                throw new RuntimeException("Product not found with given category");
            }

            Long productId = Long.valueOf(selectedProduct.get("id").toString());
            String name = selectedProduct.get("name").toString();
            Double price = Double.valueOf(selectedProduct.get("price").toString());

//
//// 🔥 CHECK STOCK
//            Boolean isAvailable = inventoryClient.checkStock(productId, itemDTO.getQuantity());
//
//            if (!isAvailable) {
//                throw new RuntimeException("Stock not available for product: " + name);
//            }
//
//
//// 🔥 REDUCE STOCK
//            InventoryDTO inv = new InventoryDTO();
//            inv.setProductId(productId);
//            inv.setQuantity(itemDTO.getQuantity());
//
//            inventoryClient.reduceStock(inv);


            double total = price * itemDTO.getQuantity();
            totalAmount += total;

            // Save order item
            OrderItem item = new OrderItem();
            item.setProductId(productId);
            item.setQuantity(itemDTO.getQuantity());
            item.setPrice(price);
            item.setTotalPrice(total);

            orderItemsToSave.add(item);

            // Response
            OrderItemResponseDTO res = new OrderItemResponseDTO();
            res.setProductName(name);
            res.setPrice(price);
            res.setQuantity(itemDTO.getQuantity());
            res.setTotal(total);

            responseItems.add(res);
        }

        // Save order
        Order order = new Order(null, dto.getCustomerName(), dto.getAddress(), totalAmount);
        Long orderId = repository.saveOrder(order);

        // Save items
        for (OrderItem item : orderItemsToSave) {
            item.setOrderId(orderId);
            repository.saveOrderItem(item);
        }

        // Response
        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(orderId);
        response.setTotalAmount(totalAmount);
        response.setItems(responseItems);

        return response;
    }

    @Override
    public List<?> getAllOrders() {
        return repository.findAllOrders();
    }


}
