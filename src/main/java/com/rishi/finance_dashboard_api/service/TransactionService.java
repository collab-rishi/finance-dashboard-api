package com.rishi.finance_dashboard_api.service;

import com.rishi.finance_dashboard_api.dto.DashboardSummaryResponse;
import com.rishi.finance_dashboard_api.dto.TransactionRequest;
import com.rishi.finance_dashboard_api.model.Transaction;
import com.rishi.finance_dashboard_api.model.TransactionType;
import com.rishi.finance_dashboard_api.model.User;
import com.rishi.finance_dashboard_api.repository.TransactionRepository;
import com.rishi.finance_dashboard_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public DashboardSummaryResponse getSummary(UUID userId) {

        BigDecimal income = transactionRepository.sumAmountByUserIdAndType(userId, TransactionType.INCOME);
        BigDecimal expenses = transactionRepository.sumAmountByUserIdAndType(userId, TransactionType.EXPENSE);

        income = (income != null) ? income : BigDecimal.ZERO;
        expenses = (expenses != null) ? expenses : BigDecimal.ZERO;

        List<Object[]> categoryData = transactionRepository.getCategoryTotals(userId);
        Map<String, BigDecimal> breakdown = categoryData.stream()
                .collect(Collectors.toMap(
                        obj -> (String) obj[0],
                        obj -> (BigDecimal) obj[1]
                ));

        return DashboardSummaryResponse.builder()
                .totalIncome(income)
                .totalExpenses(expenses)
                .netBalance(income.subtract(expenses))
                .categoryBreakdown(breakdown)
                .build();

    }


    @Transactional
    public Transaction createTransaction(TransactionRequest request, UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Transaction transaction = new Transaction();
        transaction.setUser(user);
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setCategory(request.getCategory());
        transaction.setTransactionDate(request.getTransactionDate());
        transaction.setDescription(request.getDescription());

        return transactionRepository.save(transaction);
    }

    @Transactional(readOnly = true)
    public List<Transaction> getTransactionsByUser(UUID userId) {
        return transactionRepository.findByUserIdOrderByTransactionDateDesc(userId);
    }






}
