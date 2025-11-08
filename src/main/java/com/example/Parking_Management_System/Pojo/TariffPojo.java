package com.example.Parking_Management_System.Pojo;

import jakarta.validation.constraints.NotNull;

public class TariffPojo {
    private Long id;
    private int duration;
    private int amount;

    public TariffPojo() {
    }

    public TariffPojo(Long id, int duration, int amount) {
        this.id = id;
        this.duration = duration;
        this.amount = amount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
