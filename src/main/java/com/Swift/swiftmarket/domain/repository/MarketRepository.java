package com.Swift.swiftmarket.domain.repository;

import com.Swift.swiftmarket.domain.model.Market;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MarketRepository extends JpaRepository<Market, Long> {

}
