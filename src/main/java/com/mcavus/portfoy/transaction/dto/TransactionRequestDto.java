package com.mcavus.portfoy.transaction.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionRequestDto {
    @NotNull(message = "Source account ID cannot be null")
    private Long sourceAccountId;
    @NotNull(message = "Destination account ID cannot be null")
    private Long destinationAccountId;
    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    private BigDecimal amount;

    @NotBlank(message = "Transfer type cannot be blank")
    private String transferType;
}
