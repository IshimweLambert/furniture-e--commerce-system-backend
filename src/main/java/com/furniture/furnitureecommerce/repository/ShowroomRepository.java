package com.furniture.furnitureecommerce.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.furniture.furnitureecommerce.domain.Showroom;

public interface ShowroomRepository extends JpaRepository<Showroom, UUID> {

    // C2: JPQL with a NOT EXISTS subquery
    @Query("SELECT l FROM Showroom l WHERE NOT EXISTS (SELECT p FROM Salesperson p WHERE p.showroom = l) ORDER BY l.showroomNumber")
    List<Showroom> findFreeShowrooms();

    // D4: derived query
    Optional<Showroom> findByShowroomNumber(int showroomNumber);
}
