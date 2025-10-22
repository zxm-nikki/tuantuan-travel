package com.jxufe.travel.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jxufe.travel.mapper.CategoryMapper;
import com.jxufe.travel.pojo.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoryService {

    @Autowired
    private CategoryMapper categoryMapper;

    public Page<Category> finPage(int page, int size) {
        return categoryMapper.selectPage(new Page<>(page, size), null);
    }

    public void add(Category category) {
        categoryMapper.insert(category);
    }

    public Category findById(Integer cid) {
        return categoryMapper.selectById(cid);
    }

    public void update(Category category) {
        categoryMapper.updateById(category);
    }

    public void delete(Integer cid) {
        categoryMapper.deleteById(cid);
    }

    // 查询所有类型
    public List<Category> findAll() {
        return categoryMapper.selectList(null);
    }

}
