package com.zichan.controller;

import com.zichan.common.PageResult;
import com.zichan.common.Result;
import com.zichan.entity.SysUser;
import com.zichan.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class SysUserController {

    @Autowired
    private SysUserService sysUserService;

    @GetMapping("/list")
    public Result<PageResult<SysUser>> list(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String nickname) {
        PageResult<SysUser> result = sysUserService.pageList(current, size, username, nickname);
        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result<SysUser> getById(@PathVariable Long id) {
        SysUser user = sysUserService.getById(id);
        return Result.success(user);
    }

    @PostMapping
    public Result<Void> save(@RequestBody SysUser user) {
        sysUserService.saveUser(user);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody SysUser user) {
        sysUserService.updateUser(user);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysUserService.deleteById(id);
        return Result.success();
    }

    @GetMapping("/roleIds/{userId}")
    public Result<List<Long>> getRoleIds(@PathVariable Long userId) {
        List<Long> roleIds = sysUserService.getRoleIdsByUserId(userId);
        return Result.success(roleIds);
    }

    @PostMapping("/assignRoles")
    public Result<Void> assignRoles(@RequestParam Long userId, @RequestBody List<Long> roleIds) {
        sysUserService.assignRoles(userId, roleIds);
        return Result.success();
    }

    @PostMapping("/resetPassword/{id}")
    public Result<Void> resetPassword(@PathVariable Long id) {
        sysUserService.resetPassword(id);
        return Result.success();
    }
}
