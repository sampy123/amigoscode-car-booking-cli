package com.abdoulatif;


import com.abdoulatif.booking.*;
import com.abdoulatif.car.Car;
import com.abdoulatif.car.CarArrayDataAccessService;
import com.abdoulatif.car.CarDao;
import com.abdoulatif.car.CarService;
import com.abdoulatif.user.User;
import com.abdoulatif.user.UserArrayDataAccessService;
import com.abdoulatif.user.UserDao;
import com.abdoulatif.user.UserService;

import java.time.LocalDate;
import java.util.*;


public class Main {

    public static void main() {
        Scanner scanner = new Scanner(System.in);

        CarBookingDao carBookingDao = new CarBookingFileDataAccessService("bookings.dat");

        CarDao carDao = new CarArrayDataAccessService();
        CarService carService = new CarService(carDao);

        UserDao userDao = new UserArrayDataAccessService();
        UserService userService = new UserService(userDao);

        CarBookingService carBookingService = new CarBookingService(userService,carService,carBookingDao);

        boolean programIsrunning = true;
        while (programIsrunning) {


            System.out.println("\n===\tCar Booking CLI\t===\n");
            System.out.println(
                    """
                            1 - Book car
                            2 - Delete booking
                            3 - View all user booked cars
                            4 - View all bookings
                            5 - View available cars
                            6 - View available Electric cars
                            7 - View all users
                            8 - Exit""");

            System.out.print("What do you want: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number between 1 and 8.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    List<User> users = userService.getAllUsers();
                    for (User value : users) {
                        System.out.println(value.getName());
                    }

                    User user = null;
                    while (user == null) {
                        System.out.print("Which user is booking?: ");
                        String userName = scanner.nextLine().trim();

                        for (User value : users) {
                            if (value.getName().equalsIgnoreCase(userName)) {
                                user = value;
                                break;
                            }
                        }

                        if (user == null) {
                            System.out.println("User not found.");
                        }
                    }

                    List<Car> availableCars = carBookingService.getAvailableCars();

                    if (availableCars.isEmpty()) {
                        System.out.println("No cars available at the moment.");
                        break;
                    }

                    for (Car value : availableCars) {
                        System.out.println(value.getBrand() + "\t" + value.getRegNumber());
                    }

                    Car car = null;
                    while (car == null) {
                        System.out.print("Which car reg number is " + user.getName() + " booking?: ");
                        String regNum = scanner.nextLine().trim();

                        for (Car value : availableCars) {
                            if (Objects.equals(value.getRegNumber(), regNum)) {
                                car = value;
                                break;
                            }
                        }

                        if (car == null) {
                            System.out.println("Car not found or not available.");
                        }
                    }

                    try {
                        System.out.print("Enter the start date (format: YYYY-MM-DD): ");
                        LocalDate startDate = LocalDate.parse(scanner.nextLine().trim());

                        System.out.print("Enter the end date (format: YYYY-MM-DD): ");
                        LocalDate endDate = LocalDate.parse(scanner.nextLine().trim());

                        CarBooking booking = carBookingService.bookCar(
                                user.getId(),
                                car.getId(),
                                startDate,
                                endDate
                        );
                        System.out.println("Booking confirmed: " + booking);
                    } catch (Exception e) {
                        System.out.println("Could not book car: " + e.getMessage());
                    }
                }
                case 2 -> {
                    List<CarBooking> bookings = carBookingService.getAllBookings();

                    boolean hasBookings = false;

                    for (CarBooking b : bookings) {
                        if (b != null) {
                            System.out.println(b);
                            hasBookings = true;
                        }
                    }

                    if (!hasBookings) {
                        System.out.println("There are no bookings to delete.");
                        break;
                    }

                    System.out.print("Enter the booking ID to delete: ");

                    try {
                        UUID bookingId = UUID.fromString(scanner.nextLine().trim());
                        carBookingService.deleteBooking(bookingId);
                        System.out.println("Booking deleted successfully.");
                    } catch (Exception e) {
                        System.out.println("error deleting: " + e.getMessage());
                    }
                }
                case 3 -> {
                    List<User> users = userService.getAllUsers();
                    for (User value : users) {
                        System.out.println(value.getName());
                    }

                    System.out.print("Select the user: ");
                    String input = scanner.nextLine().trim();

                    User user = null;
                    for (User value : users) {
                        if (value.getName().equalsIgnoreCase(input)) {
                            user = value;
                            break;
                        }
                    }

                    if (user == null) {
                        System.out.println("User not found.");
                        break;
                    }

                    List<CarBooking> userBookings = carBookingService.getUserCarBookings(user);

                    if (userBookings.isEmpty()) {
                        System.out.println(user.getName() + " has no booked cars.");
                    } else {
                        for (CarBooking booking : userBookings){
                            System.out.println(booking.getCar());
                        }
                    }
                }
                case 4 -> {

                    List<CarBooking> bookings = carBookingService.getAllBookings();
                    boolean hasBookings = false;

                    for (CarBooking booking : bookings) {
                        if (booking != null) {
                            System.out.println(booking);
                            hasBookings = true;
                        }
                    }

                    if (!hasBookings) {
                        System.out.println("There are no bookings at the moment.");
                    }
                }
                case 5 -> {
                    List<Car> availableCars;

                    availableCars = carBookingService.getAvailableCars();

                    if (availableCars.isEmpty()) {
                        System.out.println("There are no available cars.");
                    } else {
                        System.out.println(availableCars);
                    }

                }

                case 6 -> {

                    List<Car> availableElectricCars;

                    availableElectricCars = carBookingService.getAvailableElectricCars();

                    if (availableElectricCars.isEmpty()) {
                        System.out.println("There are no available Electric cars at the moment.");
                    } else {
                        System.out.println(availableElectricCars);
                    }
                }

                case 7 -> System.out.println(userService.getAllUsers());

                case 8 -> programIsrunning = false;

                default -> System.out.println("choose between 1 and 8");
            }
        }
    }
}