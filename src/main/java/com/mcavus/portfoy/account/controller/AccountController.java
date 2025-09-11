package com.mcavus.portfoy.account.controller;

import com.mcavus.portfoy.account.dto.AccountResponseDto;
import com.mcavus.portfoy.account.dto.CreateAccountRequestDto;
import com.mcavus.portfoy.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponseDto> createAccount(@RequestBody CreateAccountRequestDto requestDto){
        AccountResponseDto account = accountService.createAccount(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }

    @GetMapping("/users/{userId}/accounts")
    public ResponseEntity<List<AccountResponseDto>> getAccountsByUserId(@PathVariable Long userId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String requestingUsername = authentication.getName();
        List<AccountResponseDto> accounts = accountService.getAccountsByUserId(userId,requestingUsername);
        return ResponseEntity.ok(accounts);
    }

}
