package com.jxufe.travel.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jxufe.travel.pojo.Permission;

import java.util.List;

public interface PermissionMapper extends BaseMapper<Permission> {

    // 查询角色拥有的所有权限ID
    List<Integer> findPermissionIdByRole(Integer rid);

}
