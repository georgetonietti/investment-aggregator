package com.dev.investment_aggregator.DTO;

import java.util.List;

public record ResponseBrapiDTO(
        List<StockDTO> results
) {
}
