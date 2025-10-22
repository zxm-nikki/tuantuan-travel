package com.jxufe.travel.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jxufe.travel.bean.PermissionWithStatus;
import com.jxufe.travel.mapper.PermissionMapper;
import com.jxufe.travel.mapper.RoleMapper;
import com.jxufe.travel.pojo.Permission;
import com.jxufe.travel.pojo.Role;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private PermissionMapper permissionMapper;

    public Page<Role> findPage(int page, int size) {
        return  roleMapper.selectPage(new Page<>(page, size), null);
    }

    public void add(Role role){
        roleMapper.insert(role);
    }

    public Role findById(Integer rid) {
        return roleMapper.selectById(rid);
    }

    public void update(Role role) {
        roleMapper.updateById(role);
    }

    public void delete(Integer rid) {
        roleMapper.deleteById(rid);
    }

    // 查询角色的权限情况
    public List<PermissionWithStatus> findPermission(Integer rid) {
        List<Permission> permissions = permissionMapper.selectList(null);
        List<Integer> pids = permissionMapper.findPermissionIdByRole(rid);
        List<PermissionWithStatus> permissionList = new ArrayList<>();
        for (Permission permission : permissions) {
            PermissionWithStatus permissionWithStatus = new PermissionWithStatus();
            BeanUtils.copyProperties(permission, permissionWithStatus);
            if (pids.contains(permission.getPid())) {
                permissionWithStatus.setRoleHas(true);
            } else  {
                permissionWithStatus.setRoleHas(false);
            }
            permissionList.add(permissionWithStatus);
        }
        return permissionList;
    }

    // 给角色重新分配权限
    public void updatePermissions(Integer rid, Integer[] ids) {
        roleMapper.deleteRoleAllPermission(rid);
        for (Integer pid : ids) {
            roleMapper.addRolePermission(rid, pid);
        }
    }

}
