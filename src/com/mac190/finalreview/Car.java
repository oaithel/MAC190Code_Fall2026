package com.mac190.finalreview;

import java.util.Objects;

public class Car extends Vehicle implements Addable{
    private double fuelTankCapacity, mpg;
    public Car(){
        super();
        fuelTankCapacity = 0;
        mpg = 0;
    }
    public Car(String mk, String md){
        super(mk, md);
        fuelTankCapacity = 0;
        mpg = 0;
    }
    public Car(String mk, String md, double f, double mp){
        super(mk, md);
        fuelTankCapacity = f;
        this.mpg = mp;
    }
    //Copy constructor
    public Car(Car c){
        super(c.getMake(), c.getModel());
        fuelTankCapacity = c.fuelTankCapacity;
        mpg = c.mpg;
    }

    public double getFuelTankCapacity() {
        return fuelTankCapacity;
    }

    public void setFuelTankCapacity(double fuelTankCapacity) {
        this.fuelTankCapacity = fuelTankCapacity;
    }

    public double getMpg() {
        return mpg;
    }

    public void setMpg(double mpg) {
        this.mpg = mpg;
    }

    @Override
    public Addable add(Addable a) {
        if(! (a instanceof Car)){
            throw new IllegalArgumentException("This is a not a car");
        }
        //make a Car out of a
        Car other = (Car) a;
        String newMake = getMake();
        String newModel = this.getModel();
        double fuelCap = this.fuelTankCapacity + other.fuelTankCapacity;
        double milesPG = (this.mpg + other.mpg)/2.0;
        if(!this.getModel().equals(other.getModel())){
            newModel = "Hybrid";
        }
        if(!this.getMake().equals(other.getMake())){
            newMake = "Hybrid";
        }
        return new Car(newMake, newModel, fuelCap, milesPG);
    }

    @Override
    double getRange() {
        return  fuelTankCapacity * mpg;
    }

    @Override
    public String toString() {
        return "Car{" +
                "fuelTankCapacity=" + fuelTankCapacity +
                ", mpg=" + mpg +
                "} " + super.toString();
    }
    public final boolean equals(Car other) {
        if(!super.equals(other)) return false;

        return Double.compare(fuelTankCapacity, other.fuelTankCapacity) == 0 && Double.compare(mpg, other.mpg) == 0;
    }
    @Override
    public final boolean equals(Object other) {
        if(! (other instanceof Car)) return false;
        Car car = (Car) other;
        if(!super.equals(car)) return false;

        return Double.compare(fuelTankCapacity, car.fuelTankCapacity) == 0 && Double.compare(mpg, car.mpg) == 0;
    }


}
