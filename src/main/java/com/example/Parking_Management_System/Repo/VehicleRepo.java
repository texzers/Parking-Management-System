package com.example.Parking_Management_System.Repo;

import com.example.Parking_Management_System.Entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VehicleRepo extends JpaRepository<Vehicle,Long> {
    Optional<Vehicle> findByVehicleNumber(String vehicleNumber);
}
