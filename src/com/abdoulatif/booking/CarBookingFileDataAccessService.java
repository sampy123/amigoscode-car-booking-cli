package com.abdoulatif.booking;

import com.abdoulatif.car.Car;

import java.io.*;
import java.util.*;

public class CarBookingFileDataAccessService implements CarBookingDao {

    private final String filePath;

    public CarBookingFileDataAccessService(String filePath) {
        this.filePath = filePath;
    }

    private List<CarBooking> readFromFile() {
        File file = new File(filePath);
        if (!file.exists() || file.length() == 0) {
            return Collections.emptyList();
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (List<CarBooking>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Failed to read bookings from file: " + filePath, e);
        }
    }

    private void writeToFile(List<CarBooking> bookings) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filePath))) {
            out.writeObject(bookings);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write bookings to file: " + filePath, e);
        }
    }

    @Override
    public List<CarBooking> getBookings() {
        return readFromFile();
    }

    @Override
    public void saveBooking(CarBooking booking) {

        List<CarBooking> bookings = new ArrayList<>(readFromFile());

        bookings.add(booking);

        writeToFile(bookings);
    }

    @Override
    public boolean deleteBooking(UUID id) {

        List<CarBooking> carBookings = new ArrayList<>(readFromFile());

        if (id == null) {
            throw new IllegalArgumentException("Booking id cannot be null.");
        }

        Optional<CarBooking> optionalCarBooking = carBookings.stream()
                .filter(booking -> booking != null
                        && booking.getId() != null
                        && Objects.equals(id, booking.getId()))
                .findFirst();

        if (optionalCarBooking.isPresent()) {
            optionalCarBooking.get().setStatus(BookingStatus.CANCELLED);
            writeToFile(carBookings);
            return true;
        }

        return false;

    }
}
