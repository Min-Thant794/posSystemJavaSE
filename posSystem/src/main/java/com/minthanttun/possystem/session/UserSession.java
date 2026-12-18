/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.session;

import com.minthanttun.possystem.model.Role;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public record UserSession(
        UUID id,
        String username,
        Role role
        ) {
    public boolean isAdmin() {
        return role == Role.ADMIN;
    }
}
