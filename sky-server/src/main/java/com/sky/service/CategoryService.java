package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;

import java.util.List;

public interface CategoryService {
    PageResult query(CategoryPageQueryDTO categoryPageQueryDTO);

    void save(CategoryDTO categoryDTO);

    void setOrStop(Integer status, Long id);

    void updateSort(CategoryDTO categoryDTO);

    void deleteById(Long id);


    List<Category> queryByType(Integer type);
}
