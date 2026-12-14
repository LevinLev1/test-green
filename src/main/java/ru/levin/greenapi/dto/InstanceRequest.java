package ru.levin.greenapi.dto;

import jakarta.validation.constraints.NotBlank;

public record InstanceRequest(
        @NotBlank String idInstance,
        @NotBlank String apiTokenInstance
) {
}
