/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.dao;

import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.User;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface AdminDao {
    List<User> getAllUser();
    User getUserByName(String username);
    User getUserByRole(Role role);
    void addUser (User user);
    void updateUserById (UUID id);
    void deleteUserById (UUID id);
}
