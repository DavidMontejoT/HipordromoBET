package com.hipodromo.model;

public class Bet {

    private Long horseId;
    private double amount;

    public Bet() {}

    public Bet(Long horseId, double amount) {
        this.horseId = horseId;
        this.amount = amount;
    }

    public Long getHorseId() { return horseId; }
    public void setHorseId(Long horseId) { this.horseId = horseId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}
