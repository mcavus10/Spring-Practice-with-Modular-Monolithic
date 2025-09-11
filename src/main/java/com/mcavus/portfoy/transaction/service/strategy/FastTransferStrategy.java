package com.mcavus.portfoy.transaction.service.strategy;

import com.mcavus.portfoy.account.api.AccountApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component("FAST")
@RequiredArgsConstructor
public class FastTransferStrategy implements  TransferStrategy {
    private final AccountApi accountApi;
    private static final BigDecimal FEE = new BigDecimal("1.00");


    @Override
    public void executeTransfer(Long sourceAccountId, Long destinationAccountId, BigDecimal amount) {
        accountApi.debit(sourceAccountId,amount.add(FEE)); //commission
        accountApi.credit(destinationAccountId,amount);
    }

    @Override
    public String getStrategyType() {
        return "FAST";
    }
}
