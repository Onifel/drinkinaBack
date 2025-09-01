package com.drinkina.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RequestCodeRequest(
        @NotBlank String name,
        @NotBlank
        @Pattern(regexp = "^\\+?[1-9]\\d{7,14}$", message = "Phone must be E.164, e.g. +15551234567")
        String phone) {}
