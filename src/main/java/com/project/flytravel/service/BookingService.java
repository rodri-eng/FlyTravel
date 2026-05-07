package com.project.flytravel.service;

import com.project.flytravel.model.Booking;
import com.project.flytravel.model.Flight;
import com.project.flytravel.model.User;
import com.project.flytravel.repository.BookingRepository;
import com.project.flytravel.repository.FlightRepository;
import com.project.flytravel.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final FlightRepository flightRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository, FlightRepository flightRepository, UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.flightRepository = flightRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Booking bookFlight(Long flightId, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        Flight newFlight = flightRepository.findById(flightId)
                .orElseThrow(() -> new IllegalArgumentException("Vuelo no encontrado"));

        if (newFlight.getEstDepartureTime().isBefore(ZonedDateTime.now(ZoneId.of("UTC")))) {
            throw new IllegalArgumentException("No se pueden reservar vuelos pasados o en transito.");
        }

        if (newFlight.getAvailableSeats() <= 0) {
            throw new IllegalArgumentException("El vuelo ya no tiene asientos");
        }

        List<Booking> userBookings = bookingRepository.findByUserId(user.getId());
        for (Booking existingBooking : userBookings) {
            Flight existingFlight = existingBooking.getFlight();

            boolean overlaps = newFlight.getEstDepartureTime().isBefore(existingFlight.getEstArrivalTime()) &&
                    newFlight.getEstArrivalTime().isAfter(existingFlight.getEstDepartureTime());

            if (overlaps) {
                throw new IllegalArgumentException("El vuelo coincide con una reserva existente.");
            }
        }

        newFlight.setAvailableSeats(newFlight.getAvailableSeats() - 1);
        flightRepository.save(newFlight);

        Booking booking = new Booking(user, newFlight, LocalDateTime.now());
        Booking savedBooking = bookingRepository.save(booking);

        generateEmailConfirmation(savedBooking);

        return savedBooking;
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    private void generateEmailConfirmation(Booking booking) {
        User user = booking.getUser();
        Flight flight = booking.getFlight();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");

        String content = String.format(
                "Hello %s %s,\n\n" +
                        "Your booking was successful!\n\n" +
                        "The booking is for flight %s with departure date of %s and arrival date of %s.\n\n" +
                        "The booking was registered at %s.\n\n" +
                        "Bon Voyage!\n" +
                        "Fly Away Travel",
                user.getFirstName(), user.getLastName(),
                flight.getFlightNumber(),
                flight.getEstDepartureTime().format(formatter),
                flight.getEstArrivalTime().format(formatter),
                booking.getBookingDate().format(formatter)
        );

        String fileName = "flight_booking_email_" + booking.getId() + ".txt";
        try {
            Path path = Paths.get(fileName);
            Files.writeString(path, content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}