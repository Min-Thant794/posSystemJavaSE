/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.dao;

import com.minthanttun.possystem.dto.LoginResponse;
import com.minthanttun.possystem.dto.UserResponse;
import com.minthanttun.possystem.model.User;
import java.util.Optional;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface UserDao {
    LoginResponse login(LoginReqDao loginDao);
    boolean isUserExist(String username);
    boolean isUserExist(UUID id);
    void register(RegisterReqDao registerDao);
    Optional<UserResponse> getMyProfile(UUID id);
    boolean updateMyProfile(User user);
}
