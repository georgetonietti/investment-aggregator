package com.dev.investment_aggregator.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateUserDTO(
        @NotBlank(message = "O nome do usuário não pode estar vazio")
        @NotNull(message = "O nome do usuário é obrigatório")
        String userName
) {
}
