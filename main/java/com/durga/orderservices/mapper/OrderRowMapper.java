package com.durga.orderservices.mapper;

import com.durga.orderservices.model.Order;
import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderRowMapper implements RowMapper<Order> {
    @Override
    public Order mapRow(ResultSet resultSet,int rowNum) throws SQLException{
        return new Order(
                resultSet.getLong("id"),
                resultSet.getString("customer_name"),
                resultSet.getString("address"),
                resultSet.getDouble("total_amount")
        );
    }
}
