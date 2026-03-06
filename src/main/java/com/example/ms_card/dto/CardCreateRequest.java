package com.example.ms_card.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record CardCreateRequest(
        @NotBlank String cardNumber,
        @NotBlank String holderName,
        @NotBlank String expiryDate,
        @NotNull @PositiveOrZero BigDecimal balance
) {}