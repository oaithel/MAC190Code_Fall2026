package com.mac190.reviewfinal2;

import java.util.Objects;

abstract class Transport {
    private String brand, model;
    public Transport(){
        brand = model = "N/A";
    }
    public Transport(String b, String m){
        brand = b;
        model = m;
    }
    public Transport(Transport t){
        brand = t.brand;
        model = t.model;
    }
    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public String getModel() {
        return model;
    }
    public void setModel(String model) {
        this.model = model;
    }
    @Override
    public String toString() {
        return "Transport- Brand: <" + brand + ">, Model: <" + model + ">";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Transport transport)) return false;

        return Objects.equals(brand, transport.brand) && Objects.equals(model, transport.model);
    }
    abstract double computeRange();
}
