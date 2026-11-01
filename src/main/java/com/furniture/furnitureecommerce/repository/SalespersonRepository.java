package com.furniture.furnitureecommerce.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.furniture.furnitureecommerce.domain.Salesperson;
import com.furniture.furnitureecommerce.domain.Showroom;

public interface SalespersonRepository extends JpaRepository<Salesperson, UUID> {

    // C1: JPQL, JOIN on the productLines collection, LOWER for case-insensitive match
    @Query("SELECT DISTINCT s FROM Salesperson s JOIN s.productLines p WHERE LOWER(p.name) = LOWER(:name)")
    List<Salesperson> findByProductLineName(@Param("name") String name);

    // D4: derived query, is the showroom used by another salesperson?
    boolean existsByShowroomAndIdNot(Showroom showroom, UUID id);
}
