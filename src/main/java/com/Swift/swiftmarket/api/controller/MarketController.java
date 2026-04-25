package com.Swift.swiftmarket.api.controller;

import com.Swift.swiftmarket.api.dto.MarketDTO;
import com.Swift.swiftmarket.domain.model.Market;
import com.Swift.swiftmarket.domain.repository.MarketRepository;
import com.Swift.swiftmarket.domain.service.MarketService;
import jakarta.validation.Valid;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/markets")
public class MarketController {

    @Autowired
    private MarketRepository repository;

    @Autowired
    private MarketService service;

    @GetMapping
    public List<Market> list() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<Market> create(@RequestBody @Valid MarketDTO dto) {
        var market = new Market();
        BeanUtils.copyProperties(dto, market);

        Market savedmarket = service.save(market);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedmarket);
    }
}
