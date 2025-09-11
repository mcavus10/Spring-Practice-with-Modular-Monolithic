package com.mcavus.portfoy.transaction.controller;

import com.mcavus.portfoy.transaction.dto.TransactionRequestDto;
import com.mcavus.portfoy.transaction.dto.TransactionResponseDto;
import com.mcavus.portfoy.transaction.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponseDto> transferMoney(@Valid @RequestBody TransactionRequestDto transactionRequestDto) {
        TransactionResponseDto responseDto = transactionService.performTransfer(transactionRequestDto);
        return ResponseEntity.ok(responseDto);
    }

}
