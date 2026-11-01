package com.furniture.furnitureecommerce.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.furniture.furnitureecommerce.domain.ProductReview;
import com.furniture.furnitureecommerce.service.ProductReviewService;

@RestController
@RequestMapping("/api/product-reviews")
public class ProductReviewController {

    @Autowired
    private ProductReviewService productReviewService;

    // E1: 201 saved, 404 unknown sales order, 400 sales order not DELIVERED
    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody ProductReview productReview, @RequestParam UUID salesOrderId) {
        String message = productReviewService.save(productReview, salesOrderId);
        if (message.equals("Product review saved successfully")) {
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } else if (message.equals("The sales order with that id does not exist")) {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(productReviewService.findAll(), HttpStatus.OK);
    }

    // E2
    @GetMapping("/customer/{customerNumber}")
    public ResponseEntity<?> getHistoryOfCustomer(@PathVariable String customerNumber) {
        return new ResponseEntity<>(productReviewService.findHistoryOfCustomer(customerNumber), HttpStatus.OK);
    }

    // E3
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = productReviewService.delete(id);
        if (message.equals("Product review deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        }
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }
}
