package com.dev.investment_aggregator.DTO;

public record ResponseAccountStockDTO(
        String stockId,
        int quantity,
        double total
) {
}
