package com.abdoulatif.booking;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public interface CarBookingDao {

    public CarBooking[] getAllCarBookings();

    public CarBooking findBookingById(UUID id);

    public void saveBooking(CarBooking booking);

    public void deleteBookingById(UUID id);
}
