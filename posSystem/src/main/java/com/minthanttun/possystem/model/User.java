/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.model;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public record User(
        UUID id,
        String username,
        String email,
        String password_hash,
        Role role,
        Status status,
        LocalDateTime created_at,
        LocalDateTime updated_at
        ) {
    
    public User(String username, String email, String password_hash, Role role, Status status) {
        if (email != null) {
            email = email.toLowerCase(Locale.ROOT);
        }
        
        this(null, username, email, password_hash, role, status, null, null);
    }
}