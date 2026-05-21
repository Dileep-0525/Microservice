package com.vd.dto;

import lombok.Data;

@Data
public class UserValidationResponse {

    private String username;

    private Integer tokenVersion;
}