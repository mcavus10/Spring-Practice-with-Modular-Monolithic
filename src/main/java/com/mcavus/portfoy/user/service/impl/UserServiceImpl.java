package com.mcavus.portfoy.user.service.impl;

import com.mcavus.portfoy.exception.DuplicateUserException;
import com.mcavus.portfoy.exception.UserNotFoundException;
import com.mcavus.portfoy.user.api.UserApi;
import com.mcavus.portfoy.user.domain.User;
import com.mcavus.portfoy.user.dto.CreateUserRequestDto;
import com.mcavus.portfoy.user.dto.UserResponseDto;
import com.mcavus.portfoy.user.mapper.UserMapper;
import com.mcavus.portfoy.user.repository.UserRepository;
import com.mcavus.portfoy.user.service.UserService;
import org.springframework.cache.annotation.Cacheable;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService, UserApi {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserResponseDto createUser(CreateUserRequestDto requestDto) {
        userRepository.findByUsernameOrEmail(requestDto.getUsername(), requestDto.getEmail())
                .ifPresent(user -> {
                    throw new DuplicateUserException("Username or email already exists");
                });

        User userToSave = userMapper.toEntity(requestDto);

        String hashedPassword = passwordEncoder.encode(requestDto.getPassword());
        userToSave.setPassword(hashedPassword);

        User savedUser = userRepository.save(userToSave);
        return userMapper.toResponseDto(savedUser);
    }

    @Override
    @Cacheable("users")
    public UserResponseDto getUserById(Long userId) {
        System.out.println("Veritabanına gidiliyor -- "+ userId +"'li kullanıcı icin. ");
        return userRepository.findById(userId)
                .map(userMapper::toResponseDto)
                .orElseThrow(() -> new UserNotFoundException("User with ID " + userId + " not found."));
    }

    @Override
    public boolean userExists(Long userId) {
        return userRepository.existsById(userId);
    }
}