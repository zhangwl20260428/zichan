package com.zichan.controller;

import com.zichan.common.Result;
import com.zichan.dto.ReportData;
import com.zichan.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/data")
    public Result<ReportData> getReportData(
            @RequestParam(defaultValue = "day") String dateType,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {
        ReportData reportData = reportService.getReportData(dateType, startDate, endDate);
        return Result.success(reportData);
    }
}
