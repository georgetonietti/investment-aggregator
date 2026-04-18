package com.dev.investment_aggregator.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateUserDTO(
        @NotBlank @NotNull String userName,
        @NotBlank @NotNull String email,
        @NotBlank @NotNull String password
) {
}
