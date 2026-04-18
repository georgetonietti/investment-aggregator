package com.dev.investment_aggregator.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateStockDTO(
        @NotBlank @NotNull @Size(min = 4,max = 5) String stockId,
        String description
) {
}
