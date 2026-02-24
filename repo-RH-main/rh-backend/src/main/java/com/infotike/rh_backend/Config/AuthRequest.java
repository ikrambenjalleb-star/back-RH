package com.infotike.rh_backend.Config;

import lombok.Data;

@Data
public class AuthRequest {
    private String  email;
    private String password;
}