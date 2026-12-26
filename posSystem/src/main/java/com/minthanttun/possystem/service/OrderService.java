/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.service;

import com.minthanttun.possystem.dto.OrderResponse;
import com.minthanttun.possystem.model.Order;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface OrderService {
    List<OrderResponse> getAllOrders();
    Optional <OrderResponse> getMyOrder(UUID id);
    void addOrder(Order order);
    void updateOrder(Order order);
    void deleteOrder(UUID id);
}
