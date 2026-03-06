package com.example.ms_card.dto;

import jakarta.validation.constraints.NotBlank;

public record CardUpdateRequest(

        @NotBlank
        String holderName,

        @NotBlank
        String expiryDate
) {}