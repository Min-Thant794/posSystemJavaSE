/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.service.impl;

import com.minthanttun.possystem.dao.impl.AdminDaoImpl;
import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.User;
import com.minthanttun.possystem.service.UserService;
import java.util.List;
import java.util.UUID;
import com.minthanttun.possystem.dao.AdminDao;
import com.minthanttun.possystem.dao.UserDao;
import com.minthanttun.possystem.dao.impl.UserDaoImpl;
import com.minthanttun.possystem.dto.UserResponse;
import com.minthanttun.possystem.exception.UserAlreadyExistException;
import com.minthanttun.possystem.exception.UserNotFoundException;
import com.minthanttun.possystem.model.Status;
import com.minthanttun.possystem.service.AdminService;

/**
 *
 * @author minthanttun
 */
public class UserServiceImpl implements UserService, AdminService {
    private AdminDao adminDao = new AdminDaoImpl();
    private UserDao userDao = new UserDaoImpl();

    @Override
    public List<User> getAllUser() {
        return this.adminDao.getAllUser();
    }

    @Override
    public User getUserByName(String username) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        return this.adminDao.getUserByName(username).orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    public List<User> getUserByRole(Role role) {
        return this.adminDao.getUserByRole(role);
    }

    @Override
    public void addUser(User user) {
        boolean isExist = userDao.isUserExist(user.username(), user.email());
        
        if (isExist) {
            throw new UserAlreadyExistException();
        } else {
            this.adminDao.addUser(user);
        }
    }
    
    @Override
    public void approveUser(UUID id, Status status) {
        this.adminDao.approveUser(id, status);
    }
    
    @Override
    public void updateUser(User user) {
        this.adminDao.updateUser(user);
    }

    @Override
    public boolean updateMyProfile(UUID id, String username, String email, String password) {
        return this.userDao.updateMyProfile(id, username, email, password);
    }

    @Override
    public boolean deleteUserById(UUID id) {
        return this.adminDao.deleteUser(id);
    }

    //for both roles
    @Override
    public UserResponse getMyProfile(UUID id) {
        return this.userDao.getMyProfile(id).orElseThrow(() -> new UserNotFoundException());
    }
}
