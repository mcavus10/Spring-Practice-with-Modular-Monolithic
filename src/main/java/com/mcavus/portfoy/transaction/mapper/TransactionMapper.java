package com.mcavus.portfoy.transaction.mapper;

import com.mcavus.portfoy.transaction.domain.Transaction;
import com.mcavus.portfoy.transaction.dto.TransactionRequestDto;
import com.mcavus.portfoy.transaction.dto.TransactionResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    Transaction toEntity(TransactionRequestDto requestDto);
    TransactionResponseDto toResponseDto(Transaction transaction);
}
