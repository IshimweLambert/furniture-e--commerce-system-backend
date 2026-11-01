package com.furniture.furnitureecommerce.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furniture.furnitureecommerce.domain.OrderStatus;
import com.furniture.furnitureecommerce.domain.ProductReview;
import com.furniture.furnitureecommerce.domain.SalesOrder;
import com.furniture.furnitureecommerce.repository.ProductReviewRepository;
import com.furniture.furnitureecommerce.repository.SalesOrderRepository;

@Service
public class ProductReviewService {

    @Autowired
    private ProductReviewRepository productReviewRepository;

    @Autowired
    private SalesOrderRepository salesOrderRepository;

    // E1
    public String save(ProductReview productReview, UUID salesOrderId) {
        Optional<SalesOrder> found = salesOrderRepository.findById(salesOrderId);
        if (found.isEmpty()) {
            return "The sales order with that id does not exist";
        }
        SalesOrder salesOrder = found.get();
        if (salesOrder.getStatus() != OrderStatus.DELIVERED) {
            return "Product reviews are only for DELIVERED sales orders";
        }
        productReview.setReviewDate(LocalDate.now());
        productReview.setSalesOrder(salesOrder);
        productReviewRepository.save(productReview);
        return "Product review saved successfully";
    }

    public List<ProductReview> findAll() {
        return productReviewRepository.findAll();
    }

    // E2
    public List<ProductReview> findHistoryOfCustomer(String customerNumber) {
        return productReviewRepository.findHistoryOfCustomer(customerNumber);
    }

    // E3
    public String delete(UUID id) {
        if (!productReviewRepository.existsById(id)) {
            return "The product review with that id does not exist";
        }
        productReviewRepository.deleteById(id);
        return "Product review deleted successfully";
    }
}
