/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.service;

import com.minthanttun.possystem.dao.LoginDao;
import com.minthanttun.possystem.dao.RegisterDao;

/**
 *
 * @author minthanttun
 */
public interface AuthService {
    boolean login(LoginDao loginDao);
    void register(RegisterDao registerDao);
}
