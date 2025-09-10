package com.mcavus.portfoy.account.api;

import java.math.BigDecimal;

public interface AccountApi {
    void debit(Long accountId, BigDecimal amount);
    void credit(Long accountId, BigDecimal amount);
}
