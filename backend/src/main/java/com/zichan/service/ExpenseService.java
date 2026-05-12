package com.zichan.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zichan.common.PageResult;
import com.zichan.entity.Expense;
import com.zichan.mapper.ExpenseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseMapper expenseMapper;

    public PageResult<Expense> pageList(Long current, Long size, String name, String type, LocalDate startDate, LocalDate endDate) {
        Page<Expense> page = new Page<>(current, size);
        LambdaQueryWrapper<Expense> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(name)) {
            wrapper.like(Expense::getName, name);
        }
        if (StringUtils.hasText(type)) {
            wrapper.eq(Expense::getType, type);
        }
        if (startDate != null) {
            wrapper.ge(Expense::getDateRecord, startDate);
        }
        if (endDate != null) {
            wrapper.le(Expense::getDateRecord, endDate);
        }
        wrapper.orderByDesc(Expense::getDateRecord, Expense::getCreateTime);
        Page<Expense> result = expenseMapper.selectPage(page, wrapper);
        return new PageResult<>(result.getTotal(), result.getCurrent(), result.getSize(), result.getRecords());
    }

    public Expense getById(Long id) {
        return expenseMapper.selectById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveExpense(Expense expense) {
        if (expense.getDateRecord() == null) {
            expense.setDateRecord(LocalDate.now());
        }
        expense.setCreateTime(LocalDateTime.now());
        expense.setUpdateTime(LocalDateTime.now());
        expenseMapper.insert(expense);
    }

    @Transactional(rollbackFor = Exception.class)
    public void updateExpense(Expense expense) {
        expense.setUpdateTime(LocalDateTime.now());
        expenseMapper.updateById(expense);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Long id) {
        expenseMapper.deleteById(id);
    }
}
