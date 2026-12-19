/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.security;

import com.minthanttun.possystem.exception.InvalidRoleException;
import com.minthanttun.possystem.exception.UnauthorizedException;
import com.minthanttun.possystem.session.SessionManager;

/**
 *
 * @author minthanttun
 */
public final class AuthorizationGuard {
    private AuthorizationGuard() {};
    
    public static void requireLogin() {
        if (!SessionManager.isLoggedIn() || SessionManager.getCurrentUser() == null) {
            throw new UnauthorizedException();
        }
    }
    
    public static void requireAdmin() {
        requireLogin();
        
        if (!SessionManager.getCurrentUser().isAdmin()) {
            throw new InvalidRoleException();
        }
    }
}
