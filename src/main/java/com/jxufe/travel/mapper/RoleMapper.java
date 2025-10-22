package com.jxufe.travel.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jxufe.travel.pojo.Role;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface RoleMapper extends BaseMapper<Role> {

    // 查询用户拥有的所有角色的ID
    List<Integer> findRoleIdByAdmin(Integer aid);

    void deleteRoleAllPermission(Integer rid);

    void addRolePermission(@Param("rid") Integer rid, @Param("pid") Integer pid);

}
