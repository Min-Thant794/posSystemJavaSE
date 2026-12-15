/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao.impl;

import com.minthanttun.possystem.dao.Dao;
import com.minthanttun.possystem.dao.LoginDao;
import com.minthanttun.possystem.dao.RegisterDao;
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
    public boolean login(LoginDao loginDao) {
        boolean isLoginSuccess = false;
        
        String sql = "SELECT id, username, email FROM " + tableName + "\n" +
                "WHERE username = ? AND password_hash = SHA2(?,256)";
        
        try(PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, loginDao.username());
            sqlStatement.setString(2, loginDao.password_hash());
            
            try (ResultSet resultSet = sqlStatement.executeQuery()) {
                if (resultSet.next()) {
                    isLoginSuccess = true;
                }
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        
        return isLoginSuccess;
    }
    
    @Override
    public boolean isUserExist(String username, String email) {
        boolean isExist = false;
        String sql = "SELECT 1 FROM " + tableName + "\n" +
                "WHERE username = ? OR email = ?;";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, username);
            sqlStatement.setString(2, email);
            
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
    public void register(RegisterDao registerDao) {
        String sql = "INSERT INTO " + tableName + "(username, email, password_hash)" + "\n" +
                "VALUES(?, ?, SHA2(?, 256))";
        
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
    public boolean updateMyProfile(UUID id, String username, String email, String password) {
        String sql = "UPDATE " + tableName + "\n" +
                "SET username = ?, email = ?, password_hash = ?\n" +
                "WHERE id = UUID_TO_BIN(?);";
        
        try (PreparedStatement sqlStatement = connection.prepareStatement(sql)) {
            sqlStatement.setString(1, username);
            sqlStatement.setString(2, email.toLowerCase());
            sqlStatement.setString(3, password);
            sqlStatement.setString(4, id.toString());
            
            return sqlStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update user", e);
        }
    }

}
