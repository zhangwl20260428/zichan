package com.zichan.controller;

import com.zichan.common.Result;
import com.zichan.entity.SysMenu;
import com.zichan.service.SysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class SysMenuController {

    @Autowired
    private SysMenuService sysMenuService;

    @GetMapping("/tree")
    public Result<List<SysMenu>> tree() {
        List<SysMenu> list = sysMenuService.treeList();
        return Result.success(list);
    }

    @GetMapping("/list")
    public Result<List<SysMenu>> list() {
        List<SysMenu> list = sysMenuService.listAll();
        return Result.success(list);
    }

    @GetMapping("/{id}")
    public Result<SysMenu> getById(@PathVariable Long id) {
        SysMenu menu = sysMenuService.getById(id);
        return Result.success(menu);
    }

    @PostMapping
    public Result<Void> save(@RequestBody SysMenu menu) {
        sysMenuService.saveMenu(menu);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody SysMenu menu) {
        sysMenuService.updateMenu(menu);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        sysMenuService.deleteById(id);
        return Result.success();
    }
}
