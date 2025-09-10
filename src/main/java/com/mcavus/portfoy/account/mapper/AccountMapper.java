package com.mcavus.portfoy.account.mapper;

import com.mcavus.portfoy.account.domain.Account;
import com.mcavus.portfoy.account.dto.AccountResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    AccountResponseDto toResponseDto(Account account);
}
