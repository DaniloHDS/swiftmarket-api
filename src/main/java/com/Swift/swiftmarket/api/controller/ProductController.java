package com.Swift.swiftmarket.api.controller;

import com.Swift.swiftmarket.domain.model.Product;
import com.Swift.swiftmarket.domain.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping
    public Page<Product> list(@PageableDefault(size = 10) Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @GetMapping("/by-market/{marketId}")
    public Page<Product> listByMarket(@PathVariable Long marketId,
                                      @PageableDefault(size = 10) Pageable pageable) {
        return productRepository.findByMarketId(marketId, pageable);
    }
}
