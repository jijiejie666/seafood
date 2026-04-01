package com.seafood.seafood.service;

import com.seafood.seafood.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getCategory();

    List<Category> list();

    boolean save(Category category);

    boolean updateById(Category category);

    boolean removeById(Integer id);
}
