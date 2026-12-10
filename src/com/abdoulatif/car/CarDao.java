package com.abdoulatif.car;

import java.math.BigDecimal;
import java.util.UUID;

public interface CarDao {

    public Car getCarById(UUID id);

    public Car[] getAllCars();


}
