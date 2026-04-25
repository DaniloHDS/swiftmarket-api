package com.Swift.swiftmarket.domain.repository;

import com.Swift.swiftmarket.domain.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Return a page
    Page<Product> findByMarketId(Long marketId, Pageable pageable);
}
