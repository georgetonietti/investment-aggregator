package com.dev.investment_aggregator.DTO;

import java.util.UUID;

public record ResponseAccountDTO(
        UUID accountId,
        String description
) {
}
