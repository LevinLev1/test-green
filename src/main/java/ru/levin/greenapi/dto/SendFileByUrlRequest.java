package ru.levin.greenapi.dto;

import jakarta.validation.constraints.NotBlank;

public record SendFileByUrlRequest(
        @NotBlank String idInstance,
        @NotBlank String apiTokenInstance,
        @NotBlank String phone,
        @NotBlank String urlFile
) {
}
