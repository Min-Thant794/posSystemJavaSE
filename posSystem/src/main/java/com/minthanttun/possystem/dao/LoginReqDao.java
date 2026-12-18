/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.dao;

/**
 *
 * @author minthanttun
 */
public record LoginReqDao(
        String username,
        String password_hash
        ) {
    
    public LoginReqDao {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("username cannot be empty.");
        }
        
        if (password_hash == null || password_hash.isBlank()) {
            throw new IllegalArgumentException("password cannot be empty.");
        }
    }
}
