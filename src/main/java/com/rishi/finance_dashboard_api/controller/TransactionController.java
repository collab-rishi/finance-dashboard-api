package com.rishi.finance_dashboard_api.controller;


import com.rishi.finance_dashboard_api.dto.DashboardSummaryResponse;
import com.rishi.finance_dashboard_api.dto.TransactionRequest;
import com.rishi.finance_dashboard_api.model.Transaction;
import com.rishi.finance_dashboard_api.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;


    private final UUID mockUserId = UUID.fromString("00000000-0000-0000-0000-000000000000");

    @PostMapping
    public ResponseEntity<Transaction> create(@Valid @RequestBody TransactionRequest request) {
        return new ResponseEntity<>(transactionService.createTransaction(request, mockUserId), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAll() {
        return ResponseEntity.ok(transactionService.getTransactionsByUser(mockUserId));
    }

    @GetMapping("/dashboard/summary")
    public ResponseEntity<DashboardSummaryResponse> getSummary() {
        return ResponseEntity.ok(transactionService.getSummary(mockUserId));
    }


}
