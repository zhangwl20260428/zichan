package com.zichan.mapper;

import com.zichan.dto.LineData;
import com.zichan.dto.PieData;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Mapper
public interface ReportMapper {
    BigDecimal sumIncome(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    BigDecimal sumExpense(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    List<PieData> incomePie(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    List<PieData> expensePie(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    List<LineData> lineDay(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    List<LineData> lineMonth(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
    List<LineData> lineYear(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);
}
