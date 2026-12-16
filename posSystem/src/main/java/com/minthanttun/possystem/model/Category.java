/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.model;

/**
 *
 * @author minthanttun
 */
public record Category(
        int id,
        String name,
        String short_description
        ) {
    
    public Category {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("category name cannot be empty.");
        }
    }
}
