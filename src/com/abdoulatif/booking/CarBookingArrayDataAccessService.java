package com.abdoulatif.booking;

import java.util.*;

public class CarBookingArrayDataAccessService implements CarBookingDao {

    private static List<CarBooking> carBookings = new ArrayList<>();

    @Override
    public List<CarBooking> getBookings() {

        List<CarBooking> copyOfCarBookings = new ArrayList<>(carBookings);

        return copyOfCarBookings;
    }

    @Override
    public CarBooking findBookingById(UUID id) {
        for (CarBooking booking : carBookings) {
            if(booking != null && id.equals(booking.getId())) {
                return booking;
            }
        }
        return null;
    }

    @Override
    public void saveBooking(CarBooking booking) {

        if( booking == null) {
            throw new IllegalArgumentException("Booking cannot be null");
        }

        carBookings.add(booking);
    }

    @Override
    public boolean deleteBooking(UUID id) {

        for (CarBooking booking : carBookings) {
            if (booking.getId() != null && Objects.equals(id, booking.getId())) {
                booking.setStatus(BookingStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }
}
