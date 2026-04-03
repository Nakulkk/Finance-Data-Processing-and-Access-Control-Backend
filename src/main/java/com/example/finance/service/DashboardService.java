package com.example.finance.service;

import com.example.finance.dto.*;
import com.example.finance.model.Transaction;
import com.example.finance.model.TransactionType;
import com.example.finance.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final TransactionRepository transactionRepository;

    public DashboardSummaryDTO getDashboardSummary() {
        BigDecimal totalIncome = transactionRepository.sumByType(TransactionType.INCOME);
        BigDecimal totalExpenses = transactionRepository.sumByType(TransactionType.EXPENSE);
        
        // Handle nulls if no transactions exist
        totalIncome = totalIncome != null ? totalIncome : BigDecimal.ZERO;
        totalExpenses = totalExpenses != null ? totalExpenses : BigDecimal.ZERO;
        BigDecimal netBalance = totalIncome.subtract(totalExpenses);

        List<CategorySummaryDTO> expenseByCategory = transactionRepository.sumByCategory(TransactionType.EXPENSE);
        
        List<TransactionSummaryDTO> recentActivity = transactionRepository.findTop5ByOrderByDateDesc()
                .stream()
                .map(this::mapToTransactionSummary)
                .collect(Collectors.toList());

        return DashboardSummaryDTO.builder()
                .totalIncome(totalIncome)
                .totalExpenses(totalExpenses)
                .netBalance(netBalance)
                .expenseByCategory(expenseByCategory)
                .recentActivity(recentActivity)
                .build();
    }

    public List<MonthlyTrendDTO> getMonthlyTrends() {
        List<Object[]> results = transactionRepository.findMonthlyTrends(PageRequest.of(0, 6)); // Last 6 months
        
        return results.stream()
                .map(row -> MonthlyTrendDTO.builder()
                        .month((String) row[0])
                        .income((BigDecimal) row[1])
                        .expense((BigDecimal) row[2])
                        .build())
                .collect(Collectors.toList());
    }

    private TransactionSummaryDTO mapToTransactionSummary(Transaction t) {
        return TransactionSummaryDTO.builder()
                .title(t.getTitle())
                .amount(t.getAmount())
                .date(t.getDate())
                .categoryName(t.getCategory() != null ? t.getCategory().getName() : "Uncategorized")
                .type(t.getType().name())
                .build();
    }
}
