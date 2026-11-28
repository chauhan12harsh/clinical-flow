package com.clinicalflow.authentication.dto;

import com.clinicalflow.authentication.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthResponse {

    private String accessToken;
    private String tokenType;
    private String email;
    private Role role;
}