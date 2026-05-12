package com.zichan.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zichan.entity.SysMenu;
import com.zichan.entity.SysRoleMenu;
import com.zichan.entity.SysUserRole;
import com.zichan.mapper.SysMenuMapper;
import com.zichan.mapper.SysRoleMenuMapper;
import com.zichan.mapper.SysUserRoleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SysMenuService {

    @Autowired
    private SysMenuMapper sysMenuMapper;

    @Autowired
    private SysRoleMenuMapper sysRoleMenuMapper;

    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    public List<SysMenu> treeList() {
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(SysMenu::getSortOrder);
        List<SysMenu> allMenus = sysMenuMapper.selectList(wrapper);
        return buildTree(allMenus, 0L);
    }

    public List<SysMenu> listAll() {
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(SysMenu::getSortOrder);
        return sysMenuMapper.selectList(wrapper);
    }

    private List<SysMenu> buildTree(List<SysMenu> menus, Long parentId) {
        List<SysMenu> result = new ArrayList<>();
        for (SysMenu menu : menus) {
            if (menu.getParentId().equals(parentId)) {
                result.add(menu);
            }
        }
        result.sort(Comparator.comparing(SysMenu::getSortOrder));
        for (SysMenu menu : result) {
            menu.setChildren(buildTree(menus, menu.getId()));
        }
        return result;
    }

    public SysMenu getById(Long id) {
        return sysMenuMapper.selectById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveMenu(SysMenu menu) {
        menu.setCreateTime(LocalDateTime.now());
        menu.setUpdateTime(LocalDateTime.now());
        if (menu.getParentId() == null) {
            menu.setParentId(0L);
        }
        if (menu.getSortOrder() == null) {
            menu.setSortOrder(0);
        }
        if (menu.getVisible() == null) {
            menu.setVisible(1);
        }
        if (menu.getStatus() == null) {
            menu.setStatus(1);
        }
        sysMenuMapper.insert(menu);
    }

    @Transactional(rollbackFor = Exception.class)
    public void updateMenu(SysMenu menu) {
        menu.setUpdateTime(LocalDateTime.now());
        sysMenuMapper.updateById(menu);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Long id) {
        sysMenuMapper.deleteById(id);
        LambdaQueryWrapper<SysRoleMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysRoleMenu::getMenuId, id);
        sysRoleMenuMapper.delete(wrapper);
    }

    public List<SysMenu> getMenusByUserId(Long userId) {
        LambdaQueryWrapper<SysUserRole> userRoleWrapper = new LambdaQueryWrapper<>();
        userRoleWrapper.eq(SysUserRole::getUserId, userId);
        List<SysUserRole> userRoleList = sysUserRoleMapper.selectList(userRoleWrapper);
        if (userRoleList == null || userRoleList.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> roleIds = userRoleList.stream().map(SysUserRole::getRoleId).collect(Collectors.toList());
        LambdaQueryWrapper<SysRoleMenu> roleMenuWrapper = new LambdaQueryWrapper<>();
        roleMenuWrapper.in(SysRoleMenu::getRoleId, roleIds);
        List<SysRoleMenu> roleMenuList = sysRoleMenuMapper.selectList(roleMenuWrapper);
        if (roleMenuList == null || roleMenuList.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> menuIds = roleMenuList.stream().map(SysRoleMenu::getMenuId).distinct().collect(Collectors.toList());
        LambdaQueryWrapper<SysMenu> menuWrapper = new LambdaQueryWrapper<>();
        menuWrapper.in(SysMenu::getId, menuIds);
        menuWrapper.eq(SysMenu::getStatus, 1);
        menuWrapper.orderByAsc(SysMenu::getSortOrder);
        return sysMenuMapper.selectList(menuWrapper);
    }

    public List<SysMenu> getMenuTreeByUserId(Long userId) {
        List<SysMenu> menus = getMenusByUserId(userId);
        return buildTree(menus, 0L);
    }
}
