package com.mcavus.portfoy.user.mapper;

import com.mcavus.portfoy.user.domain.User;
import com.mcavus.portfoy.user.dto.CreateUserRequestDto;
import com.mcavus.portfoy.user.dto.UserResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponseDto toResponseDto(User user);

    User toEntity(CreateUserRequestDto requestDto);
}
