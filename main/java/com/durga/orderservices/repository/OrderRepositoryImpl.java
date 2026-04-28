package com.durga.orderservices.repository;

import com.durga.orderservices.mapper.OrderRowMapper;
import com.durga.orderservices.model.Order;
import com.durga.orderservices.model.OrderItem;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.util.List;

@Repository
public class OrderRepositoryImpl implements OrderRepository{


    private final JdbcTemplate jdbcTemplate;

    public OrderRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public long saveOrder(Order order) {
        String sql = "INSERT INTO orders(customer_name,address,total_amount) VALUES(? ,? ,?)";
        GeneratedKeyHolder generatedKeyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps =connection.prepareStatement(sql,new String[]{"id"});
            ps.setString(1,order.getCustomerName());
            ps.setString(2,order.getAddress());
            ps.setDouble(3,order.getTotalAmount());
            return ps;
        },generatedKeyHolder);
        return generatedKeyHolder.getKey().longValue();
    }

    @Override
    public void saveOrderItem(OrderItem item) {
        String sql = "INSERT INTO order_items(order_id,product_id,quantity,price,total_price)VALUES(?,?,?,?,?)";
        jdbcTemplate.update(sql,
                item.getOrderId(),
                item.getProductId(),
                item.getQuantity(),
                item.getPrice(),
                item.getTotalPrice()
        );
    }

    @Override
    public List<Order> findAllOrders() {
        return jdbcTemplate.query("SELECT * FROM orders", new OrderRowMapper());
    }
}
