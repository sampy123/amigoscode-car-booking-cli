package com.abdoulatif.booking;

import java.util.*;

public class CarBookingArrayDataAccessService implements CarBookingDao {

    private static final List<CarBooking> carBookings = new ArrayList<>();

    @Override
    public List<CarBooking> getBookings() { return List.copyOf(carBookings); }

    @Override
    public void saveBooking(CarBooking booking) {

        if( booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }

        carBookings.add(booking);
    }

    @Override
    public boolean deleteBooking(UUID id) {

        if (id == null) {
            throw new IllegalArgumentException("Booking id cannot be null.");
        }

        for (CarBooking booking : carBookings) {
            if (booking.getId() != null && Objects.equals(id, booking.getId())) {
                booking.setStatus(BookingStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }
}
