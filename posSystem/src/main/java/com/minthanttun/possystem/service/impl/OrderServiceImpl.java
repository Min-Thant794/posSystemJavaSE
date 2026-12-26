/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.service.impl;

import com.minthanttun.possystem.dao.OrderDao;
import com.minthanttun.possystem.dao.impl.OrderDaoImpl;
import com.minthanttun.possystem.dto.OrderResponse;
import com.minthanttun.possystem.model.Order;
import com.minthanttun.possystem.security.AuthorizationGuard;
import com.minthanttun.possystem.service.OrderService;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public class OrderServiceImpl implements OrderService {
    
    OrderDao orderDao = new OrderDaoImpl();

    @Override
    public List<OrderResponse> getAllOrders() {
        AuthorizationGuard.requireAdmin();
        
        return this.orderDao.getAllOrders();
    }

    @Override
    public Optional<OrderResponse> getMyOrder(UUID id) {
        AuthorizationGuard.requireLogin();
        
        return this.orderDao.getMyOrder(id);
    }

    @Override
    public void addOrder(Order order) {
        AuthorizationGuard.requireLogin();
        
        this.orderDao.addOrder(order);
    }

    @Override
    public void updateOrder(Order order) {
        AuthorizationGuard.requireLogin();
        
        this.orderDao.updateOrder(order);
    }

    @Override
    public void deleteOrder(UUID id) {
        AuthorizationGuard.requireLogin();
        
        this.orderDao.deleteOrder(id);
    }
    
}
