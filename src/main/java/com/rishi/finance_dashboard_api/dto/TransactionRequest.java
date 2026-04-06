package com.rishi.finance_dashboard_api.dto;


import com.rishi.finance_dashboard_api.model.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionRequest {

    @NotNull @Positive
    private BigDecimal amount;

    @NotNull
    private TransactionType type;

    @NotBlank @Size(max = 50)
    private String category;

    @NotNull
    private LocalDateTime transactionDate;

    private String description;


}
