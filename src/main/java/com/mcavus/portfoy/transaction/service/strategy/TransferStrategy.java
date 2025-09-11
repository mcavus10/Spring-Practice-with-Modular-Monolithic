package com.mcavus.portfoy.transaction.service.strategy;

import java.math.BigDecimal;

public interface TransferStrategy {
    void executeTransfer(Long sourceAccountId, Long destinationAccountId, BigDecimal amount);
    String getStrategyType();
}
