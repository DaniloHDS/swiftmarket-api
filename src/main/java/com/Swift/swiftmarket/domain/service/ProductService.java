package com.Swift.swiftmarket.domain.service;

import com.Swift.swiftmarket.domain.model.Category;
import com.Swift.swiftmarket.domain.model.Product;
import com.Swift.swiftmarket.domain.model.Market;
import com.Swift.swiftmarket.domain.repository.CategoryRepository;
import com.Swift.swiftmarket.domain.repository.ProductRepository;
import com.Swift.swiftmarket.domain.repository.MarketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private MarketRepository marketRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Transactional
    public Product save(Product product, Long marketId, Long categoryId) {
        Market market = marketRepository.findById(marketId)
                .orElseThrow(() -> new RuntimeException("Market not found"));

        if (categoryId != null) {
            Category category = categoryRepository.findById(categoryId)
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }

        product.setMarket(market);
        return productRepository.save(product);
    }

}
