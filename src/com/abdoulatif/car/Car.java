package com.abdoulatif.car;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class Car implements Serializable {

    private static final long serialVersionUID = 1L;

    private UUID id;
    private String RegNumber;
    private BigDecimal rentalPricePerday;
    private Brand brand;
    private boolean isElectric;

    public Car(UUID id, String regNumber, BigDecimal rentalPricePerday, Brand brand, boolean isElectric) {
        this.id = id;
        RegNumber = regNumber;
        this.rentalPricePerday = rentalPricePerday;
        this.brand = brand;
        this.isElectric = isElectric;
    }

    public Car() {}


    public UUID getId() {
        return id;
    }

    public String getRegNumber() {
        return RegNumber;
    }

    public BigDecimal getRentalPricePerday() {
        return rentalPricePerday;
    }

    public Brand getBrand() {
        return brand;
    }

    public boolean isElectric() {
        return isElectric;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setRegNumber(String regNumber) {
        RegNumber = regNumber;
    }

    public void setRentalPricePerday(BigDecimal rentalPricePerday) {
        this.rentalPricePerday = rentalPricePerday;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }

    public void setElectric(boolean electric) {
        isElectric = electric;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return
                id.equals(car.id)
                && isElectric == car.isElectric
                && Objects.equals(RegNumber, car.RegNumber)
                && Objects.equals(rentalPricePerday, car.rentalPricePerday)
                && brand == car.brand;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, RegNumber, rentalPricePerday, brand, isElectric);
    }

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", RegNumber='" + RegNumber + '\'' +
                ", rentalPricePerday=" + rentalPricePerday +
                ", brand=" + brand +
                ", isElectric=" + isElectric +
                '}';
    }
}
