/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.service.impl;

import com.minthanttun.possystem.dao.OrderItemDao;
import com.minthanttun.possystem.dto.OrderItemResponse;
import com.minthanttun.possystem.dao.impl.OrderItemDaoImpl;
import com.minthanttun.possystem.model.OrderItem;
import com.minthanttun.possystem.security.AuthorizationGuard;
import com.minthanttun.possystem.service.OrderItemService;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public class OrderItemServiceImpl implements OrderItemService {
    
    private OrderItemDao orderItemDao = new OrderItemDaoImpl();

    @Override
    public List<OrderItemResponse> getAllOrderItem(UUID orderId) {
        AuthorizationGuard.requireLogin();
        
        return this.orderItemDao.getAllOrderItem(orderId);
    }

    @Override
    public void addOrderItem(OrderItem orderItem) {
        AuthorizationGuard.requireLogin();
        
        this.orderItemDao.addOrderItem(orderItem);
    }

    @Override
    public void updateOrderItem(OrderItem orderItem) {
        AuthorizationGuard.requireLogin();
        
        this.orderItemDao.updateOrderItem(orderItem);
    }

    @Override
    public void deleteOrderItem(UUID id) {
        AuthorizationGuard.requireLogin();
        
        this.orderItemDao.deleteOrderItem(id);
    }
    
}
