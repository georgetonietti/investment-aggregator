package com.dev.investment_aggregator.DTO;

public record CreateAccountDTO(
        String description,
        String street,
        Integer number
) {
}
