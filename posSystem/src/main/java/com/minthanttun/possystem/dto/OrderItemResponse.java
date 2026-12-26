/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.dto;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public record OrderItemResponse(
        UUID id,
        UUID order_id,
        Long item_id,
        String item_name,
        double unit_price,
        int quantity,
        LocalDateTime created_at,
        LocalDateTime updated_at
        ) {

}
