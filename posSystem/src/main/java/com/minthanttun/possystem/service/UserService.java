/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.service;

import com.minthanttun.possystem.dto.UserResponse;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface UserService {
    boolean updateMyProfile (UUID id, String username, String email, String password);
    UserResponse getMyProfile(UUID id);
}
