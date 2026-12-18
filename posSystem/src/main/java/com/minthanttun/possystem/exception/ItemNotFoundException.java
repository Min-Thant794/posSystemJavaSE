package com.minthanttun.possystem.exception;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author minthanttun
 */
public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException() {
        super("Item not found.");
    }
}
