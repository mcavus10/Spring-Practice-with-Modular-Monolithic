package com.mcavus.portfoy.transaction.service;

import com.mcavus.portfoy.transaction.dto.TransactionRequestDto;
import com.mcavus.portfoy.transaction.dto.TransactionResponseDto;

public interface TransactionService {


    public TransactionResponseDto performTransfer(TransactionRequestDto requestDto);
}
