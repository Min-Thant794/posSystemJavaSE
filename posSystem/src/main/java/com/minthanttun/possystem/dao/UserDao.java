/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.dao;

import com.minthanttun.possystem.dto.UserResponse;
import java.util.Optional;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface UserDao {
    Optional<UserResponse> getMyProfile(UUID id);
    boolean updateUser(UUID id, String username, String email, String password);
}
