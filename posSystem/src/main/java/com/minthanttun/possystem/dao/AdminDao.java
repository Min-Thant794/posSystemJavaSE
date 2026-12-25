/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.dao;

import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.UserStatus;
import com.minthanttun.possystem.model.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface AdminDao {
    List<User> getAllUser();
    Optional<User> getUserByName(String username); //forSearchingUserByUsername
    List<User> getUserByRole(Role role); //for searching user by user role
    void addUser(User user);
    void approveUser(UUID id, UserStatus status);
    void updateUser(User user);
    boolean deleteUser(UUID id);
}
