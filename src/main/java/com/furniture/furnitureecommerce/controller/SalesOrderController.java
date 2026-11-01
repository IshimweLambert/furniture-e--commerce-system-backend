package com.furniture.furnitureecommerce.controller;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.furniture.furnitureecommerce.domain.OrderStatus;
import com.furniture.furnitureecommerce.domain.SalesOrder;
import com.furniture.furnitureecommerce.service.SalesOrderService;

@RestController
@RequestMapping("/api/sales-orders")
public class SalesOrderController {

    @Autowired
    private SalesOrderService salesOrderService;

    // D1: 201 saved, 400 past date, 409 salesperson already booked that date
    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody SalesOrder salesOrder) {
        String message = salesOrderService.save(salesOrder);
        if (message.equals("Sales order saved successfully")) {
            return new ResponseEntity<>(message, HttpStatus.CREATED);
        } else if (message.startsWith("Sales order date")) {
            return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(salesOrderService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable UUID id) {
        Optional<SalesOrder> found = salesOrderService.findById(id);
        if (found.isEmpty()) {
            return new ResponseEntity<>("The sales order with that id does not exist", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(found.get(), HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> update(@PathVariable UUID id, @RequestBody SalesOrder salesOrder) {
        String message = salesOrderService.update(id, salesOrder);
        if (message.equals("Sales order updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        }
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }

    // E3: 200 deleted, 404 unknown id, 409 the order has product reviews
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        String message = salesOrderService.delete(id);
        if (message.equals("Sales order deleted successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.equals("The sales order with that id does not exist")) {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(message, HttpStatus.CONFLICT);
        }
    }

    // B2
    @GetMapping("/by-status")
    public ResponseEntity<?> getByStatus(@RequestParam OrderStatus status) {
        return new ResponseEntity<>(salesOrderService.findByStatus(status), HttpStatus.OK);
    }

    // B3: the Strings are parsed into LocalDate here in the controller
    @GetMapping("/between")
    public ResponseEntity<?> getBetween(@RequestParam String start, @RequestParam String end) {
        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);
        return new ResponseEntity<>(salesOrderService.findBetween(startDate, endDate), HttpStatus.OK);
    }

    // D2
    @PatchMapping("/{id}/status")
    public ResponseEntity<String> updateStatus(@PathVariable UUID id, @RequestParam OrderStatus status) {
        String message = salesOrderService.updateStatus(id, status);
        if (message.equals("Sales order status updated successfully")) {
            return new ResponseEntity<>(message, HttpStatus.OK);
        } else if (message.startsWith("Cannot change status")) {
            return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
        }
    }

    // F1
    @GetMapping("/stats/by-status")
    public ResponseEntity<?> getStatsByStatus() {
        return new ResponseEntity<>(salesOrderService.countPerStatus(), HttpStatus.OK);
    }

    // F2
    @PatchMapping("/cancel-day")
    public ResponseEntity<String> cancelDay(@RequestParam UUID salespersonId, @RequestParam String date) {
        LocalDate day = LocalDate.parse(date);
        String message = salesOrderService.cancelDay(salespersonId, day);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    // Bonus: the Pageable is built here from the three parameters
    @GetMapping("/page")
    public ResponseEntity<?> getPage(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "5") int size,
                                     @RequestParam(defaultValue = "orderDate,desc") String sort) {
        String[] parts = sort.split(",");
        Sort.Direction direction = Sort.Direction.ASC;
        if (parts.length > 1) {
            direction = Sort.Direction.fromString(parts[1]);
        }
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, parts[0]));
        return new ResponseEntity<>(salesOrderService.findPage(pageable), HttpStatus.OK);
    }
}
