package com.example.Parking_Management_System.Controller;

import com.example.Parking_Management_System.Pojo.TariffPojo;
import com.example.Parking_Management_System.Pojo.VehiclePojo;
import com.example.Parking_Management_System.Service.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("parking")
public class Controller {
    @Autowired
    private Services services;

    @PostMapping("/vehicle")
    public ResponseEntity<?> vehicle(@RequestBody VehiclePojo vehiclePojo)
    {
        return ResponseEntity.ok(services.vehicle(vehiclePojo));
    }

    @GetMapping("/vehicle/{vehicleNumber}")
    public ResponseEntity<?> getVehicleTariff(@PathVariable String vehicleNumber) {
        return ResponseEntity.ok(services.vehicleTariff(vehicleNumber));
    }

    @PostMapping("/tariff")
    public ResponseEntity<?> getVehicleTariff(@RequestBody TariffPojo tariffPojo){
        return ResponseEntity.ok(services.tariff(tariffPojo));
    }

    @DeleteMapping("/tariff/delete")
    public ResponseEntity<?> deleteTariff(@RequestBody TariffPojo tariffPojo){
        return ResponseEntity.ok(services.deleteTariff(tariffPojo));
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateTariff(@RequestBody TariffPojo tariffPojo){
        return ResponseEntity.ok(services.updateTariff(tariffPojo));
    }


}
