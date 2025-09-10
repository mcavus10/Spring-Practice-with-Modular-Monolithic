package com.mcavus.portfoy.transaction.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionRequestDto {
    private Long sourceAccountId;
    private Long destinationAccountId;
    private BigDecimal amount;
}
