/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author minthanttun
 */

public class Dao {
    private Connection connection;
    private static Dao singleton;
    
    private Dao () {
        String url = "jdbc:mysql://localhost:3306/javase_pos";
        String username = "root";
        String password = "password";
        
        try {
            this.connection = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static Dao getSingleton() {
        if (singleton == null) {
            singleton = new Dao();
        }
        
        return singleton;
    }
    
    public Connection getConnection() {
        return connection;
    }
}