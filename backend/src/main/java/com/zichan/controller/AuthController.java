package com.zichan.controller;

import com.zichan.common.Result;
import com.zichan.entity.SysMenu;
import com.zichan.entity.SysRole;
import com.zichan.entity.SysUser;
import com.zichan.service.SysMenuService;
import com.zichan.service.SysRoleService;
import com.zichan.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysRoleService sysRoleService;

    @Autowired
    private SysMenuService sysMenuService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        SysUser user = sysUserService.login(username, password);
        if (user == null) {
            return Result.error("用户名或密码错误");
        }
        if (user.getStatus() != 1) {
            return Result.error("账户已禁用");
        }
        List<SysRole> roles = sysRoleService.getRolesByUserId(user.getId());
        List<SysMenu> menus = sysMenuService.getMenuTreeByUserId(user.getId());
        Map<String, Object> data = new HashMap<>();
        data.put("user", user);
        data.put("roles", roles);
        data.put("menus", menus);
        return Result.success(data);
    }

    @GetMapping("/menus")
    public Result<List<SysMenu>> getMenus(@RequestParam Long userId) {
        List<SysMenu> menus = sysMenuService.getMenuTreeByUserId(userId);
        return Result.success(menus);
    }
}
