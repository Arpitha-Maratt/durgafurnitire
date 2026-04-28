package com.durga.orderservices.mapper;

import com.durga.orderservices.model.OrderItem;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderItemRowMapper implements RowMapper<OrderItem> {

    @Override
    public OrderItem mapRow(ResultSet  resultSet,int rowNum)throws SQLException{
        return new OrderItem(
                resultSet.getLong("id"),
                resultSet.getLong("order_id"),
                resultSet.getLong("product_id"),
                resultSet.getInt("quantity"),
                resultSet.getDouble("price"),
                resultSet.getDouble("total_price")
        );
    }
}
