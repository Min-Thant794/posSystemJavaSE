/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.dao.ItemDao;
import com.minthanttun.possystem.dto.ItemResponse;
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
    
    ItemResponse mapCategories(ResultSet resultSet) throws SQLException {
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
}
