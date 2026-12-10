package com.mac190.reviewfinal2;

public class Car extends Transport implements Combinable{
    private double tankSize, milesPerGallon;

    public Car(){
        super();
        tankSize = 0;
        milesPerGallon = 0;
    }
    public Car(String b, String m){
        super(b, m);
        tankSize = 0;
        milesPerGallon = 0;
    }
    public Car(String b, String m, double t, double ml){
        super(b, m);
        tankSize = t;
        milesPerGallon = ml;
    }
    public Car(Car c){
        super(c.getBrand(), c.getModel());
        tankSize = c.tankSize;
        milesPerGallon = c.milesPerGallon;
    }
    public double getTankSize() {
        return tankSize;
    }
    public void setTankSize(double tankSize) {
        this.tankSize = tankSize;
    }
    public double getMilesPerGallon() {
        return milesPerGallon;
    }
    public void setMilesPerGallon(double milesPerGallon) {
        this.milesPerGallon = milesPerGallon;
    }
    @Override
    public Combinable combine(Combinable a) {
        if (!(a instanceof Car c)){
            throw new IllegalArgumentException("Input is not a car!");
        }
        double tank = this.tankSize + c.tankSize;
        double mpg = (this.milesPerGallon + c.milesPerGallon)/2.0;
        if(!this.getBrand().equals(c.getBrand()) || !this.getModel().equals(c.getModel())){
            return new Car("Hybrid", "Hybrid", tank, mpg);
        }
        return new Car(this.getBrand(), this.getModel(), tank, mpg);
    }
    @Override
    double computeRange() {
        return tankSize * milesPerGallon;
    }

    @Override
    public String toString() {
        return "Car{" +
                "tankSize=" + tankSize +
                ", milesPerGallon=" + milesPerGallon +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car car)) return false;
        if (!super.equals(o)) return false;

        return Double.compare(tankSize, car.tankSize) == 0 && Double.compare(milesPerGallon, car.milesPerGallon) == 0;
    }

}
