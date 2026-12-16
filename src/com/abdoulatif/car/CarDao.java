package com.abdoulatif.car;

import java.util.List;
import java.util.UUID;

public interface CarDao {

    public Car findCarById(UUID id);

    public List<Car> getCars();


}
