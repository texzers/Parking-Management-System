package com.example.Parking_Management_System.Service;
import com.example.Parking_Management_System.Dto.VehicleDto;
import com.example.Parking_Management_System.Entity.Tariff;
import com.example.Parking_Management_System.Entity.Vehicle;
import com.example.Parking_Management_System.Exceptions.TariffExist;
import com.example.Parking_Management_System.Exceptions.TariffNotFound;
import com.example.Parking_Management_System.Exceptions.VehicleInParking;
import com.example.Parking_Management_System.Exceptions.VehicleNotFound;
import com.example.Parking_Management_System.Pojo.TariffPojo;
import com.example.Parking_Management_System.Pojo.VehiclePojo;
import com.example.Parking_Management_System.Repo.TariffRepo;
import com.example.Parking_Management_System.Repo.VehicleRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

@Service
public class Services {
    @Autowired
    private VehicleRepo vehicleRepo;

    @Autowired
    private TariffRepo tariffRepo;

    private final Logger logger = LoggerFactory.getLogger(Services.class);

    private Vehicle setVehicleEntity(VehiclePojo vehiclePojo){
        return new Vehicle(vehiclePojo.getVehicleNumber(),
                vehiclePojo.getVehicleType(), vehiclePojo.getBrand(), vehiclePojo.getColour());
    }

    private Tariff setTariffEntity(TariffPojo tariffPojo){
        return new Tariff(tariffPojo.getDuration(),tariffPojo.getAmount());
    }

    public Vehicle vehicle(VehiclePojo vehiclePojo) {
        Optional<Vehicle> vehicleInfo = vehicleRepo.findByVehicleNumber(vehiclePojo.getVehicleNumber());
        if(vehicleInfo.isPresent()){
            logger.error("Vehicle already exist");
            throw new VehicleInParking("Vehicle already at parking");
        }
        Vehicle vehicle = setVehicleEntity(vehiclePojo);
        logger.info("Vehicle details inserted");
        return vehicleRepo.save(vehicle);

    }

    public VehicleDto vehicleTariff(String vehicleNumber) {

        Optional<Vehicle> vehicleInfo = vehicleRepo.findByVehicleNumber(vehicleNumber);

        if (vehicleInfo.isEmpty()){
            logger.error("vehicle not found in db");
            throw new VehicleNotFound("Vehicle not found");
        }

        Vehicle vehicle = vehicleInfo.get();

        LocalDateTime inTime = vehicle.getInTime();

        LocalDateTime now = LocalDateTime.now();

        long durationMillis = Duration.between(inTime, now).toMillis();
        int durationHours = Math.toIntExact(durationMillis / (1000 * 60 * 60));

        if (durationHours == 0) {
            durationHours = 1;
        }
        logger.info("Duration" + durationHours);
        Optional<Tariff> tariff = tariffRepo.findByDuration(durationHours);

        double amount = 0;
        if (tariff.isPresent()) {
            Tariff newTariff = tariff.get();
            amount = newTariff.getAmount();
        }

        VehicleDto vehicleDto = new VehicleDto(
                vehicle.getVehicleNumber(),
                inTime,
                now,
                durationHours,
                amount,
                amount,
                "Thanks For Visiting"
            );
        logger.info("Vehicle tariff info"+ vehicleDto);
        return vehicleDto;

    }


    public Tariff tariff(TariffPojo tariffPojo){
        Tariff entity = setTariffEntity(tariffPojo);
        Optional<Tariff> tariff = tariffRepo.findByDuration(entity.getDuration());
        if(tariff.isEmpty()){
            logger.info("New Tariff added");
            return tariffRepo.save(entity);
        }
        else {
            logger.info("user already exit in db");
            throw new TariffExist("This tariff already exist");
        }
    }

    public String updateTariff(TariffPojo tariffPojo){
        tariffRepo.updateChargesByDuration(tariffPojo.getDuration(), tariffPojo.getAmount());
        logger.info("Tariff is updated");
        return "Returns the updated tariff details.";
    }

    public String deleteTariff(TariffPojo tariffPojo){
        int duration = tariffPojo.getDuration();
        Optional<Tariff> result = tariffRepo.findByDuration(duration);
        if(result.isPresent()) {
            tariffRepo.deleteByDuration(duration);
            return "Tariff is deleted.";
        }
        else
            throw new TariffNotFound("Tariff does not found");

    }
}
