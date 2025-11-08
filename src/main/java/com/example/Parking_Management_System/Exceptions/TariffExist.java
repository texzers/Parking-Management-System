package com.example.Parking_Management_System.Exceptions;

public class TariffExist extends RuntimeException {
        public TariffExist(String tariffExist){
            super(tariffExist);
        }
}
