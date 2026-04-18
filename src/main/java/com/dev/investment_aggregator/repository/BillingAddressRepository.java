package com.dev.investment_aggregator.repository;

import com.dev.investment_aggregator.entity.AccountStockId;
import com.dev.investment_aggregator.entity.BillingAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillingAddressRepository extends JpaRepository<BillingAddress, AccountStockId> {
}
