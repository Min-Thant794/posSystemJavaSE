/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.model;

/**
 *
 * @author minthanttun
 */
public record Item(
        Long id,
        int category_id,
        String item_code,
        String name,
        String description,
        int quantity,
        double price,
        byte[] image
        ) {

    public Item {
        if (category_id <= 0) {
            throw new IllegalArgumentException("Invalid category id");
        }
        
        if (item_code == null || item_code.isBlank()) {
            throw new IllegalArgumentException("Item code cannot be empty");
        }
        
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Item name cannot be empty.");
        }
        
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        
        if (price < 0.00) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        
        if (image == null) {
            throw new IllegalArgumentException("Image cannot be null");
        }
    }
}
