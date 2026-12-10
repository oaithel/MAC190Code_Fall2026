package com.mac190.reviewfinal2;

public class Ebike extends Transport implements Combinable {
    private double battery, efficiency;

    public Ebike(){
        super();
        battery = 1.0;
        efficiency = 0;
    }
    public Ebike(String b, String m){
        super(b, m);
        battery = 1.0;
        efficiency = 0;
    }
    public Ebike(String b, String m, double bt, double ef) throws PowerException{
        super(b, m);
        this.setBattery(bt);
        efficiency = ef;
    }
    public double getBattery() {
        return battery;
    }

    public void setBattery(double battery) throws PowerException{
        if(battery <= 0){
            throw new PowerException("Batery is <= 0");
        }
        this.battery = battery;
    }

    public double getEfficiency() {
        return efficiency;
    }

    public void setEfficiency(double efficiency) {
        this.efficiency = efficiency;
    }

    @Override
    public String toString() {
        return "Ebike{" +
                "battery=" + battery +
                ", efficiency=" + efficiency +
                "} " + super.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Ebike ebike)) return false;
        if (!super.equals(o)) return false;

        return Double.compare(battery, ebike.battery) == 0 && Double.compare(efficiency, ebike.efficiency) == 0;
    }

    @Override
    public Combinable combine(Combinable a) {
        if(!(a instanceof Ebike e)){
            throw new IllegalArgumentException("input is not an Ebike!!");
        }
        try {
            return new Ebike("Fusion", "Fusion", (this.battery + e.battery), (this.efficiency + e.efficiency) / 2.0);
        } catch (PowerException ex) {
            System.out.println("Caught a power Eception: " + ex.getMessage());
        }
        return null;
    }

    @Override
    double computeRange() {
        return battery * efficiency;
    }
}
