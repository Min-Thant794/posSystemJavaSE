/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.Status;
import com.minthanttun.possystem.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import com.minthanttun.possystem.dao.AdminDao;

/**
 *
 * @author minthanttun
 */
public class AdminDaoImpl implements AdminDao {
    
    private Connection connection = Dao.getSingleton().getConnection();
    private String usersTable = "users";

    @Override
    public List<User> getAllUser() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM " + usersTable;
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql);
                ResultSet resultSet = sqlStatement.executeQuery();
                ) {
            
            while (resultSet.next()) {
                UUID id = resultSet.getObject("id", UUID.class);
                String username = resultSet.getString("username");
                String email = resultSet.getString("email");
                String password_hash = resultSet.getString("password_hash");
                
                String roleStr = resultSet.getString("role");
                Role role = Role.valueOf(roleStr.toUpperCase());
                
                String statusStr = resultSet.getString("status");
                Status status = Status.valueOf(statusStr);
                
                LocalDateTime createdAt = resultSet.getObject("created_at", LocalDateTime.class);
                LocalDateTime updatedAt = resultSet.getObject("updated_at", LocalDateTime.class);
                
                User user = new User(id, username, email, password_hash, role, status, createdAt, updatedAt);
                users.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return users;
    }

    @Override
    public User getUserByName(String username) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public User getUserByRole(Role role) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void addUser(User user) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void updateUserById(UUID id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void deleteUserById(UUID id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
