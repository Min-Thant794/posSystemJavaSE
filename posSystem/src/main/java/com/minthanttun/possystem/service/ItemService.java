/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.service;

import com.minthanttun.possystem.dto.ItemResponse;
import com.minthanttun.possystem.model.Item;
import java.util.List;

/**
 *
 * @author minthanttun
 */
public interface ItemService {
    List<ItemResponse> getAllItem();
    void addItem(Item item);
    void updateItem(Item item);
    void deleteItem(Long id);
}
