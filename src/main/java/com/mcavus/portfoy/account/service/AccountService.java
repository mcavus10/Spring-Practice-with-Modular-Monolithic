package com.mcavus.portfoy.account.service;

import com.mcavus.portfoy.account.dto.AccountResponseDto;
import com.mcavus.portfoy.account.dto.CreateAccountRequestDto;

import java.util.List;

public interface AccountService {
    AccountResponseDto createAccount(CreateAccountRequestDto requestDto);
    List<AccountResponseDto> getAccountsByUserId(Long userId);
    List<AccountResponseDto> getAccountsByUserId(Long targetUserId, String requestingUsername);

}
