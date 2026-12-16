/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.dao;

import com.minthanttun.possystem.dto.ItemResponse;
import java.util.List;

/**
 *
 * @author minthanttun
 */
public interface ItemDao {
    List<ItemResponse> getAllItem();
}
