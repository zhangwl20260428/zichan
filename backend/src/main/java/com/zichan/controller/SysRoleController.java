package com.zichan.controller;

import com.zichan.common.PageResult;
import com.zichan.common.Result;
import com.zichan.entity.SysRole;
import com.zichan.service.SysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/role")
public class SysRoleController {

    @Autowired
    private SysRoleService sysRoleService;

    @GetMapping("/list")
    public Result<PageResult<SysRole>> list(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String roleName) {
        PageResult<SysRole> result = sysRoleService.pageList(current, size, roleName);
        return Result.success(result);
    }

    @GetMapping("/all")
    public Result<List<SysRole>> listAll() {
        List<SysRole> list = sysRoleService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<SysRole> getById(@PathVariable Long id) {
        SysRole role = sysRoleService.getById(id);
        return Result.success(role);
    }

    @PostMapping
    public Result<Void> save(@RequestBody SysRole role) {
        sysRoleService.saveRole(role);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody SysRole role) {
        sysRoleService.updateRole(role);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysRoleService.deleteById(id);
        return Result.success();
    }

    @GetMapping("/menuIds/{roleId}")
    public Result<List<Long>> getMenuIds(@PathVariable Long roleId) {
        List<Long> menuIds = sysRoleService.getMenuIdsByRoleId(roleId);
        return Result.success(menuIds);
    }

    @PostMapping("/assignMenus")
    public Result<Void> assignMenus(@RequestParam Long roleId, @RequestBody List<Long> menuIds) {
        sysRoleService.assignMenus(roleId, menuIds);
        return Result.success();
    }
}
