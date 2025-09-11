package com.mcavus.portfoy.user.service.impl;

import com.mcavus.portfoy.config.JwtUtil;
import com.mcavus.portfoy.user.dto.LoginRequestDto;
import com.mcavus.portfoy.user.dto.LoginResponseDto;
import com.mcavus.portfoy.user.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;



    @Override
    public LoginResponseDto login(LoginRequestDto requestDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(requestDto.getUsername(), requestDto.getPassword())
        );
        final UserDetails userDetails = userDetailsService.loadUserByUsername(requestDto.getUsername());
        final String token = jwtUtil.generateToken(userDetails);

        return new LoginResponseDto(token);
    }
}
