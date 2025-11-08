package com.example.Parking_Management_System.Repo;

import com.example.Parking_Management_System.Entity.Tariff;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TariffRepo extends JpaRepository<Tariff,Long> {
    Optional<Tariff> findByDuration(int duration);
    @Transactional
    void deleteByDuration(int duration);
    @Modifying
    @Transactional
    @Query("UPDATE Tariff t SET t.amount = :amount WHERE t.duration = :duration")
    void updateChargesByDuration(@Param("duration") int duration, @Param("amount") double amount);
}
