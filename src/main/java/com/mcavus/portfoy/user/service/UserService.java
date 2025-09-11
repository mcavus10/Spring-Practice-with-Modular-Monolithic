package com.mcavus.portfoy.user.service;

import com.mcavus.portfoy.user.dto.CreateUserRequestDto;
import com.mcavus.portfoy.user.dto.UserResponseDto;

public interface UserService {

    UserResponseDto createUser(CreateUserRequestDto requestDto);
    UserResponseDto getUserById(Long targetUserId,String requestingUsername);
}
