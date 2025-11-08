package com.example.Parking_Management_System.Exceptions;

public class VehicleNotFound extends RuntimeException{
    public VehicleNotFound(String msg){
        super(msg);
    }
}
