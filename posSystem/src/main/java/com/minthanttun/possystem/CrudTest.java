/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem;

import com.minthanttun.possystem.dao.LoginReqDao;
import com.minthanttun.possystem.dao.RegisterReqDao;
import com.minthanttun.possystem.dto.CategoryResponse;
import com.minthanttun.possystem.dto.ItemResponse;
import com.minthanttun.possystem.dto.LoginResponse;
import com.minthanttun.possystem.model.Category;
import com.minthanttun.possystem.model.Item;
import com.minthanttun.possystem.model.Role;
import com.minthanttun.possystem.model.UserStatus;
import com.minthanttun.possystem.model.User;
import com.minthanttun.possystem.service.AdminService;
import com.minthanttun.possystem.service.AuthService;
import com.minthanttun.possystem.service.CategoryService;
import com.minthanttun.possystem.service.ItemService;
import com.minthanttun.possystem.service.UserService;
import com.minthanttun.possystem.service.impl.AuthServiceImpl;
import com.minthanttun.possystem.service.impl.CategoryServiceImpl;
import com.minthanttun.possystem.service.impl.ItemServiceImpl;
import com.minthanttun.possystem.service.impl.UserServiceImpl;
import com.minthanttun.possystem.session.SessionManager;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public class CrudTest {
    public static void main(String[] args) throws IOException {
        UserService userService = new UserServiceImpl();
        AuthService authService = new AuthServiceImpl();
        AdminService adminService = new UserServiceImpl();
        CategoryService categoryService = new CategoryServiceImpl();
        List<User> users = new ArrayList<>();
        List<CategoryResponse> categories = new ArrayList<>();
        ItemService itemService = new ItemServiceImpl();
        
        /*
        System.out.println("Login user:");
        LoginReqDao loginDao = new LoginReqDao("dummy2", "password");
        LoginResponse loginResponse = authService.login(loginDao);
        if (loginResponse != null) {
            System.out.println("Login success");
            //System.out.println(SessionManager.getCurrentUser());
        } else {
            System.out.println("Failed to login");
            throw new RuntimeException("Failed to login");
        }
        System.out.println("====================");
        
        boolean isAdmin = SessionManager.getCurrentUser().isAdmin();
        System.out.println("isAdmin: " + isAdmin);
        */
        
        /*
        //loginUser()
        System.out.println("Login user:");
        LoginDao loginDao = new LoginDao("dummy2", "password");
        boolean isLoginSuccess = authService.login(loginDao);
        if (isLoginSuccess) {
            System.out.println("Login success");
        } else {
            System.out.println("Failed to login");
        }
        System.out.println("====================");
        
        //registerUser()
        System.out.println("Register user:");
        RegisterDao registerDao = new RegisterDao("dummy2", "dummy2@gmail.com", "password");
        authService.register(registerDao);
        System.out.println("====================");
        
        //getAllUser()
        System.out.println("get all user: ");
        users = adminService.getAllUser();
        users.forEach(System.out::println);

        //getUserByName()
        System.out.println("get user by name: ");
        String testUser = adminService.getUserByName("dummy2").toString();
        System.out.println("get user by name: " + testUser);
        System.out.println("===================");
        
        //getUserByRole()
        System.out.println("get user by role: ");
        String role = "USER";
        Role toRole = Role.valueOf(role);
        users = adminService.getUserByRole(toRole);
        users.forEach(System.out::println);
        System.out.println("===================");
        
        //addUser()
        System.out.println("add user: ");
        String strStatus = "Approved";
        Status status = Status.valueOf(strStatus);
        Role userRole = Role.valueOf("USER");
        User user = new User("dummy", "dummy@gmail.com", "password", userRole, status);
        userService.addUser(user);
        System.out.println("===================");
        
        //getUser() (for both roles)
        //2f27eff0-f792-11f1-b443-6ba1e69e651d
        System.out.println("get user info: ");
        String strId = "cc7f85e4-f85d-11f1-b443-6ba1e69e651d";
        UUID id = UUID.fromString(strId);
        //System.out.println("id: " + id);
        String userInfo = userService.getMyProfile(id).toString();
        System.out.println("getUser(): " + userInfo);
        System.out.println("=====================");
        
        //update user()
        String username = "updatedDummy";
        String email = "updateddummy@gmail.com";
        String password = "updatedPassword";
        userService.updateMyProfile(id, username, email, password);
        userInfo = userService.getMyProfile(id).toString();
        System.out.println("getUser() after updated: " + userInfo);
        System.out.println("======================");
        
        //delete user()
        System.out.println("Delete user: ");
        userService.deleteUserById(id);
        users.forEach(System.out::println);
        */
        
        //category
        //get all categories
//        System.out.println("Get all categories");
//        categories = categoryService.getAllCategory();
//        categories.forEach(System.out::println);
//        System.out.println("==================");
        
        //add category
//        System.out.println("Add category");
//        Category category = new Category("", "Soaps, shampoos, dental care, skincare, deodorants, and hygiene products.");
//        categoryService.addCategory(category);
//        System.out.println("==================");

        //update category
//        System.out.println("Update category");
//        Category category = new Category(6, "Personal Care", "Soaps, shampoos, dental care, skincare, deodorants, and hygiene products.");
//        categoryService.updateCategory(category);
//        System.out.println("==================");

        //delete category
//        System.out.println("Delete category");
//        int id = 6;
//        categoryService.deleteCategory(id);
//        System.out.println("==================");

        /*
        //item
        //get all items
        System.out.println("Get all items:");
        List<ItemResponse> items = new ArrayList<>();
        items = itemService.getAllItem();
        items.forEach(System.out::println);
        System.out.println("===================");
        
        //add item
        System.out.println("Add item:");
        int categoryId = 2;
        String itemCode = "SNK-001";
        String name = "Sea Salt Kettle Chips 150g";
        String description = "Crunchy thick-cut potato chips seasoned with sea salt.";
        int quantity = 60;
        double price = 2.75;
        
        Path file = Path.of("/Users/minthanttun/JAVA/posSystemJavaSEProject/posSystem/chips.jpeg");
        byte[] image = Files.readAllBytes(file);
        Item item = new Item(0L, categoryId, itemCode, name, description, quantity, price, image);
        //itemService.addItem(item);
        System.out.println("===================");
        
        //update item
        System.out.println("Update item:");
        Long itemId = 13L;
        categoryId = 3;
        itemCode = "DRY-001";
        name = "Fresh Whole Milk 1L";
        description = "Pasteurized full-cream cow milk.";
        quantity = 55;
        price = 2.60;
        file = Path.of("/Users/minthanttun/JAVA/posSystemJavaSEProject/posSystem/freshMilk.jpg");
        image = Files.readAllBytes(file);
        item = new Item(itemId, categoryId, itemCode, name, description, quantity, price, image);
        //itemService.updateItem(item);
        System.out.println("====================");
        
        //delete item
        System.out.println("Delete item:");
        itemId = 10L;
        //itemService.deleteItem(itemId);
        System.out.println("====================");
        */
    }
}
