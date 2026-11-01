package com.furniture.furnitureecommerce.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.furniture.furnitureecommerce.domain.ProductReview;
import com.furniture.furnitureecommerce.domain.SalesOrder;

public interface ProductReviewRepository extends JpaRepository<ProductReview, UUID> {

    // E2: JPQL with path navigation and ORDER BY
    @Query("SELECT d FROM ProductReview d WHERE d.salesOrder.customer.customerNumber = :customerNumber ORDER BY d.reviewDate DESC")
    List<ProductReview> findHistoryOfCustomer(@Param("customerNumber") String customerNumber);

    // E3: derived query
    boolean existsBySalesOrder(SalesOrder salesOrder);
}
