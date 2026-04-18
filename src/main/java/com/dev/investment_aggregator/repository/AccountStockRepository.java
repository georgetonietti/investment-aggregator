package com.dev.investment_aggregator.repository;

import com.dev.investment_aggregator.entity.AccountStock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AccountStockRepository extends JpaRepository<AccountStock, UUID> {
}
