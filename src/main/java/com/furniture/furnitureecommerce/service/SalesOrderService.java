package com.furniture.furnitureecommerce.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.furniture.furnitureecommerce.domain.OrderStatus;
import com.furniture.furnitureecommerce.domain.SalesOrder;
import com.furniture.furnitureecommerce.repository.ProductReviewRepository;
import com.furniture.furnitureecommerce.repository.SalesOrderRepository;

@Service
public class SalesOrderService {

    @Autowired
    private SalesOrderRepository salesOrderRepository;

    @Autowired
    private ProductReviewRepository productReviewRepository;

    // D1: safe saving
    public String save(SalesOrder salesOrder) {
        if (salesOrder.getOrderDate() == null) {
            return "Sales order date is required";
        }
        if (salesOrder.getOrderDate().isBefore(LocalDate.now())) {
            return "Sales order date cannot be in the past";
        }
        if (salesOrder.getSalesperson() != null
                && salesOrderRepository.existsBySalespersonIdAndOrderDateAndStatusNot(
                        salesOrder.getSalesperson().getId(), salesOrder.getOrderDate(), OrderStatus.CANCELLED)) {
            return "Salesperson already has an order to follow up on that date";
        }
        salesOrder.setStatus(OrderStatus.PENDING);
        salesOrderRepository.save(salesOrder);
        return "Sales order saved successfully";
    }

    public List<SalesOrder> findAll() {
        return salesOrderRepository.findAll();
    }

    public Optional<SalesOrder> findById(UUID id) {
        return salesOrderRepository.findById(id);
    }

    public String update(UUID id, SalesOrder updated) {
        Optional<SalesOrder> found = salesOrderRepository.findById(id);
        if (found.isEmpty()) {
            return "The sales order with that id does not exist";
        }
        SalesOrder db = found.get();
        db.setOrderDate(updated.getOrderDate());
        db.setTotalAmount(updated.getTotalAmount());
        db.setDeliveryAddress(updated.getDeliveryAddress());
        if (updated.getCustomer() != null) {
            db.setCustomer(updated.getCustomer());
        }
        if (updated.getSalesperson() != null) {
            db.setSalesperson(updated.getSalesperson());
        }
        salesOrderRepository.save(db);
        return "Sales order updated successfully";
    }

    // E3: a sales order that has product reviews cannot be deleted
    public String delete(UUID id) {
        Optional<SalesOrder> found = salesOrderRepository.findById(id);
        if (found.isEmpty()) {
            return "The sales order with that id does not exist";
        }
        if (productReviewRepository.existsBySalesOrder(found.get())) {
            return "That sales order has product reviews, delete them first";
        }
        salesOrderRepository.deleteById(id);
        return "Sales order deleted successfully";
    }

    // B2
    public List<SalesOrder> findByStatus(OrderStatus status) {
        return salesOrderRepository.findByStatusOrderByOrderDateAsc(status);
    }

    // B3
    public List<SalesOrder> findBetween(LocalDate start, LocalDate end) {
        return salesOrderRepository.findByOrderDateBetweenOrderByOrderDateAsc(start, end);
    }

    // D2: status flow, compared with ==
    public String updateStatus(UUID id, OrderStatus newStatus) {
        Optional<SalesOrder> found = salesOrderRepository.findById(id);
        if (found.isEmpty()) {
            return "The sales order with that id does not exist";
        }
        SalesOrder order = found.get();
        OrderStatus current = order.getStatus();
        boolean allowed = false;
        if (current == OrderStatus.PENDING && (newStatus == OrderStatus.PAID || newStatus == OrderStatus.CANCELLED)) {
            allowed = true;
        }
        if (current == OrderStatus.PAID && (newStatus == OrderStatus.DELIVERED || newStatus == OrderStatus.CANCELLED)) {
            allowed = true;
        }
        if (!allowed) {
            return "Cannot change status from " + current + " to " + newStatus;
        }
        order.setStatus(newStatus);
        salesOrderRepository.save(order);
        return "Sales order status updated successfully";
    }

    // F1
    public List<Object[]> countPerStatus() {
        return salesOrderRepository.countOrdersPerStatus();
    }

    // F2
    @Transactional
    public String cancelDay(UUID salespersonId, LocalDate date) {
        int count = salesOrderRepository.cancelDay(salespersonId, date, OrderStatus.CANCELLED, OrderStatus.DELIVERED);
        return count + " sales orders cancelled";
    }

    // Bonus: page by page
    public Page<SalesOrder> findPage(Pageable pageable) {
        return salesOrderRepository.findAll(pageable);
    }
}
