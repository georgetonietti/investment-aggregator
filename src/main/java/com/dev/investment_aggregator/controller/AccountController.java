package com.dev.investment_aggregator.controller;

import com.dev.investment_aggregator.DTO.AssociateAccountStock;
import com.dev.investment_aggregator.DTO.ResponseAccountStockDTO;
import com.dev.investment_aggregator.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping("/{accountId}/stocks")
    public ResponseEntity<ResponseAccountStockDTO> createAccount(
            @PathVariable("accountId") UUID accountId,
            @RequestBody @Valid AssociateAccountStock associateAccountStock)
    {

        ResponseAccountStockDTO responseAccountStockDTO = accountService.associateAccountStock(accountId, associateAccountStock);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseAccountStockDTO);
    }

    @GetMapping("/{accountId}/stocks")
    public ResponseEntity<List<ResponseAccountStockDTO>> listStocksOnAccount(@PathVariable("accountId") UUID accountId) {

        List<ResponseAccountStockDTO> responseAccountStocksDTO =  accountService.listStocksOnAccount(accountId);

        return ResponseEntity.ok(responseAccountStocksDTO);
    }
}
