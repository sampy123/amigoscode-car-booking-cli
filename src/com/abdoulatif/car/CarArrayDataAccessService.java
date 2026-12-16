package com.abdoulatif.car;

import java.math.BigDecimal;
import java.util.ArrayList;

import java.util.List;
import java.util.UUID;

public class CarArrayDataAccessService implements CarDao {

    private static final List<Car> cars = new ArrayList<>();

    static
    {
        cars.add(
                new Car(
                        UUID.fromString("e4a5b82a-b914-46bb-b70f-3813c1ac286d"),
                        "1234",
                        BigDecimal.valueOf(125),
                        Brand.TESLA,
                        true)
        );
        cars.add(
                new Car(
                        UUID.fromString("212e9a6b-103d-4809-a589-4a87767ec5f3"),
                        "4321",
                        BigDecimal.valueOf(50),
                        Brand.TOYOTA,
                        false)
        );
        cars.add(
                new Car(
                        UUID.fromString("f73fe6cd-2910-43e2-ba96-47eba4fec5a8"),
                        "1324",
                        BigDecimal.valueOf(95.99),
                        Brand.MERCEDES,
                        false)
        );
        cars.add(
                new Car (
                        UUID.fromString("36a6430b-6246-41a9-aacf-2826d76464b2"),
                        "4231",
                        BigDecimal.valueOf(85.55),
                        Brand.AUDI,
                        false)
        );
    }


    @Override
    public Car findCarById(UUID id) {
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

    @Override
    public List<Car> getCars() {
        return new ArrayList<>(cars);
    }
}
