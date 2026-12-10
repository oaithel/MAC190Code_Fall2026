package com.mac190.finalreview;

public class ElectricScooter extends Vehicle implements Addable{
    private double batteryCapacity, efficency;

    public ElectricScooter(){
        super();
        batteryCapacity = 0;
        efficency = 0;
    }
    public ElectricScooter(String mk, String md){
        super(mk, md);
        batteryCapacity = 0;
        efficency = 0;
    }
    public ElectricScooter(String mk, String md, double bc, double ef) throws BatteryException{
        super(mk, md);
        if(bc <= 0) {
            throw new BatteryException("Battery capacity cannot be negative");
        }
        batteryCapacity = bc;
        efficency = ef;
    }
    public ElectricScooter(ElectricScooter e){
        super(e.getMake(), e.getModel());
        batteryCapacity = e.batteryCapacity;
        efficency = e.efficency;
    }

    public double getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(double batteryCapacity)throws BatteryException {
        if(batteryCapacity <= 0){
            throw new BatteryException("Cannot be negative");
        }
        this.batteryCapacity = batteryCapacity;
    }

    public double getEfficency() {
        return efficency;
    }

    public void setEfficency(double efficency) {
        this.efficency = efficency;
    }

    @Override
    public String toString() {
        return "ElectricScooter{" +
                "batteryCapacity=" + batteryCapacity +
                ", efficency=" + efficency +
                "} " + super.toString();
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ElectricScooter that)) return false;
        if(!super.equals(that)) return false;

        return Double.compare(batteryCapacity, that.batteryCapacity) == 0 && Double.compare(efficency, that.efficency) == 0;
    }

    @Override
    public Addable add(Addable a) {
        if(! (a instanceof ElectricScooter)){
            throw new IllegalArgumentException("Input is not an ElectrcScooter");
        }
        ElectricScooter other = (ElectricScooter) a;
        String newMake = getMake();
        String newModel = this.getModel();
        double batCap = this.batteryCapacity+ other.batteryCapacity;
        double ef = (this.efficency + other.efficency)/2.0;
        if(!this.getModel().equals(other.getModel())){
            newModel = "Mix";
        }
        if(!this.getMake().equals(other.getMake())){
            newMake = "Mix";
        }
        ElectricScooter E = null;
        try {
            E = new ElectricScooter(newMake, newModel, batCap, ef);
        } catch (BatteryException e) {
            System.out.println("This should not happen: Exception");
        }
        return E;
    }

    @Override
    double getRange() {
        return batteryCapacity*efficency;
    }
}
