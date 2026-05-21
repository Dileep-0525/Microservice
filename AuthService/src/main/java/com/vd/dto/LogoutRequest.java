package com.vd.dto;

import lombok.Data;

@Data
public class LogoutRequest {

    private String refreshToken;
}