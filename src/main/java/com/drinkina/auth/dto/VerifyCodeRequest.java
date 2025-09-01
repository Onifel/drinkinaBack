package com.drinkina.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record VerifyCodeRequest(
        @NotBlank String phone,
        @NotBlank String code
) {}
