package com.abdoulatif.booking;

import java.util.UUID;

public interface CarBookingDao {

    public CarBooking[] getBookings();

    public CarBooking findBookingById(UUID id);

    public void saveBooking(CarBooking booking);

    public boolean deleteBooking(UUID id);
}
