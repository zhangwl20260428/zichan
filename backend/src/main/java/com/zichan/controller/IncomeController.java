package com.zichan.controller;

import com.zichan.common.PageResult;
import com.zichan.common.Result;
import com.zichan.entity.Income;
import com.zichan.service.IncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/income")
public class IncomeController {

    @Autowired
    private IncomeService incomeService;

    @GetMapping("/list")
    public Result<PageResult<Income>> list(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        PageResult<Income> result = incomeService.pageList(current, size, name, type, startDate, endDate);
        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result<Income> getById(@PathVariable Long id) {
        Income income = incomeService.getById(id);
        return Result.success(income);
    }

    @PostMapping
    public Result<Void> save(@RequestBody Income income) {
        incomeService.saveIncome(income);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody Income income) {
        incomeService.updateIncome(income);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        incomeService.deleteById(id);
        return Result.success();
    }
}
