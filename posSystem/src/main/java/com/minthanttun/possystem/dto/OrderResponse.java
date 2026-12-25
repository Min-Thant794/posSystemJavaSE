/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package com.minthanttun.possystem.dto;

import com.minthanttun.possystem.model.OrderStatus;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public record OrderResponse(
        UUID id,
        UUID user_id,
        OrderStatus status,
        double total_amount
        ) {

}
