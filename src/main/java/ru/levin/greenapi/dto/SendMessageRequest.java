package ru.levin.greenapi.dto;

import jakarta.validation.constraints.NotBlank;

public record SendMessageRequest(
        @NotBlank String idInstance,
        @NotBlank String apiTokenInstance,
        @NotBlank String phone,
        @NotBlank String message
) {
}
