/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.exception;

/**
 *
 * @author minthanttun
 */
public class LoginResException extends SecurityException {
    public LoginResException() {
        super("Invalid credentials.");
    }
}
