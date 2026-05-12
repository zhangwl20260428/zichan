package com.zichan.controller;

import com.zichan.common.PageResult;
import com.zichan.common.Result;
import com.zichan.entity.Expense;
import com.zichan.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/expense")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @GetMapping("/list")
    public Result<PageResult<Expense>> list(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate endDate) {
        PageResult<Expense> result = expenseService.pageList(current, size, name, type, startDate, endDate);
        return Result.success(result);
    }

    @GetMapping("/{id}")
    public Result<Expense> getById(@PathVariable Long id) {
        Expense expense = expenseService.getById(id);
        return Result.success(expense);
    }

    @PostMapping
    public Result<Void> save(@RequestBody Expense expense) {
        expenseService.saveExpense(expense);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody Expense expense) {
        expenseService.updateExpense(expense);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        expenseService.deleteById(id);
        return Result.success();
    }
}
