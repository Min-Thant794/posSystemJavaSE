/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.dao;

import java.util.regex.Pattern;

/**
 *
 * @author minthanttun
 */
public record RegisterReqDao(
        String username,
        String email,
        String password
        ) {
    
    public static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    
    public RegisterReqDao{
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username cannot be empty.");
        }
        
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }
}
