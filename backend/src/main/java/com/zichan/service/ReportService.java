package com.zichan.service;

import com.zichan.dto.LineData;
import com.zichan.dto.PieData;
import com.zichan.dto.ReportData;
import com.zichan.mapper.ReportMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private ReportMapper reportMapper;

    public ReportData getReportData(String dateType, String startDateStr, String endDateStr) {
        LocalDate startDate;
        LocalDate endDate;
        
        if (startDateStr == null || endDateStr == null) {
            LocalDate now = LocalDate.now();
            switch (dateType) {
                case "year":
                    startDate = LocalDate.of(now.getYear(), 1, 1);
                    endDate = LocalDate.of(now.getYear(), 12, 31);
                    break;
                case "month":
                    startDate = LocalDate.of(now.getYear(), now.getMonth(), 1);
                    endDate = startDate.plusMonths(1).minusDays(1);
                    break;
                default:
                    startDate = now;
                    endDate = now;
            }
        } else {
            startDate = LocalDate.parse(startDateStr);
            endDate = LocalDate.parse(endDateStr);
        }

        ReportData reportData = new ReportData();
        reportData.setTotalIncome(reportMapper.sumIncome(startDate, endDate));
        reportData.setTotalExpense(reportMapper.sumExpense(startDate, endDate));
        reportData.setIncomePie(reportMapper.incomePie(startDate, endDate));
        reportData.setExpensePie(reportMapper.expensePie(startDate, endDate));

        List<LineData> lineData;
        switch (dateType) {
            case "year":
                lineData = reportMapper.lineYear(startDate, endDate);
                break;
            case "month":
                lineData = reportMapper.lineMonth(startDate, endDate);
                break;
            default:
                lineData = reportMapper.lineDay(startDate, endDate);
        }
        reportData.setLineData(lineData);

        return reportData;
    }
}
