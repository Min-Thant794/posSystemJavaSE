/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.minthanttun.possystem.service.impl;

import com.minthanttun.possystem.dao.CategoryDao;
import com.minthanttun.possystem.dao.impl.CategoryDaoImpl;
import com.minthanttun.possystem.dto.CategoryResponse;
import com.minthanttun.possystem.exception.CategoryAlreadyExistException;
import com.minthanttun.possystem.exception.CategoryNotFoundException;
import com.minthanttun.possystem.model.Category;
import com.minthanttun.possystem.security.AuthorizationGuard;
import com.minthanttun.possystem.service.CategoryService;
import java.util.List;

/**
 *
 * @author minthanttun
 */
public class CategoryServiceImpl implements CategoryService {
    
    private final CategoryDao categoryDao = new CategoryDaoImpl();

    @Override
    public List<CategoryResponse> getAllCategory() {
        AuthorizationGuard.requireLogin();
        
        return categoryDao.getAllCategory();
    }

    @Override
    public void addCategory(Category category) {
        AuthorizationGuard.requireAdmin();
        
        if (categoryDao.isCategoryExist(category.name())) {
            throw new CategoryAlreadyExistException();
        }
        
        this.categoryDao.addCategory(category);
    }

    @Override
    public void updateCategory(Category category) {
        AuthorizationGuard.requireAdmin();
        
        if (!categoryDao.isCategoryExist(category.id())) {
            throw new CategoryNotFoundException();
        }
        
            this.categoryDao.updateCategory(category);
    }

    @Override
    public void deleteCategory(int id) {
        AuthorizationGuard.requireAdmin();
        
        if (!categoryDao.isCategoryExist(id)) {
            throw new CategoryNotFoundException();
        }
        
        this.categoryDao.deleteCategory(id);
    }
    
}
