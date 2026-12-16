package com.abdoulatif.car;

import java.util.List;
import java.util.UUID;

public interface CarDao {

     Car findCarById(UUID id);

     List<Car> getCars();


}
