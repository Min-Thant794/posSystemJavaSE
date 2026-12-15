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
    boolean login(LoginDao loginDao);
    boolean isUserExist(String username, String email);
    void register(RegisterDao registerDao);
    Optional<UserResponse> getMyProfile(UUID id);
    boolean updateMyProfile(UUID id, String username, String email, String password);
}
