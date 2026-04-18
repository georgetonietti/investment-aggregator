package com.dev.investment_aggregator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "stocks")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Stock {

    @Id
    @Column(name = "stock_id", nullable = false, unique = true)
    private String stockId;

    @Column(name = "description")
    private String description;
}
