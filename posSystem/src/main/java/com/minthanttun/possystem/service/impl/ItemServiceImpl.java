/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.service.impl;

import com.minthanttun.possystem.dao.ItemDao;
import com.minthanttun.possystem.dao.impl.ItemDaoImpl;
import com.minthanttun.possystem.dto.ItemResponse;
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
        return itemDao.getAllItem();
    }
    
}
