package com.example.Crud.App.dto;

import lombok.Data;

@Data
public class SetPasswordRequest {
    private String token;
    private String password;
}

