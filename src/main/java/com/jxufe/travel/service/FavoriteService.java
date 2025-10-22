package com.jxufe.travel.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jxufe.travel.mapper.ProductMapper;
import com.jxufe.travel.pojo.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FavoriteService {

    @Autowired
    private ProductMapper productMapper;

    // 查询用户是否收藏线路
    public boolean findFavorite(Integer pid, Integer mid) {
        int result = productMapper.findFavoritePidAndMid(pid, mid);
        if (result == 0) {
            return false;
        } else {
            return true;
        }
    }

    public void addFavorite(Integer pid, Integer mid) {
        productMapper.addFavorite(pid, mid);
    }

    public void delFavorite(Integer pid, Integer mid) {
        productMapper.delFavorite(pid, mid);
    }

    public Page<Product> findMemberFavorite(int page, int size, Integer mid) {
        return productMapper.findMemberFavorite(new Page<>(page, size), mid);
    }

}
