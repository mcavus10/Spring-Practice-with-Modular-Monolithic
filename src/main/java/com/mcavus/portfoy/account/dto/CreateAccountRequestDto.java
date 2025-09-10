package com.mcavus.portfoy.account.dto;

import com.mcavus.portfoy.account.domain.AccountType;
import lombok.Data;

@Data
public class CreateAccountRequestDto {
    private Long userId;
    private AccountType accountType;
}
