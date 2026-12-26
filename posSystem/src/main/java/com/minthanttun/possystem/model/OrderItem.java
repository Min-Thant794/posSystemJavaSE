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
public record OrderItem(
        UUID id,
        UUID order_id,
        Long item_id,
        String item_name,
        double unit_price,
        int quantity
        ) {
    public OrderItem {
        if (order_id == null) {
            throw new IllegalArgumentException("Order ID cannot be empty.");
        }
        
        if (item_id == null) {
            throw new IllegalArgumentException("Item ID cannot be empty.");
        }
        
        if (item_name == null || item_name.isBlank()) {
            throw new IllegalArgumentException("Item name cannot be empty.");
        }
        
        if (unit_price < 0) {
            throw new IllegalArgumentException("Unit price cannot be negative.");
        }
        
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
    }
}
