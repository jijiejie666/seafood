package com.seafood.seafood.service.impl;

import com.seafood.seafood.entity.Category;
import com.seafood.seafood.mapper.CategoryMapper;
import com.seafood.seafood.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;
    @Override
    public List<Category> getCategory() {
        return categoryMapper.getCategory();
    }

    @Override
    public List<Category> list() {
        return categoryMapper.getCategory();
    }

    @Override
    public boolean save(Category category) {
        int rows = categoryMapper.insert(category);
        return rows > 0;
    }

    @Override
    public boolean updateById(Category category) {
        int rows = categoryMapper.updateById(category);
        return rows > 0;
    }

    @Override
    public boolean removeById(Integer id) {
        int rows = categoryMapper.deleteById(id);
        return rows > 0;
    }
}
