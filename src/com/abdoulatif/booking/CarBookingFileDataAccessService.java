package com.abdoulatif.booking;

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
    public CarBooking findBookingById(UUID id) {

        List<CarBooking> bookings = readFromFile();

        for (CarBooking booking : bookings) {
            if (booking != null && Objects.equals(id, booking.getId())) {
                return booking;
            }
        }

        return null;
    }

    @Override
    public void saveBooking(CarBooking booking) {

        List<CarBooking> bookings = new ArrayList<>(readFromFile());

        bookings.add(booking);

        writeToFile(bookings);
    }

    @Override
    public boolean deleteBooking(UUID id) {

        if (id == null) {
            throw new IllegalArgumentException("Cannot delete booking: " + id);
        }

        List<CarBooking> carBookings = readFromFile();

        for (int i = 0; i < carBookings.size(); i++) {
            if (carBookings.get(i) != null && Objects.equals(id, carBookings.get(i).getId())) {
                carBookings.get(i).setStatus(BookingStatus.CANCELLED);
                writeToFile(carBookings);
                return true;
            }
        }

        return false;

    }
}
