package com.zichan.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class LineData {
    private String name;
    private BigDecimal income;
    private BigDecimal expense;
}
