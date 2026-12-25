/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.UserStatus;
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
import java.util.Optional;

/**
 *
 * @author minthanttun
 */
public class AdminDaoImpl implements AdminDao {
    
    private Connection connection = Dao.getSingleton().getConnection();
    private String tableName = "users";

    @Override
    public List<User> getAllUser() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM " + tableName + ";";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql);
                ResultSet resultSet = sqlStatement.executeQuery();
                ) {
            
            while (resultSet.next()) {
                users.add(mapUsers(resultSet));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return users;
    }
    
    @Override
    public Optional<User> getUserByName(String name) {
        String sql = "SELECT * FROM " + tableName + " WHERE username = ?";

        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, name);

            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.ofNullable(mapUsers(resultSet));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to retrieve user by username: " + name, e);
        }
    }

    @Override
    public List<User> getUserByRole(Role userRole) {
        List<User> users = new ArrayList<>();
        String strRole = userRole.name();
        String sql = "SELECT * FROM " + tableName + 
                " WHERE role = ?;";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql);) {
            sqlStatement.setString(1, strRole);
            
            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                while (resultSet.next()) {
                    users.add(mapUsers(resultSet));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return users;
    }

    @Override
    public void addUser(User user) {
        String sql = "INSERT INTO " + tableName + " (username, email, password_hash, role, status, created_at) " +
                "VALUES(?, ?, SHA2(?, 256), ?, ?, NOW());";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, user.username());
            sqlStatement.setString(2, user.email());
            sqlStatement.setString(3, user.password_hash());
            sqlStatement.setObject(4, user.role().name());
            sqlStatement.setObject(5, user.status().name());
            
            sqlStatement.executeUpdate();
        } catch(SQLException e) {
            throw new RuntimeException("Failed to add user", e);
        }
    }
    
    @Override
    public void approveUser(UUID id, UserStatus status) {
        String sql = "UPDATE " + tableName + "\n" +
                "SET status = ?" + "\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        String statusStr = status.toString();
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, statusStr);
            sqlStatement.setString(2, id.toString());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public void updateUser(User user) {
        String sql = "UPDATE " + tableName + "\n" +
                "SET username = ?, email = ?, password_hash = SHA2(?, 256), role = ?, status = ?" + "\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        String roleStr = user.role().name();
        String statusStr = user.status().name();
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, user.username());
            sqlStatement.setString(2, user.email());
            sqlStatement.setString(3, user.password_hash());
            sqlStatement.setString(4, roleStr);
            sqlStatement.setString(5, statusStr);
            sqlStatement.setObject(6, user.id().toString());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public boolean deleteUser(UUID id) {
        String sql = "DELETE FROM " + tableName + "\n"
                + "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, id.toString());
            return sqlStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to delete user", e);
        }
    }
    
    private User mapUsers(ResultSet resultSet) throws SQLException {
        UUID id = resultSet.getObject("id", UUID.class);
        String username = resultSet.getString("username");
        String email = resultSet.getString("email");
        String password_hash = resultSet.getString("password_hash");

        String roleStr = resultSet.getString("role");
        Role role = Role.valueOf(roleStr.toUpperCase());

        String statusStr = resultSet.getString("status");
        UserStatus status = UserStatus.valueOf(statusStr);

        LocalDateTime createdAt = resultSet.getObject("created_at", LocalDateTime.class);
        LocalDateTime updatedAt = resultSet.getObject("updated_at", LocalDateTime.class);

        return new User(id, username, email, password_hash, role, status, createdAt, updatedAt);
    }
    
}
