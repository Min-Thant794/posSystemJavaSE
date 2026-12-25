/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.dao.LoginReqDao;
import com.minthanttun.possystem.dao.RegisterReqDao;
import com.minthanttun.possystem.dao.UserDao;
import com.minthanttun.possystem.dto.LoginResponse;
import com.minthanttun.possystem.dto.UserResponse;
import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.User;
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
    private LoginResponse loginResponse;
    
    @Override
    public LoginResponse login(LoginReqDao loginDao) {
        String sql = "SELECT id, username, role FROM " + tableName + "\n" +
                "WHERE username = ? AND password_hash = SHA2(?,256)";
        
        try(PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, loginDao.username());
            sqlStatement.setString(2, loginDao.password_hash());
            
            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                if (resultSet.next()) {
                    UUID id = resultSet.getObject("id", UUID.class);
                    String username = resultSet.getString("username");
                    String roleStr = resultSet.getString("role");
                    Role role = Role.valueOf(roleStr);
                    loginResponse = new LoginResponse(id, username, role);
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        
        return loginResponse;
    }
    
    @Override
    public boolean isUserExist(String username) {
        return isUserExistBy("username", username);
    }
    
    @Override
    public boolean isUserExist(UUID id) {
        return isUserExistBy("username", id);
    }
    
    @Override
    public void register(RegisterReqDao registerDao) {
        String sql = "INSERT INTO " + tableName + "(username, email, password_hash, created_at)" + "\n" +
                "VALUES(?, ?, SHA2(?, 256), NOW())";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, registerDao.username());
            sqlStatement.setString(2, registerDao.email());
            sqlStatement.setString(3, registerDao.password());
            
            sqlStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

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
    public boolean updateMyProfile(User user) {
        String sql = "UPDATE " + tableName + "\n" +
                "SET username = ?, email = ?, password_hash = ?, updated_at = NOW()\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, user.username());
            sqlStatement.setString(2, user.email().toLowerCase());
            sqlStatement.setString(3, user.password_hash());
            sqlStatement.setObject(4, user.id());
            
            return sqlStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update user", e);
        }
    }
    
    private boolean isUserExistBy(String columnName, Object value) {
        String sql;
        if (value instanceof UUID) {
            sql = "SELECT 1 FROM " + tableName + "\n" +
                "WHERE " + columnName + " = UUID_TO_BIN(?);";
        } else {
            sql = "SELECT 1 FROM " + tableName + "\n" +
                "WHERE " + columnName + " = ?;";
        }
        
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
