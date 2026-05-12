package com.zichan.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zichan.common.PageResult;
import com.zichan.entity.Income;
import com.zichan.mapper.IncomeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class IncomeService {

    @Autowired
    private IncomeMapper incomeMapper;

    public PageResult<Income> pageList(Long current, Long size, String name, String type, LocalDate startDate, LocalDate endDate) {
        Page<Income> page = new Page<>(current, size);
        LambdaQueryWrapper<Income> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(name)) {
            wrapper.like(Income::getName, name);
        }
        if (StringUtils.hasText(type)) {
            wrapper.eq(Income::getType, type);
        }
        if (startDate != null) {
            wrapper.ge(Income::getDateRecord, startDate);
        }
        if (endDate != null) {
            wrapper.le(Income::getDateRecord, endDate);
        }
        wrapper.orderByDesc(Income::getDateRecord, Income::getCreateTime);
        Page<Income> result = incomeMapper.selectPage(page, wrapper);
        return new PageResult<>(result.getTotal(), result.getCurrent(), result.getSize(), result.getRecords());
    }

    public Income getById(Long id) {
        return incomeMapper.selectById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveIncome(Income income) {
        if (income.getDateRecord() == null) {
            income.setDateRecord(LocalDate.now());
        }
        income.setCreateTime(LocalDateTime.now());
        income.setUpdateTime(LocalDateTime.now());
        incomeMapper.insert(income);
    }

    @Transactional(rollbackFor = Exception.class)
    public void updateIncome(Income income) {
        income.setUpdateTime(LocalDateTime.now());
        incomeMapper.updateById(income);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteById(Long id) {
        incomeMapper.deleteById(id);
    }
}
