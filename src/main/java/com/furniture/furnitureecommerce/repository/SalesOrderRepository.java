package com.furniture.furnitureecommerce.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.furniture.furnitureecommerce.domain.OrderStatus;
import com.furniture.furnitureecommerce.domain.SalesOrder;

public interface SalesOrderRepository extends JpaRepository<SalesOrder, UUID> {

    // B2: derived query with an enum parameter, earliest first
    List<SalesOrder> findByStatusOrderByOrderDateAsc(OrderStatus status);

    // B3: derived query, Between is inclusive on both dates
    List<SalesOrder> findByOrderDateBetweenOrderByOrderDateAsc(LocalDate start, LocalDate end);

    // D1: derived query (existsBy, And, StatusNot)
    boolean existsBySalespersonIdAndOrderDateAndStatusNot(UUID salespersonId, LocalDate orderDate, OrderStatus status);

    // F1: JPQL, GROUP BY and COUNT
    @Query("SELECT o.status, COUNT(o) FROM SalesOrder o GROUP BY o.status")
    List<Object[]> countOrdersPerStatus();

    // F2: JPQL bulk UPDATE, one query and no Java loop
    @Modifying(clearAutomatically = true)
    @Query("UPDATE SalesOrder o SET o.status = :cancelled WHERE o.salesperson.id = :salespersonId AND o.orderDate = :orderDate AND o.status <> :delivered")
    int cancelDay(@Param("salespersonId") UUID salespersonId, @Param("orderDate") LocalDate orderDate,
                  @Param("cancelled") OrderStatus cancelled, @Param("delivered") OrderStatus delivered);

    // Bonus dashboard: derived countBy
    long countByStatus(OrderStatus status);

    long countByOrderDate(LocalDate orderDate);
}
