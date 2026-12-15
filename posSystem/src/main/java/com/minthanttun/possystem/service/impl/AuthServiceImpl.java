/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.service.impl;

import com.minthanttun.possystem.dao.LoginDao;
import com.minthanttun.possystem.dao.RegisterDao;
import com.minthanttun.possystem.dao.UserDao;
import com.minthanttun.possystem.dao.impl.UserDaoImpl;
import com.minthanttun.possystem.exception.UserAlreadyExistException;
import com.minthanttun.possystem.service.AuthService;

/**
 *
 * @author minthanttun
 */
public class AuthServiceImpl implements AuthService {
    
    private UserDao userDao = new UserDaoImpl();

    @Override
    public boolean login(LoginDao loginDao) {
        return this.userDao.login(loginDao);
    }

    @Override
    public void register(RegisterDao registerDao) {
        boolean isExist = this.userDao.isUserExist(registerDao.username(), registerDao.email());
        
        if (isExist) {
            throw new UserAlreadyExistException();
        } else {
            this.userDao.register(registerDao);
        }
    }
    
}
