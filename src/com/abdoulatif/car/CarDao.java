package com.abdoulatif.car;

import java.util.UUID;

public interface CarDao {

    public Car findCarById(UUID id);

    public Car[] getCars();


}
