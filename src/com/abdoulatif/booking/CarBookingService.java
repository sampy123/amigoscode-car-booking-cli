package com.abdoulatif.booking;

import com.abdoulatif.car.Car;
import com.abdoulatif.car.CarDao;
import com.abdoulatif.car.CarService;
import com.abdoulatif.user.User;
import com.abdoulatif.user.UserDao;
import com.abdoulatif.user.UserService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.UUID;

public class CarBookingService {


    private final UserService userService;
    private final CarService carService;
    private final CarBookingDao carBookingDao;

    public CarBookingService(UserService userService, CarService carService, CarBookingDao carBookingDao) {
        this.userService = userService;
        this.carService = carService;
        this.carBookingDao = carBookingDao;
    }

    public CarBooking bookCar(UUID userId, UUID carId, LocalDate startDate, LocalDate endDate) {

        User user = userService.getUserById(userId);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + userId);
        }

        Car car = carService.getCarById(carId);
        if (car == null) {
            throw new IllegalArgumentException("Car not found: " + carId);
        }

        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Start date and end date are needed.");
        }

        if (startDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Start date cannot be in the past.");
        }

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("End date must be after start date.");
        }

        if(startDate.isEqual(endDate)) {
            throw new IllegalArgumentException("Start date cannot be the same as end date.");
        }

        CarBooking[] bookings = carBookingDao.getBookings();
        for (CarBooking existingBooking : bookings) {
            if (existingBooking != null
                    && existingBooking.getStatus() == BookingStatus.ACTIVE
                    && existingBooking.getCar() != null
                    && carId.equals(existingBooking.getCar().getId())
            ) {
                throw new IllegalArgumentException("Reject: the car is not available");
            }
        }

        long numberOfDays = ChronoUnit.DAYS.between(startDate, endDate);
        BigDecimal totalPrice = car.getRentalPricePerday().multiply(BigDecimal.valueOf(numberOfDays));

        CarBooking newBooking = new CarBooking(
                user,
                car,
                startDate,
                endDate,
                totalPrice,
                BookingStatus.ACTIVE
        );
        carBookingDao.saveBooking(newBooking);
        return newBooking;
    }

    public boolean deleteBooking(UUID id) {

        return carBookingDao.deleteBooking(id);
    }

    private boolean isCarBooked(Car car, CarBooking[] bookings) {

        for (CarBooking booking : bookings) {
            if (booking != null && Objects.equals(car.getId(), booking.getCar().getId()) && booking.getStatus() == BookingStatus.ACTIVE) {
                return true;
            }
        }
        return false;
    }

    public CarBooking[] getAllBookings() {
        return carBookingDao.getBookings();
    }

    public Car[] getAvailableCars() {

        Car[] cars = carService.getAllCars();
        CarBooking[] bookings = getAllBookings();
        int numberOfCarBooked = 0;

        for (Car car : cars) {
            if (isCarBooked(car, bookings)) {
                numberOfCarBooked++;
            }
        }

        int count = cars.length - numberOfCarBooked;

        Car[] availableCars = new Car[count];
        int j = 0;

        for (Car car : cars) {
            if (!isCarBooked(car, bookings)) {
                availableCars[j++] = car;
            }
        }

        return availableCars;
    }

    public Car[] getAvailableElectricCars() {
        int count = 0;
        Car[] availableCars = getAvailableCars();
        for (Car car : availableCars) {
            if (car.isElectric()) {
                count++;
            }
        }

        if (count == 0) {
        return new Car[0];
        }

        Car[] availableElectricCars = new Car[count];
        int j = 0;

        for (Car car : availableCars) {
            if (car.isElectric()) {
                availableElectricCars[j++] = car;
            }
        }
        return availableElectricCars;
    }

    public CarBooking[] getUserCarBookings(User user) {

        CarBooking[] bookings = getAllBookings();

        int count = 0;

        for (CarBooking booking : bookings) {
            if (
                    booking != null
                    && Objects.equals(user.getId(), booking.getUser().getId())
                    && booking.getStatus() == BookingStatus.ACTIVE) {
                count++;
            }
        }

        if (count == 0) {
            return new CarBooking[0];
        }

        CarBooking[] userBookings = new CarBooking[count];
        int j = 0;

        for (CarBooking booking : bookings) {
            if (booking != null
                    && Objects.equals(user.getId(), booking.getUser().getId())
                    && booking.getStatus() == BookingStatus.ACTIVE) {
                userBookings[j++] = booking;
            }
        }
        return userBookings;
    }
}
