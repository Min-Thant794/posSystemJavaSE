/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.service.impl;

import com.minthanttun.possystem.exception.ItemNotFoundException;
import com.minthanttun.possystem.dao.ItemDao;
import com.minthanttun.possystem.dao.impl.ItemDaoImpl;
import com.minthanttun.possystem.dto.ItemResponse;
import com.minthanttun.possystem.exception.ItemAlreadyExistException;
import com.minthanttun.possystem.model.Item;
import com.minthanttun.possystem.security.AuthorizationGuard;
import com.minthanttun.possystem.service.ItemService;
import java.util.List;

/**
 *
 * @author minthanttun
 */
public class ItemServiceImpl implements ItemService {
    
    private ItemDao itemDao = new ItemDaoImpl();

    @Override
    public List<ItemResponse> getAllItem() {
        AuthorizationGuard.requireLogin();
        
        return this.itemDao.getAllItem();
    }

    @Override
    public void addItem(Item item) {
        AuthorizationGuard.requireAdmin();
        
        if (itemDao.isItemExist(item.name())) {
            throw new ItemAlreadyExistException();
        } else {
            this.itemDao.addItem(item);
        }
    }

    @Override
    public void updateItem(Item item) {
        AuthorizationGuard.requireAdmin();
        
        if (!itemDao.isItemExist(item.id())) {
            throw new ItemNotFoundException();
        } else {
           this.itemDao.updateItem(item);
        }
    }

    @Override
    public void deleteItem(Long id) {
        AuthorizationGuard.requireAdmin();
        
        if (!itemDao.isItemExist(id)) {
            throw new ItemNotFoundException();
        } else {
            this.itemDao.deleteItem(id);
        }
    }
    
}
