package com.furniture.furnitureecommerce.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.furniture.furnitureecommerce.domain.Customer;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    // B1: derived query (IgnoreCase, OrderBy)
    List<Customer> findByLastNameIgnoreCaseOrderByFirstNameAsc(String lastName);

    // C4: JPQL with DISTINCT and path navigation
    @Query("SELECT DISTINCT o.customer FROM SalesOrder o WHERE o.salesperson.id = :salespersonId")
    List<Customer> findCustomersOfSalesperson(@Param("salespersonId") UUID salespersonId);
}
