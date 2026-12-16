package com.abdoulatif.booking;

import java.util.List;
import java.util.UUID;

public interface CarBookingDao {

    public List<CarBooking> getBookings();

    public CarBooking findBookingById(UUID id);

    public void saveBooking(CarBooking booking);

    public boolean deleteBooking(UUID id);
}
