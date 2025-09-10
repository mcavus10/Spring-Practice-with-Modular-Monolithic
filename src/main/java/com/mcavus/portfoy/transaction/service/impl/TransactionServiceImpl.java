package com.mcavus.portfoy.transaction.service.impl;

import com.mcavus.portfoy.account.api.AccountApi;
import com.mcavus.portfoy.account.service.AccountService;
import com.mcavus.portfoy.exception.SameAccountTransferException;
import com.mcavus.portfoy.transaction.domain.Transaction;
import com.mcavus.portfoy.transaction.dto.TransactionRequestDto;
import com.mcavus.portfoy.transaction.dto.TransactionResponseDto;
import com.mcavus.portfoy.transaction.mapper.TransactionMapper;
import com.mcavus.portfoy.transaction.repository.TransactionRepository;
import com.mcavus.portfoy.transaction.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final AccountApi accountApi;

    @Override
    @Transactional
    public TransactionResponseDto performTransfer(TransactionRequestDto requestDto) {
        if(requestDto.getSourceAccountId().equals(requestDto.getDestinationAccountId())) {
            throw new SameAccountTransferException("Same account transfer is not allowed");
        }

        accountApi.debit(requestDto.getSourceAccountId(), requestDto.getAmount());
        accountApi.credit(requestDto.getDestinationAccountId(), requestDto.getAmount());

        Transaction transaction = Transaction.builder()
                .sourceAccountId(requestDto.getSourceAccountId())
                .destinationAccountId(requestDto.getDestinationAccountId())
                .amount(requestDto.getAmount())
                .transactionDate(LocalDateTime.now())
                .build();

        Transaction savedTransaction = transactionRepository.save(transaction);
        return transactionMapper.toResponseDto(savedTransaction);
    }
}
