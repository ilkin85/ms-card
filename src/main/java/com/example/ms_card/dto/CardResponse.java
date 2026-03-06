package com.example.ms_card.dto;

import java.math.BigDecimal;

public record CardResponse(
        Long id,
        String cardNumber,
        String holderName,
        String expiryDate,
        BigDecimal balance,
        String status
) {}