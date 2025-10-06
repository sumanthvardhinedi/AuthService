package com.example.authservice.Request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RefreshTokenRequestDTO {
    private String token;

    public RefreshTokenRequestDTO() {}

    public RefreshTokenRequestDTO(String token) {
        this.token = token;
    }

}
