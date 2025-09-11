package com.mcavus.portfoy.transaction.service.strategy;

import com.mcavus.portfoy.account.api.AccountApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("GLOBAL")
@RequiredArgsConstructor
public class GlobalTransferStrategy implements TransferStrategy {
    private final AccountApi accountApi;
    private static final BigDecimal FEE = new BigDecimal("12.00");

    @Override
    public void executeTransfer(Long sourceAccountId, Long destinationAccountId, BigDecimal amount) {
        accountApi.debit(sourceAccountId,amount.add(FEE));
        accountApi.credit(destinationAccountId,amount);
    }

    @Override
    public String getStrategyType() {
        return "GLOBAL";
    }
}
