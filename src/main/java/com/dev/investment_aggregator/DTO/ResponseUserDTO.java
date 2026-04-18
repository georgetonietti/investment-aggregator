package com.dev.investment_aggregator.DTO;

import java.util.UUID;

public record ResponseUserDTO(
        UUID userId,
        String userName,
        String email
) {
}
