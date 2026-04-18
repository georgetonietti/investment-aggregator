package com.dev.investment_aggregator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "accounts_stocks")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountStock {

    @EmbeddedId
    private AccountStockId id;

    @ManyToOne
    @MapsId("accountId")
    @JoinColumn(name = "account_id")
    private Account account;

    @ManyToOne
    @MapsId("stockId")
    @JoinColumn(name = "stock_id")
    private Stock stock;

    private Integer quantity;
}
