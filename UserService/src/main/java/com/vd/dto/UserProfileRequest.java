package com.vd.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserProfileRequest {

    private String name;

    private String email;

    private String department;

    private String role;
}
