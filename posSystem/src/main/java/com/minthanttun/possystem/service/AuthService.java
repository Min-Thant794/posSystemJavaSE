/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.service;

import com.minthanttun.possystem.dao.LoginReqDao;
import com.minthanttun.possystem.dao.RegisterReqDao;
import com.minthanttun.possystem.dto.LoginResponse;

/**
 *
 * @author minthanttun
 */
public interface AuthService {
    LoginResponse login(LoginReqDao loginReqDao);
    void register(RegisterReqDao registerDao);
}
