/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.minthanttun.possystem.dao;

import com.minthanttun.possystem.dto.CategoryResponse;
import com.minthanttun.possystem.model.Category;
import java.util.List;

/**
 *
 * @author minthanttun
 */
public interface CategoryDao {
    List<CategoryResponse> getAllCategory();
    boolean isCategoryExist(String name);
    boolean isCategoryExist(int id);
    void addCategory(Category category);
    void updateCategory(Category category);
    void deleteCategory(int id);
}
