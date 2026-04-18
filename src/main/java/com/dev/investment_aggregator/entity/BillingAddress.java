package com.dev.investment_aggregator.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "billingaddress")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BillingAddress {

    @Id
    @Column(name =  "account_id")
    private UUID id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(name = "street")
    private String street;

    @Column(name = "number")
    private Integer number;
}
