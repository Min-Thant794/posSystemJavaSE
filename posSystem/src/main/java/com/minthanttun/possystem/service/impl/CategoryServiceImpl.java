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
import com.minthanttun.possystem.service.CategoryService;
import java.util.List;

/**
 *
 * @author minthanttun
 */
public class CategoryServiceImpl implements CategoryService {
    
    private CategoryDao categoryDao = new CategoryDaoImpl();

    @Override
    public List<CategoryResponse> getAllCategory() {
        return categoryDao.getAllCategory();
    }

    @Override
    public void addCategory(Category category) {
        if (categoryDao.isCategoryExist(category.name())) {
            throw new CategoryAlreadyExistException();
        } else {
            this.categoryDao.addCategory(category);
        }
    }

    @Override
    public void updateCategory(Category category) {
        if (!categoryDao.isCategoryExist(category.id())) {
            throw new CategoryNotFoundException();
        } else {
            this.categoryDao.updateCategory(category);
        }
    }

    @Override
    public void deleteCategory(int id) {
        if (!categoryDao.isCategoryExist(id)) {
            throw new CategoryNotFoundException();
        } else {
            this.categoryDao.deleteCategory(id);
        }
    }
    
}
