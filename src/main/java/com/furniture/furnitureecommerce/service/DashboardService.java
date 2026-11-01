package com.furniture.furnitureecommerce.service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.furniture.furnitureecommerce.domain.OrderStatus;
import com.furniture.furnitureecommerce.repository.CustomerRepository;
import com.furniture.furnitureecommerce.repository.ProductReviewRepository;
import com.furniture.furnitureecommerce.repository.SalesOrderRepository;
import com.furniture.furnitureecommerce.repository.SalespersonRepository;
import com.furniture.furnitureecommerce.repository.ShowroomRepository;

@Service
public class DashboardService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private SalespersonRepository salespersonRepository;

    @Autowired
    private ShowroomRepository showroomRepository;

    @Autowired
    private SalesOrderRepository salesOrderRepository;

    @Autowired
    private ProductReviewRepository productReviewRepository;

    public Map<String, Long> summary() {
        Map<String, Long> summary = new LinkedHashMap<>();
        summary.put("customers", customerRepository.count());
        summary.put("salespersons", salespersonRepository.count());
        summary.put("freeShowrooms", (long) showroomRepository.findFreeShowrooms().size());
        summary.put("ordersToday", salesOrderRepository.countByOrderDate(LocalDate.now()));
        summary.put("pending", salesOrderRepository.countByStatus(OrderStatus.PENDING));
        summary.put("reviews", productReviewRepository.count());
        return summary;
    }
}
