package com.rishi.finance_dashboard_api.controller;


import com.rishi.finance_dashboard_api.dto.DashboardSummaryResponse;
import com.rishi.finance_dashboard_api.dto.TransactionRequest;
import com.rishi.finance_dashboard_api.model.Transaction;
import com.rishi.finance_dashboard_api.model.User;
import com.rishi.finance_dashboard_api.repository.UserRepository;
import com.rishi.finance_dashboard_api.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;
    private final UserRepository userRepository;

    private UUID getCurrentUserId(Principal principal) {
        return userRepository.findByEmail(principal.getName())
                .map(User::getId)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found in database"));
    }

    @PostMapping
    public ResponseEntity<Transaction> create(@Valid @RequestBody TransactionRequest request, Principal principal) {
        return new ResponseEntity<>(transactionService.createTransaction(request, getCurrentUserId(principal)), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAll(Principal principal) {
        return ResponseEntity.ok(transactionService.getTransactionsByUser(getCurrentUserId(principal)));
    }

    @GetMapping("/dashboard/summary")
    public ResponseEntity<DashboardSummaryResponse> getSummary(Principal principal) {
        return ResponseEntity.ok(transactionService.getSummary(getCurrentUserId(principal)));
    }


}
