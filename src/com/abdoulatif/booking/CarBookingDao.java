package com.abdoulatif.booking;

import java.util.List;
import java.util.UUID;

public interface CarBookingDao {

     List<CarBooking> getBookings();

     void saveBooking(CarBooking booking);

     boolean deleteBooking(UUID id);
}
