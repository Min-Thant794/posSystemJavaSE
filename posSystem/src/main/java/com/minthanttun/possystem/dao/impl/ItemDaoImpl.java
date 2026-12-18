/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.dao.ItemDao;
import com.minthanttun.possystem.dto.ItemResponse;
import com.minthanttun.possystem.model.Item;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author minthanttun
 */
public class ItemDaoImpl implements ItemDao {
    
    private final Connection connection = Dao.getSingleton().getConnection();
    private final String tableName = "item";

    @Override
    public List<ItemResponse> getAllItem() {
        List<ItemResponse> items = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName + ";";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                while (resultSet.next()) {
                    items.add(mapCategories(resultSet));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return items;
    }
    
    @Override
    public boolean isItemExist(String name) {
        return isItemExistBy("name", name);
    }
    
    @Override
    public boolean isItemExist(Long id) {
        return isItemExistBy("id", id);
    }
    
    @Override
    public void addItem(Item item) {
        String sql = "INSERT INTO " + tableName + "(category_id, item_code, name, description, quantity, price, image, created_at)" + "\n" +
                "VALUES(?, ?, ?, ?, ?, ?, ?, NOW());";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setInt(1, item.category_id());
            sqlStatement.setString(2, item.item_code());
            sqlStatement.setString(3, item.name());
            sqlStatement.setString(4, item.description());
            sqlStatement.setInt(5, item.quantity());
            sqlStatement.setDouble(6, item.price());
            sqlStatement.setBytes(7, item.image());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void updateItem(Item item) {
        String sql = "UPDATE " + tableName + "\n" +
                "SET item_code = ?, name = ?, description = ?, quantity = ?, price = ?, image = ?, updated_at = NOW()" +
                "WHERE id = ?;";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, item.item_code());
            sqlStatement.setString(2, item.name());
            sqlStatement.setString(3, item.description());
            sqlStatement.setInt(4, item.quantity());
            sqlStatement.setDouble(5, item.price());
            sqlStatement.setBytes(6, item.image());
            sqlStatement.setLong(7, item.id());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void deleteItem(Long id) {
        String sql = "DELETE FROM " + tableName + "\n" +
                "WHERE id = ?;";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setLong(1, id);
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private ItemResponse mapCategories(ResultSet resultSet) throws SQLException {
        Long id = resultSet.getLong("id");
        int categoryId = resultSet.getInt("category_id");
        String itemCode = resultSet.getString("item_code");
        String name = resultSet.getString("name");
        String description = resultSet.getString("description");
        int quantity = resultSet.getInt("quantity");
        double price = resultSet.getDouble("price");
        byte[] image = resultSet.getBytes("image");
        LocalDateTime created_at = resultSet.getObject("created_at", LocalDateTime.class);
        LocalDateTime updated_at = resultSet.getObject("updated_at", LocalDateTime.class);
        
        return new ItemResponse(id, categoryId, itemCode, name, description, quantity, price, image, created_at, updated_at);
    }
    
    private boolean isItemExistBy(String columnName, Object value) {
        String sql = "SELECT 1 FROM " + tableName + "\n" +
                "WHERE " + columnName + " = ?;";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setObject(1, value);
            
            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
