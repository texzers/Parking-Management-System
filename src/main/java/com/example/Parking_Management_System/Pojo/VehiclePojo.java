package com.example.Parking_Management_System.Pojo;

import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public class VehiclePojo {
    @NotNull
    private Long id;
    @NotNull
    private String vehicleNumber;
    @NotNull
    private String vehicleType;
    @NotNull
    private String brand;
    @NotNull
    private String colour;

    public VehiclePojo() {
    }

    public VehiclePojo(Long id, String vehicleNumber, String vehicleType, String brand, String colour) {
        this.id = id;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.brand = brand;
        this.colour = colour;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }
}
