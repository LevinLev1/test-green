package ru.levin.greenapi.dto;

public record ApiErrorResponse(
        int status,
        String error,
        Object details
) {
}
