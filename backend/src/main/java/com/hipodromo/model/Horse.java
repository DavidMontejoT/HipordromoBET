package com.hipodromo.model;

public class Horse {

    private Long id;
    private String name;
    private String color;
    private double odds;

    public Horse() {}

    public Horse(Long id, String name, String color, double odds) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.odds = odds;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getOdds() { return odds; }
    public void setOdds(double odds) { this.odds = odds; }
}
