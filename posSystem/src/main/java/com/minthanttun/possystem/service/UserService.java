/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.service;

import com.minthanttun.possystem.dto.UserResponse;
import com.minthanttun.possystem.model.User;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface UserService {
    boolean updateMyProfile (User user);
    UserResponse getMyProfile(UUID id);
}
