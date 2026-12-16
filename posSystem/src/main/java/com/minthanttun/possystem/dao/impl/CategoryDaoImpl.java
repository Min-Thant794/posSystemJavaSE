/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.CategoryDao;
import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.dto.CategoryResponse;
import com.minthanttun.possystem.model.Category;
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
public class CategoryDaoImpl implements CategoryDao {
    
    private final Connection connection = Dao.getSingleton().getConnection();
    private final String tableName = "category";
    
    @Override
    public boolean isCategoryExist(String name) {
        boolean isExist = false;
        
        String sql = "SELECT 1 FROM " + tableName + "\n" +
                "WHERE name = ?;";
        
        try(PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, name);
            
            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                if (resultSet.next()) {
                    isExist = true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return isExist;
    }

    @Override
    public List<CategoryResponse> getAllCategory() {
        List<CategoryResponse> categories = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName;
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql);
                ResultSet resultSet = sqlStatement.executeQuery();
                ) {
            
            while (resultSet.next()) {
                categories.add(mapCategories(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return categories;
    }

    @Override
    public void addCategory(Category category) {
        String sql = "INSERT INTO " + tableName + " (name, short_description, created_at)" + "\n" +
                "VALUES (?, ?, NOW());";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, category.name());
            sqlStatement.setString(2, category.short_description());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void updateCategory(Category category) {
        String sql = "UPDATE " + tableName + "\n" +
                "SET name = ?, short_description = ?, updated_at = NOW()" + "\n" +
                "WHERE id = ?";
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, category.name());
            sqlStatement.setString(2, category.short_description());
            sqlStatement.setInt(3, category.id());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteCategory(int id) {
        String sql = "DELETE FROM " + tableName + "\n" +
                "WHERE id = ?;";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setInt(1, id);
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private CategoryResponse mapCategories(ResultSet resultSet) throws SQLException {
        int id = resultSet.getInt("id");
        String name = resultSet.getString("name");
        String shortDescription = resultSet.getString("short_description");
        LocalDateTime createdAt = resultSet.getObject("created_at", LocalDateTime.class);
        LocalDateTime updatedAt = resultSet.getObject("updated_at", LocalDateTime.class);
        
        return new CategoryResponse(id, name, shortDescription, createdAt, updatedAt);
    }
    
}
