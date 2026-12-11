package com.abdoulatif.booking;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public class CarBookingArrayDataAccessService implements CarBookingDao {

    private static CarBooking[] carBookings = new CarBooking[5];

    @Override
    public CarBooking[] getBookings() {

        int count = 0;

        for (CarBooking booking : carBookings) {
            if (booking != null) {
                count++;
            }
        }

        CarBooking[] activeBookings = new CarBooking[count];
        int index = 0;
        for (CarBooking booking : carBookings) {
            if (booking != null) {
                activeBookings[index++] = booking;
            }
        }

        return activeBookings;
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

        for (int i = 0; i < carBookings.length; i++) {
            if (carBookings[i] == null) {
                carBookings[i] = booking;
                return;
            }
        }

        int oldLenght = carBookings.length;
        carBookings = Arrays.copyOf(carBookings,oldLenght * 2);
        carBookings[oldLenght] = booking;
    }

    @Override
    public boolean deleteBooking(UUID id) {
        for (int i = 0; i < carBookings.length; i++) {
            if (carBookings[i] != null && Objects.equals(id, carBookings[i].getId())) {
                carBookings[i].setStatus(BookingStatus.CANCELLED);
                return true;
            }
        }
        return false;
    }
}
