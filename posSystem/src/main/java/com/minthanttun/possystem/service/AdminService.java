/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.service;

import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.UserStatus;
import com.minthanttun.possystem.model.User;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface AdminService {
    List<User> getAllUser();
    User getUserByName(String username);
    List<User> getUserByRole(Role role);
    void addUser(User user);
    void approveUser(UUID id, UserStatus status);
    void updateUser(User user);
    boolean deleteUserById (UUID id);
}
