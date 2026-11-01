package com.furniture.furnitureecommerce.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.furniture.furnitureecommerce.domain.ProductLine;

public interface ProductLineRepository extends JpaRepository<ProductLine, UUID> {

    // C3: JPQL with IS EMPTY on the salespersons collection
    @Query("SELECT p FROM ProductLine p WHERE p.salespersons IS EMPTY")
    List<ProductLine> findUnusedProductLines();
}
