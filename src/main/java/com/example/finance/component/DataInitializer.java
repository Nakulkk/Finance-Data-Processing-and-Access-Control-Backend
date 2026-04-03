package com.example.finance.component;

import com.example.finance.model.Category;
import com.example.finance.model.Transaction;
import com.example.finance.model.TransactionType;
import com.example.finance.repository.CategoryRepository;
import com.example.finance.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final TransactionRepository transactionRepository;

    @Override
    public void run(String... args) throws Exception {
        if (categoryRepository.count() > 0) return;

        // Initialize Categories
        Category salary = new Category(null, "Salary", "Primary income source", TransactionType.INCOME);
        Category food = new Category(null, "Food", "Groceries and dining", TransactionType.EXPENSE);
        Category rent = new Category(null, "Rent", "Monthly house rent", TransactionType.EXPENSE);
        Category entertainment = new Category(null, "Entertainment", "Movies, games, etc.", TransactionType.EXPENSE);
        Category utilities = new Category(null, "Utilities", "Electricity, water, internet", TransactionType.EXPENSE);
        
        categoryRepository.saveAll(Arrays.asList(salary, food, rent, entertainment, utilities));

        // Initialize Transactions for multiple months
        LocalDate now = LocalDate.now();
        
        List<Transaction> transactions = Arrays.asList(
            // This Month
            new Transaction(null, "Monthly Salary", "Office salary", new BigDecimal("5000.00"), now, TransactionType.INCOME, salary, null),
            new Transaction(null, "Grocery Shopping", "Whole Foods", new BigDecimal("150.00"), now.minusDays(2), TransactionType.EXPENSE, food, null),
            new Transaction(null, "Netflix Subscription", null, new BigDecimal("15.99"), now.minusDays(5), TransactionType.EXPENSE, entertainment, null),
            new Transaction(null, "Power Bill", null, new BigDecimal("120.00"), now.minusDays(1), TransactionType.EXPENSE, utilities, null),
            
            // Last Month
            new Transaction(null, "Monthly Salary", "Office salary", new BigDecimal("5000.00"), now.minusMonths(1), TransactionType.INCOME, salary, null),
            new Transaction(null, "Rent Payment", "Apt 4B", new BigDecimal("1200.00"), now.minusMonths(1).withDayOfMonth(5), TransactionType.EXPENSE, rent, null),
            new Transaction(null, "Dinner Out", "Italian place", new BigDecimal("85.00"), now.minusMonths(1).minusDays(10), TransactionType.EXPENSE, food, null),
            
            // 2 Months Ago
            new Transaction(null, "Monthly Salary", "Office salary", new BigDecimal("4800.00"), now.minusMonths(2), TransactionType.INCOME, salary, null),
            new Transaction(null, "New Monitor", "Work setup", new BigDecimal("350.00"), now.minusMonths(2).minusDays(15), TransactionType.EXPENSE, entertainment, null)
        );

        transactionRepository.saveAll(transactions);
    }
}
