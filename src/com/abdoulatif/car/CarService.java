package com.abdoulatif.car;

import java.util.UUID;

public class CarService {

    private final CarDao carDao;

    public CarService(CarDao carDao) {
        this.carDao = carDao;
    }

    public Car[] getAllCars() {
        return carDao.getAllCars();
    }
    public Car getCarById(UUID id) { return carDao.getCarById(id);}

    public Car[] getAllElectricCars() {
        Car [] cars = getAllCars();
        int count = 0;

        for (int i = 0; i < cars.length; i++) {
            if (cars[i].isElectric() == true) {
                count++;
            }
        }

        if (count == 0) {
            return null;
        }

        Car[] electricCars = new Car[count];
        int j = 0;
        for (int i = 0; i < cars.length; i++) {
            if (cars[i].isElectric() == true) {
                electricCars[j++] = cars[i];
            }
        }
        return electricCars;
    }


}
