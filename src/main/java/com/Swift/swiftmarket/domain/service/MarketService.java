package com.Swift.swiftmarket.domain.service;

import com.Swift.swiftmarket.domain.model.Market;
import com.Swift.swiftmarket.domain.repository.MarketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MarketService {

    @Autowired
    private MarketRepository repository;

    @Transactional
    public Market save(Market market) {
        return repository.save(market);
    }
}
