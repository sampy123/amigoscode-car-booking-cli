package com.abdoulatif.car;

import java.math.BigDecimal;
import java.util.UUID;

public class CarDao {

    private static Car[] cars;
    static
    {
        cars = new Car[] {
                new Car(
                  UUID.fromString("e4a5b82a-b914-46bb-b70f-3813c1ac286d"),
                  "1234",
                  BigDecimal.valueOf(125),
                  Brand.TESLA,
                  true),
                new Car(
                        UUID.fromString("212e9a6b-103d-4809-a589-4a87767ec5f3"),
                        "4321",
                        BigDecimal.valueOf(50),
                        Brand.TOYOTA,
                        false),
                new Car(
                        UUID.fromString("f73fe6cd-2910-43e2-ba96-47eba4fec5a8"),
                        "1324",
                        BigDecimal.valueOf(95.99),
                        Brand.MERCEDES,
                        false),
                new Car (
                        UUID.fromString("36a6430b-6246-41a9-aacf-2826d76464b2"),
                        "4231",
                        BigDecimal.valueOf(85.55),
                        Brand.AUDI,
                        false)
        };
    }

    public Car getCarById(UUID id) {

        if (id == null) {
            return null;
        }

        for (Car car : cars) {
            if (car != null && id.equals(car.getId())) {
                return car;
            }
        }
        return null;
    }

    public Car[] getAllCars() {
        return cars;
    }

    public Car getCarByRegNum(String regNum) {
        if (regNum == null) {
            return null;
        }

        for (Car car : cars) {
            if (car != null && regNum.equals(car.getRegNumber())) {
                return car;
            }
        }

        return null;
    }

}
