/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.dto;

import java.time.LocalDateTime;

/**
 *
 * @author minthanttun
 */
public record ItemResponse(
        Long id,
        int category_id,
        String item_code,
        String name,
        String description,
        int quantity,
        double price,
        byte[] image,
        LocalDateTime created_at,
        LocalDateTime updated_at
        ) {
}
