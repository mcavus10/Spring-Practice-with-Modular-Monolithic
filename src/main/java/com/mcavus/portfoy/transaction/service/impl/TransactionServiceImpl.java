package com.mcavus.portfoy.transaction.service.impl;

import com.mcavus.portfoy.exception.StrategyNotFoundException;
import com.mcavus.portfoy.transaction.domain.Transaction;
import com.mcavus.portfoy.transaction.dto.TransactionRequestDto;
import com.mcavus.portfoy.transaction.dto.TransactionResponseDto;
import com.mcavus.portfoy.transaction.mapper.TransactionMapper;
import com.mcavus.portfoy.transaction.repository.TransactionRepository;
import com.mcavus.portfoy.transaction.service.TransactionService;
import com.mcavus.portfoy.transaction.service.strategy.TransferStrategy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final Map<String, TransferStrategy> transferStrategies;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
                                  TransactionMapper transactionMapper,
                                  List<TransferStrategy> strategies) {
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
        this.transferStrategies = strategies.stream()
                .collect(Collectors.toMap(TransferStrategy::getStrategyType, Function.identity()));
    }

    @Override
    @Transactional
    public TransactionResponseDto performTransfer(TransactionRequestDto requestDto) {
        TransferStrategy strategy = transferStrategies.get(requestDto.getTransferType());
        if (strategy==null){
            throw new StrategyNotFoundException("Transfer type not found");
        }

        strategy.executeTransfer(requestDto.getSourceAccountId(), requestDto.getDestinationAccountId(), requestDto.getAmount());
        Transaction transaction = Transaction.builder()
                .sourceAccountId(requestDto.getSourceAccountId())
                .destinationAccountId(requestDto.getDestinationAccountId())
                .amount(requestDto.getAmount())
                .transferType(requestDto.getTransferType())
                .transactionDate(LocalDateTime.now())
                .build();
        Transaction savedTransaction = transactionRepository.save(transaction);
        return transactionMapper.toResponseDto(savedTransaction);
    }
}
