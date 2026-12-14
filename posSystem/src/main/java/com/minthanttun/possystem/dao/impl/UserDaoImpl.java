/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.dao.UserDao;
import com.minthanttun.possystem.dto.UserResponse;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public class UserDaoImpl implements UserDao {
    
    private final Connection connection = Dao.getSingleton().getConnection();
    private final String tableName = "users";
    private UserResponse userResponse;

    @Override
    public Optional<UserResponse> getMyProfile(UUID id) {
        String sql = "SELECT id, username, email FROM " + tableName + "\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, id.toString());
            
            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                while(resultSet.next()) {
                    UUID userId = resultSet.getObject("id", UUID.class);
                    String username = resultSet.getString("username");
                    String email = resultSet.getString("email");
                    
                    userResponse = new UserResponse(userId, username, email);
                    return Optional.of(userResponse);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return Optional.empty();
    }

    @Override
    public boolean updateUser(UUID id, String username, String email, String password) {
        String sql = "UPDATE " + tableName + "\n" +
                "SET username = ?, email = ?, password_hash = ?\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, username);
            sqlStatement.setString(2, email);
            sqlStatement.setString(3, password);
            sqlStatement.setString(4, id.toString());
            
            return sqlStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update user", e);
        }
    }

}
