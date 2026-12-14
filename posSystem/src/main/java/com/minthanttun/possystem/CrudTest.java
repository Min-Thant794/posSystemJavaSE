/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem;

import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.Status;
import com.minthanttun.possystem.model.User;
import com.minthanttun.possystem.service.UserService;
import com.minthanttun.possystem.service.impl.UserServiceImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public class CrudTest {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();
        List<User> users = new ArrayList<>();
        
        //getAllUser()
        System.out.println("get all user: ");
        users = userService.getAllUser();
        users.forEach(System.out::println);
        
        //getUserByName()
        System.out.println("get user by name: ");
        String testUser = userService.getUserByName("testUser2").toString();
        System.out.println("textUser: " + testUser);
        
        //getUserByRole()
        System.out.println("get user by role: ");
        String role = "ADMIN";
        Role toRole = Role.valueOf(role);
        users = userService.getUserByRole(toRole);
        users.forEach(System.out::println);
        
        //addUser()
        System.out.println("add user: ");
        String strStatus = "Pending";
        Status status = Status.valueOf(strStatus);
        User user = new User("testUser3", "testuser3@gmail.com", "password", toRole, status);
        userService.addUser(user);
        System.out.println("=================");

        //getUser() (for both roles)
        //2f27eff0-f792-11f1-b443-6ba1e69e651d
//        System.out.println("get user info: ");
//        String strId = "f8b991cc-f713-11f1-b443-6ba1e69e651d";
//        UUID id = UUID.fromString(strId);
//        //System.out.println("id: " + id);
//        String userInfo = userService.getMyProfile(id).toString();
//        if (userInfo == null) {
//            System.out.println("user doesn't exist");
//        } else {
//            System.out.println("getUser(): " + userInfo);
//        }
        
        //update user()
//        String username = "testUserUpdated";
//        String email = "testupdated@gmail.com";
//        String password = "updatedPassword";
//        userService.updateUser(id, username, email, password);
//        userInfo = userService.getUser(id).toString();
//        System.out.println("getUser() after updated: " + userInfo);
        
        //delete user()
//        System.out.println("Delete user: ");
//        userService.deleteUserById(id);
//        users.forEach(System.out::println);
    }
}
