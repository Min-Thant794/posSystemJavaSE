/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.service.impl;

import com.minthanttun.possystem.dao.LoginReqDao;
import com.minthanttun.possystem.dao.RegisterReqDao;
import com.minthanttun.possystem.dao.UserDao;
import com.minthanttun.possystem.dao.impl.UserDaoImpl;
import com.minthanttun.possystem.dto.LoginResponse;
import com.minthanttun.possystem.exception.LoginReqException;
import com.minthanttun.possystem.exception.LoginResException;
import com.minthanttun.possystem.exception.UserAlreadyExistException;
import com.minthanttun.possystem.service.AuthService;
import com.minthanttun.possystem.session.SessionManager;
import com.minthanttun.possystem.session.UserSession;

/**
 *
 * @author minthanttun
 */
public class AuthServiceImpl implements AuthService {
    
    private UserDao userDao = new UserDaoImpl();

    @Override
    public LoginResponse login(LoginReqDao loginReqDao) {
        if (loginReqDao == null) {
            throw new LoginReqException();
        }
        
        LoginResponse loginResponse = userDao.login(loginReqDao);
        
        if (loginResponse == null) {
            throw new LoginResException();
        }
        
        UserSession session = new UserSession(loginResponse.id(), loginResponse.username(), loginResponse.role());
        SessionManager.login(session);
        
        return loginResponse;
    }

    @Override
    public void register(RegisterReqDao registerDao) {
        boolean isExist = this.userDao.isUserExist(registerDao.username());
        
        if (isExist) {
            throw new UserAlreadyExistException();
        } else {
            this.userDao.register(registerDao);
        }
    }
    
}
