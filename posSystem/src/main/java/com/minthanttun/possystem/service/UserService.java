/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.service;

import com.minthanttun.possystem.dto.UserResponse;
import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.User;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface UserService {
    List<User> getAllUser();
    User getUserByName(String username);
    List<User> getUserByRole(Role role);
    void addUser (User user);
    boolean updateUser (UUID id, String username, String email, String password);
    boolean deleteUserById (UUID id);
    
    //for both roles
    UserResponse getMyProfile(UUID id);
}
