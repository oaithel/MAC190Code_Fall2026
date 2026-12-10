package com.mac190.finalreview;

import java.util.Objects;

abstract class Vehicle {
    private String make;
    private String model;

    public Vehicle(){
        make = "N/A";
        model = "N/A";
    }
    public Vehicle(String mk, String md){
        make = mk;
        model = md;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                '}';
    }

    public boolean equals(Vehicle other) {
        return Objects.equals(make, other.make) && Objects.equals(model, other.model);
    }

    abstract double getRange();

}
