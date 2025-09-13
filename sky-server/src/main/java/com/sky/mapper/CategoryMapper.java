package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CategoryMapper {
    Page<Category> query(CategoryPageQueryDTO categoryPageQueryDTO);

    @Insert("insert into category (type,name,sort,status,create_time,update_time,create_user,update_user)"+
    "values" +
    "(#{type},#{name},#{sort},#{status},#{createTime},#{updateTime},#{createUser},#{updateUser})")

    void insert(Category category);

    @Update("update category set status = #{status} where id = #{id}")
    void setOrStop(Integer status, Long id);

    @Update("update category set name = #{name},sort = #{sort},update_time = #{updateTime} where id = #{id}")
    void updateSort(Category category);

    @Delete("delete from category where id = #{id}")
    void deleteById(Long id);

    List<Category> queryByType(Category category);
}
