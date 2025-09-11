package com.mcavus.portfoy.user.service;

import com.mcavus.portfoy.account.dto.AccountResponseDto;
import com.mcavus.portfoy.user.dto.LoginRequestDto;
import com.mcavus.portfoy.user.dto.LoginResponseDto;

import java.util.List;

public interface AuthenticationService {

    LoginResponseDto login(LoginRequestDto requestDto);
}
