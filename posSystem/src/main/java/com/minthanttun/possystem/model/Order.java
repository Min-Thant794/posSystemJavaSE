/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.model;

import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public record Order(
        UUID id,
        UUID user_id,
        OrderStatus status,
        double total_amount
        ) {
    
    public Order {
        if (user_id == null) {
            throw new IllegalArgumentException("User ID canoot be null.");
        }
        
        if (status == null || status.name().isBlank()) {
            throw new IllegalArgumentException("Order status cannot be null or empty.");
        }
        
        if (total_amount < 0) {
            throw new IllegalArgumentException("Total amount cannot be negative.");
        }
    }
}
