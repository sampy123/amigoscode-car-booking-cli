package com.abdoulatif.car;

import java.util.List;
import java.util.UUID;

public class CarService {

    private final CarDao carDao;

    public CarService(CarDao carDao) {
        this.carDao = carDao;
    }

    public List<Car> getAllCars() { return carDao.getCars(); }

    public Car getCarById(UUID id) { return carDao.findCarById(id); }

}
