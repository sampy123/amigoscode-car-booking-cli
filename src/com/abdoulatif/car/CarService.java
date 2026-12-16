package com.abdoulatif.car;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CarService {

    private final CarDao carDao;

    public CarService(CarDao carDao) {
        this.carDao = carDao;
    }

    public List<Car> getAllCars() { return carDao.getCars(); }

    public Car getCarById(UUID id) { return carDao.findCarById(id); }

    public List<Car> getAllElectricCars() {

        List<Car> cars = getAllCars();

        List<Car> electricCars = new ArrayList<>();

        for (Car car : cars) {
            if (car.isElectric() == true) {
                electricCars.add(car);
            }
        }

        return electricCars;
    }


}
