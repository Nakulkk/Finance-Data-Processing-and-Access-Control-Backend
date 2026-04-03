package com.example.finance.repository;

import com.example.finance.dto.CategorySummaryDTO;
import com.example.finance.model.Transaction;
import com.example.finance.model.TransactionType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = :type")
    BigDecimal sumByType(@Param("type") TransactionType type);

    @Query("SELECT new com.example.finance.dto.CategorySummaryDTO(t.category.name, SUM(t.amount)) " +
           "FROM Transaction t " +
           "WHERE t.type = :type " +
           "GROUP BY t.category.name")
    List<CategorySummaryDTO> sumByCategory(@Param("type") TransactionType type);

    List<Transaction> findTop5ByOrderByDateDesc();

    @Query("SELECT FUNCTION('MONTHNAME', t.date) as month, " +
           "SUM(CASE WHEN t.type = 'INCOME' THEN t.amount ELSE 0 END) as income, " +
           "SUM(CASE WHEN t.type = 'EXPENSE' THEN t.amount ELSE 0 END) as expense " +
           "FROM Transaction t " +
           "GROUP BY FUNCTION('MONTHNAME', t.date), FUNCTION('MONTH', t.date) " +
           "ORDER BY FUNCTION('MONTH', t.date) DESC")
    List<Object[]> findMonthlyTrends(Pageable pageable);
}
