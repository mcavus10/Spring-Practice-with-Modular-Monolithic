package com.mcavus.portfoy.transaction.service.strategy;

import com.mcavus.portfoy.account.api.AccountApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("STANDARD")
@RequiredArgsConstructor
public class StandardTransferStrategy implements  TransferStrategy {
    private final AccountApi accountApi;

    @Override
    public void executeTransfer(Long sourceAccountId, Long destinationAccountId, BigDecimal amount) {
        accountApi.debit(sourceAccountId, amount);
        accountApi.credit(destinationAccountId, amount);
    }

    @Override
    public String getStrategyType() {
        return "STANDARD";
    }
}
