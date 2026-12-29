/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.dao.OrderItemDao;
import com.minthanttun.possystem.dto.OrderItemResponse;
import com.minthanttun.possystem.model.OrderItem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public class OrderItemDaoImpl implements OrderItemDao {
    
    private final Connection connection = Dao.getSingleton().getConnection();
    private final String tableName = "order_item";

    @Override
    public List<OrderItemResponse> getAllOrderItem(UUID orderId) {
        List<OrderItemResponse> orderItems = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName + "\n" +
                "WHERE order_id = ?;";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, orderId.toString());
            
            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                while (resultSet.next()) {
                    UUID id = resultSet.getObject("id", UUID.class);
                    UUID oId = resultSet.getObject("order_id", UUID.class);
                    Long itemId = resultSet.getLong("item_id");
                    String itemName = resultSet.getString("item_name");
                    double unitPrice = resultSet.getDouble("unit_price");
                    int quantity = resultSet.getInt("quantity");
                    LocalDateTime createdAt = resultSet.getObject("created_at", LocalDateTime.class);
                    LocalDateTime updatedAt = resultSet.getObject("updated_at", LocalDateTime.class);
                    
                    orderItems.add(new OrderItemResponse(id, oId, itemId, itemName, unitPrice, quantity, createdAt, updatedAt));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return orderItems;
    }

    @Override
    public void addOrderItem(OrderItem orderItem) {
        String sql = "INSERT INTO " + tableName + "(order_id, item_id, item_name, unit_price, quantity, created_at)" + "\n" +
                "VALUES(UUID_TO_BIN(?), ?, ?, ?, ?, NOW());";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, orderItem.order_id().toString());
            sqlStatement.setLong(2, orderItem.item_id());
            sqlStatement.setString(3, orderItem.item_name());
            sqlStatement.setDouble(4, orderItem.unit_price());
            sqlStatement.setInt(5, orderItem.quantity());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateOrderItem(OrderItem orderItem) {
        String sql = "UPDATE " + tableName + "\n" +
                "SET item_name = ?, unit_price = ?, quantity = ?, updated_at = NOW()" + "\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, orderItem.item_name());
            sqlStatement.setDouble(2, orderItem.unit_price());
            sqlStatement.setInt(3, orderItem.quantity());
            sqlStatement.setString(4, orderItem.id().toString());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(UUID id) {
        String sql = "DELETE FROM " + tableName + "\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, id.toString());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}
