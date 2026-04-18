package com.dev.investment_aggregator.controller;

import com.dev.investment_aggregator.DTO.CreateStockDTO;
import com.dev.investment_aggregator.DTO.CreateUserDTO;
import com.dev.investment_aggregator.DTO.ResponseStockDTO;
import com.dev.investment_aggregator.DTO.ResponseUserDTO;
import com.dev.investment_aggregator.service.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @PostMapping
    public ResponseEntity<ResponseStockDTO> createStock(@RequestBody CreateStockDTO createStockDTO) {
        ResponseStockDTO stock = stockService.createStock(createStockDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(stock);
    }

    @GetMapping
    public ResponseEntity<List<ResponseStockDTO>> getStocks() {
        List<ResponseStockDTO> stocks = stockService.getStocks();
        return ResponseEntity.ok(stocks);
    }

}
