package com.dev.investment_aggregator.service;

import com.dev.investment_aggregator.DTO.*;
import com.dev.investment_aggregator.entity.Stock;
import com.dev.investment_aggregator.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockRepository stockRepository;

    public ResponseStockDTO createStock(CreateStockDTO createStockDTO) {
        Stock stock = Stock
                .builder()
                .stockId(createStockDTO.stockId())
                .description(createStockDTO.description())
                .build();

        stockRepository.save(stock);

        return mapToResponseStockDTO(stock);
    }

    public List<ResponseStockDTO> getStocks() {
        List<Stock> stocks = stockRepository.findAll();
        return stocks
                .stream()
                .map(this::mapToResponseStockDTO)
                .toList();
    }

    private ResponseStockDTO mapToResponseStockDTO(Stock stock) {
        return new ResponseStockDTO(
                stock.getStockId(),
                stock.getDescription()
        );
    }
}
