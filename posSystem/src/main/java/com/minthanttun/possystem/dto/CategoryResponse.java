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
public record CategoryResponse(
        int id,
        String name,
        String short_description,
        LocalDateTime created_at,
        LocalDateTime updated_at
        ) {

}
