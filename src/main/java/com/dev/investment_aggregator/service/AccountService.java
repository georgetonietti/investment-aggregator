package com.dev.investment_aggregator.service;

import com.dev.investment_aggregator.DTO.*;
import com.dev.investment_aggregator.client.BrapiClient;
import com.dev.investment_aggregator.entity.*;
import com.dev.investment_aggregator.repository.AccountRepository;
import com.dev.investment_aggregator.repository.AccountStockRepository;
import com.dev.investment_aggregator.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final StockRepository stockRepository;
    private final AccountStockRepository accountStockRepository;
    private final BrapiClient brapiClient;

    public ResponseAccountStockDTO associateAccountStock(UUID accountId, AssociateAccountStock associateAccountStock) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Stock stock = stockRepository.findById(associateAccountStock.stockId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        AccountStockId accountStockId = AccountStockId
                .builder()
                .accountId(account.getAccountId())
                .stockId(stock.getStockId())
                .build();

        AccountStock accountStock = AccountStock
                .builder()
                .id(accountStockId)
                .account(account)
                .stock(stock)
                .quantity(associateAccountStock.quantity())
                .build();

        AccountStock createdAccountStock = accountStockRepository.save(accountStock);
        return mapToResponseAccountStockDTO(createdAccountStock);
    }

    public List<ResponseAccountStockDTO> listStocksOnAccount(UUID accountId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return account
                .getAccountStocks()
                .stream()
                .map(this::mapToResponseAccountStockDTO)
                .toList();
    }

    private ResponseAccountStockDTO mapToResponseAccountStockDTO(AccountStock accountStock) {
        return new ResponseAccountStockDTO(
                accountStock.getStock().getStockId(),
                accountStock.getQuantity(),
                getTotal(
                        accountStock.getStock().getStockId(),
                        accountStock.getQuantity()
                )
        );
    }

    private double getTotal(String stockId, int quantity) {
        ResponseBrapiDTO response = brapiClient.getQuote(stockId);

        if(response.results().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        StockDTO sotckDTO = response.results().getFirst();
        double price = sotckDTO.regularMarketPrice();

        return quantity * price;
    }
}
