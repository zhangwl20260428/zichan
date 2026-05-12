package com.zichan.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ReportData {
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private List<PieData> incomePie;
    private List<PieData> expensePie;
    private List<LineData> lineData;
}
