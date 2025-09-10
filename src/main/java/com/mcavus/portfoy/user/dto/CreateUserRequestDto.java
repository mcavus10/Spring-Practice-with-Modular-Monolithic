package com.mcavus.portfoy.user.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateUserRequestDto {

    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
}
