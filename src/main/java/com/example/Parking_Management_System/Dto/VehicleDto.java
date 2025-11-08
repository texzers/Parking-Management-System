package com.example.Parking_Management_System.Dto;

import java.time.LocalDateTime;

public class VehicleDto {
    private String vehicleNumber;
    private LocalDateTime inTime;
    private LocalDateTime outTime;
    private long durationHours;
    private double tariffAmount;
    private double totalFee;
    private String message;

    public VehicleDto() {
    }

    public VehicleDto(String vehicleNumber, LocalDateTime inTime, LocalDateTime outTime, long durationHours, double tariffAmount, double totalFee, String message) {
        this.vehicleNumber = vehicleNumber;
        this.inTime = inTime;
        this.outTime = outTime;
        this.durationHours = durationHours;
        this.tariffAmount = tariffAmount;
        this.totalFee = totalFee;
        this.message = message;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public LocalDateTime getInTime() {
        return inTime;
    }

    public void setInTime(LocalDateTime inTime) {
        this.inTime = inTime;
    }

    public LocalDateTime getOutTime() {
        return outTime;
    }

    public void setOutTime(LocalDateTime outTime) {
        this.outTime = outTime;
    }

    public long getDurationHours() {
        return durationHours;
    }

    public void setDurationHours(long durationHours) {
        this.durationHours = durationHours;
    }

    public double getTariffAmount() {
        return tariffAmount;
    }

    public void setTariffAmount(double tariffAmount) {
        this.tariffAmount = tariffAmount;
    }

    public double getTotalFee() {
        return totalFee;
    }

    public void setTotalFee(double totalFee) {
        this.totalFee = totalFee;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
