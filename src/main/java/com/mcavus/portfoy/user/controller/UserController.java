package com.mcavus.portfoy.user.controller;

import com.mcavus.portfoy.user.dto.CreateUserRequestDto;
import com.mcavus.portfoy.user.dto.UserResponseDto;
import com.mcavus.portfoy.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final RedisTemplate<String, Object> redisTemplate;

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody CreateUserRequestDto requestDto) {
        UserResponseDto createdUser = userService.createUser(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String requestingUsername = authentication.getName();

        UserResponseDto userDto = userService.getUserById(id, requestingUsername);

        redisTemplate.opsForSet().add("active:users", id.toString());
        return ResponseEntity.ok(userDto);
    }
}