/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.session;

/**
 *
 * @author minthanttun
 */
public final class SessionManager {
    private static UserSession currentUser;
    
    private SessionManager() {
    }
    
    public static void login(UserSession user) {
        currentUser = user;
    }
    
    public static UserSession getCurrentUser() {
        return currentUser;
    }
    
    public static boolean isLoggedIn() {
        return currentUser != null;
    }
    
    public static void logout() {
        currentUser = null;
    }
}
