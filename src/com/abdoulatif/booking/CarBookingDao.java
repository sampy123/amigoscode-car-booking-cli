package com.abdoulatif.booking;

import com.abdoulatif.car.Car;
import com.abdoulatif.car.CarDao;
import com.abdoulatif.user.User;
import com.abdoulatif.user.UserDao;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.util.UUID;

public class CarBookingDao {

    private static CarBooking[] carBookings = new CarBooking[5];

    public CarBooking[] getAllCarBookings() {
        if (carBookings == null) {
            return new CarBooking[0];
        }
        return carBookings;
    }

    public CarBooking findBookingById(UUID id) {
        for (CarBooking booking : carBookings) {
            if(booking != null && id.equals(booking.getId())) {
                return booking;
            }
        }
        return null;
    }

    public void saveBooking(CarBooking booking) {

        for (int i = 0; i < carBookings.length; i++) {
            if (carBookings[i] == null) {
                carBookings[i] = booking;
                return;
            }
        }

        throw new IllegalStateException("Bookings are full");
    }

    public void deleteBookingById(UUID id) {
        for (int i = 0; i < carBookings.length; i++) {
            if (carBookings[i] != null && carBookings[i].getId().equals(id)) {
                carBookings[i] = null;
            }
        }
    }
}
