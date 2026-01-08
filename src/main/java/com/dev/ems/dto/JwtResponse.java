package com.dev.ems.dto;

import lombok.Data;

@Data
public class JwtResponse {
    private String accessToken;
    private String tokenType = "Bearer";

    // If you are using @AllArgsConstructor from Lombok, it creates this:
    public JwtResponse(String accessToken) {
        this.accessToken = accessToken;
    }
}