package com.example.Parking_Management_System.Exceptions;

public class TariffNotFound extends RuntimeException {
    public TariffNotFound(String msg){
        super(msg);
    }
}
