package com.abdoulatif.booking;

import java.io.*;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

public class CarBookingFileDataAccessService implements CarBookingDao {

    private final String filePath;

    public CarBookingFileDataAccessService(String filePath) {
        this.filePath = filePath;
    }

    private CarBooking[] readFromFile() {
        File file = new File(filePath);
        if (!file.exists() || file.length() == 0) {
            return new CarBooking[0];
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (CarBooking[]) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Failed to read bookings from file: " + filePath, e);
        }
    }

    private void writeToFile(CarBooking[] bookings) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(bookings);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write bookings to file: " + filePath, e);
        }
    }

    @Override
    public CarBooking[] getAllCarBookings() {
        return readFromFile();
    }

    @Override
    public CarBooking findBookingById(UUID id) {

        CarBooking [] bookings = readFromFile();

        for (CarBooking booking : bookings) {
            if (booking != null && Objects.equals(id, booking.getId())) {
                return booking;
            }
        }

        return null;
    }

    @Override
    public void saveBooking(CarBooking booking) {

        CarBooking[] bookings = readFromFile();

        CarBooking[] updatedBookings = Arrays.copyOf(bookings, bookings.length + 1);

        updatedBookings[bookings.length] = booking;

        writeToFile(updatedBookings);
    }

    @Override
    public void deleteBookingById(UUID id) {

        if (id == null) {
            System.out.println("Cannot delete booking: " + id);
            return;
        }

        CarBooking[] bookings = readFromFile();

        int count = 0;

        for (CarBooking booking : bookings) {
            if (booking != null && !Objects.equals(id, booking.getId())) {
                count++;
            }
        }

        CarBooking[] remainingBooking = new CarBooking[count];

        int index = 0;

        for (CarBooking booking : bookings) {
            if (booking != null && !Objects.equals(id, booking.getId())) {
                remainingBooking[index++] = booking;
            }
        }

        writeToFile(remainingBooking);
    }
}
