package com.example.Parking_Management_System.Controller;

import com.example.Parking_Management_System.Exceptions.TariffExist;
import com.example.Parking_Management_System.Exceptions.TariffNotFound;
import com.example.Parking_Management_System.Exceptions.VehicleInParking;
import com.example.Parking_Management_System.Exceptions.VehicleNotFound;
import com.example.Parking_Management_System.Pojo.Error;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionController {

    @ExceptionHandler(TariffExist.class)
    public ResponseEntity tariffAlreadyExist(TariffExist tx){
        Error error = new Error(tx.getMessage(), 400, System.currentTimeMillis());
        return ResponseEntity.status(400).body(error);
    }

    @ExceptionHandler(TariffNotFound.class)
    public ResponseEntity tariffDoesNotFound(TariffNotFound tn) {
        Error error = new Error(tn.getMessage(), 400, System.currentTimeMillis());
        return ResponseEntity.status(400).body(error);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity handleValidationError(ConstraintViolationException ma){
        return ResponseEntity.status(400).body(ma.getConstraintViolations().
                iterator().next().getMessage());
    }

    @ExceptionHandler(VehicleNotFound.class)
    public ResponseEntity handleVehicleNotFound(VehicleNotFound vf){
        Error error = new Error(vf.getMessage(), 404, System.currentTimeMillis());
        return ResponseEntity.status(404).body(error);
    }

    @ExceptionHandler(VehicleInParking.class)
    public ResponseEntity handleVehicleIn(VehicleInParking vp){
        Error error = new Error(vp.getMessage(),400,System.currentTimeMillis());
        return ResponseEntity.status(400).body(error);
    }

}
