/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.service;

import com.minthanttun.possystem.dto.OrderItemResponse;
import com.minthanttun.possystem.model.OrderItem;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author minthanttun
 */
public interface OrderItemService {
    List<OrderItemResponse> getAllOrderItem(UUID orderId);
    void addOrderItem(OrderItem orderItem);
    void updateOrderItem(OrderItem orderItem);
    void deleteOrderItem(UUID id);
}
