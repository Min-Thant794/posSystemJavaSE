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
import com.minthanttun.possystem.model.UserStatus;
import com.minthanttun.possystem.security.AuthorizationGuard;
import com.minthanttun.possystem.service.AdminService;

/**
 *
 * @author minthanttun
 */
public class UserServiceImpl implements UserService, AdminService {
    private final AdminDao adminDao = new AdminDaoImpl();
    private final UserDao userDao = new UserDaoImpl();

    @Override
    public List<User> getAllUser() {
        AuthorizationGuard.requireAdmin();
        
        return this.adminDao.getAllUser();
    }

    @Override
    public User getUserByName(String username) {
        AuthorizationGuard.requireAdmin();
        
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        
        return this.adminDao.getUserByName(username).orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    public List<User> getUserByRole(Role role) {
        AuthorizationGuard.requireAdmin();
        
        return this.adminDao.getUserByRole(role);
    }

    @Override
    public void addUser(User user) {
        boolean isExist = userDao.isUserExist(user.username());
        AuthorizationGuard.requireAdmin();
        
        if (isExist) {
            throw new UserAlreadyExistException();
        }
        
        this.adminDao.addUser(user);
    }
    
    @Override
    public void approveUser(UUID id, UserStatus status) {
        AuthorizationGuard.requireAdmin();
        
        this.adminDao.approveUser(id, status);
    }
    
    @Override
    public void updateUser(User user) {
        AuthorizationGuard.requireAdmin();
        
        this.adminDao.updateUser(user);
    }

    @Override
    public boolean deleteUserById(UUID id) {
        AuthorizationGuard.requireAdmin();
        
        if (!userDao.isUserExist(id)) {
            throw new UserNotFoundException();
        }
        
        return this.adminDao.deleteUser(id);
    }

    //for both roles
    @Override
    public boolean updateMyProfile(User user) {
        AuthorizationGuard.requireLogin();
        
        if (!userDao.isUserExist(user.id())) {
            throw new UserNotFoundException();
        }
        
        return this.userDao.updateMyProfile(user);
    }
    
    @Override
    public UserResponse getMyProfile(UUID id) {
        AuthorizationGuard.requireLogin();
        
        return this.userDao.getMyProfile(id).orElseThrow(() -> new UserNotFoundException());
    }
}
