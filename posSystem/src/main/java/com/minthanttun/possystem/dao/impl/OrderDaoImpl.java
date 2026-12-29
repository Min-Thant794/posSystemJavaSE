/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.dao.OrderDao;
import com.minthanttun.possystem.dto.OrderResponse;
import com.minthanttun.possystem.model.Order;
import com.minthanttun.possystem.model.OrderStatus;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public class OrderDaoImpl implements OrderDao {
    
    private final Connection connection = Dao.getSingleton().getConnection();
    private final String tableName = "orders";

    @Override
    public List<OrderResponse> getAllOrders() {
        List<OrderResponse> orders = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName + ";";
        
        try (
                PreparedStatement sqlStatement = connection.prepareStatement(sql);
                ResultSet resultSet = sqlStatement.executeQuery();
                ) {
            
            while (resultSet.next()) {
                orders.add(mapOrders(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return orders;
    }
    
    @Override
    public Optional <OrderResponse> getMyOrder(UUID id) {
        String sql = "SELECT * FROM " + tableName + "\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, id.toString());
            
            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                if(resultSet.next()) {
                    OrderResponse order = mapOrders(resultSet);
                    return Optional.of(order);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return Optional.empty();
    }

    @Override
    public void addOrder(Order order) {
        String sql = "INSERT INTO " + tableName + " (user_id, total_amount, created_at)" + "\n" +
                "VALUES (UUID_TO_BIN(?), ?, NOW())";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, order.user_id().toString());
            sqlStatement.setDouble(2, order.total_amount());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateOrder(Order order) {
        String sql = "UPDATE " + tableName + "\n" +
                "SET status = ?" + "\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setObject(1, order.status());
            sqlStatement.setString(2, order.id().toString());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrder(UUID id) {
        String sql = "DELETE FROM " + tableName + "\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, id.toString());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    OrderResponse mapOrders(ResultSet resultSet) throws SQLException {
        UUID id = resultSet.getObject("id", UUID.class);
        UUID userId = resultSet.getObject("user_id", UUID.class);
        String orderStatusStr = resultSet.getObject("status", OrderStatus.class).toString();
        OrderStatus orderStatus = OrderStatus.valueOf(orderStatusStr);
        double totalAmount = resultSet.getDouble("total_amount");
        
        return new OrderResponse(id, userId, orderStatus, totalAmount);
    }
    
}
