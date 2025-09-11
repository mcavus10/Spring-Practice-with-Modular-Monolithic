package com.mcavus.portfoy.account.service.impl;

import com.mcavus.portfoy.account.api.AccountApi;
import com.mcavus.portfoy.account.domain.Account;
import com.mcavus.portfoy.account.domain.AccountType;
import com.mcavus.portfoy.account.dto.AccountResponseDto;
import com.mcavus.portfoy.account.dto.CreateAccountRequestDto;
import com.mcavus.portfoy.account.mapper.AccountMapper;
import com.mcavus.portfoy.account.repository.AccountRepository;
import com.mcavus.portfoy.account.service.AccountService;
import com.mcavus.portfoy.exception.AccountAlreadyExistsException;
import com.mcavus.portfoy.exception.AccountNotFoundException;
import com.mcavus.portfoy.exception.InsufficientFundsException;
import com.mcavus.portfoy.exception.UserNotFoundException;
import com.mcavus.portfoy.user.api.UserApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService, AccountApi {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final UserApi userApi;


    @Override
    public AccountResponseDto createAccount(CreateAccountRequestDto requestDto) {
        if (!userApi.userExists(requestDto.getUserId())){
            throw new UserNotFoundException("User with ID " + requestDto.getUserId() + " not found.");
        }
        if (accountRepository.existsByUserIdAndAccountType(requestDto.getUserId(), requestDto.getAccountType())){
            throw new AccountAlreadyExistsException("User already has an account of type " + requestDto.getAccountType());
        }
        Account newAccount = Account.builder()
                .userId(requestDto.getUserId())
                .accountType(requestDto.getAccountType())
                .accountNumber(UUID.randomUUID().toString())
                .balance(BigDecimal.ZERO)
                .createdAt(LocalDateTime.now())
                .build();
        Account savedAccount = accountRepository.save(newAccount);
        return accountMapper.toResponseDto(savedAccount);
    }

    @Override
    public List<AccountResponseDto> getAccountsByUserId(Long userId) {
        return accountRepository.findByUserId(userId)
                .stream()
                .map(accountMapper::toResponseDto)
                .toList();

    }

    @Override
    public List<AccountResponseDto> getAccountsByUserId(Long targetUserId, String requestingUsername) {
        String targetUsername = userApi.findUsernameById(targetUserId);

        if (!targetUsername.equals(requestingUsername)){
            throw new SecurityException("User with ID " + requestingUsername + " not found.");
        }
        return accountRepository.findByUserId(targetUserId)
                .stream()
                .map(accountMapper::toResponseDto)
                .toList();
    }

    @Override
    public void debit(Long accountId, BigDecimal amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account with ID " + accountId + " not found."));

        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient balance for account ID " + accountId);
        }

        BigDecimal newBalance = account.getBalance().subtract(amount);
        account.setBalance(newBalance);
        accountRepository.save(account);
    }

    @Override
    public void credit(Long accountId, BigDecimal amount) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account with ID " + accountId + " not found."));
        BigDecimal newBalance = account.getBalance().add(amount);
        account.setBalance(newBalance);
        accountRepository.save(account);
    }
}
