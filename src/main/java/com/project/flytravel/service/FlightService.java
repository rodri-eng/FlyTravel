package com.project.flytravel.service;

import com.project.flytravel.dto.NewFlightRequestDTO;
import com.project.flytravel.model.Flight;
import com.project.flytravel.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import org.springframework.scheduling.annotation.Async;
@Service
public class FlightService {

    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public Flight createFlight(NewFlightRequestDTO dto) {
        if (flightRepository.existsByFlightNumber(dto.getFlightNumber())) {
            throw new IllegalArgumentException("El numero de vuelo ya existe");
        }

        if (!dto.getEstDepartureTime().isBefore(dto.getEstArrivalTime())) {
            throw new IllegalArgumentException("La hora de salida debe ser anterior a la hora de llegada.");
        }

        Flight flight = new Flight();
        flight.setAirlineName(dto.getAirlineName());
        flight.setFlightNumber(dto.getFlightNumber());
        flight.setEstDepartureTime(dto.getEstDepartureTime());
        flight.setEstArrivalTime(dto.getEstArrivalTime());
        flight.setAvailableSeats(dto.getAvailableSeats());

        return flightRepository.save(flight);
    }

    public Flight getFlightById(Long id) {
        return flightRepository.findById(id).orElse(null);
    }

    public List<Flight> searchFlights(String flightNumber, String airlineName, String fromDateStr, String toDateStr) {
        String fNumber = (flightNumber != null && !flightNumber.isBlank()) ? flightNumber : null;
        String aName = (airlineName != null && !airlineName.isBlank()) ? airlineName : null;

        ZonedDateTime fromDate = null;
        ZonedDateTime toDate = null;

        if (fromDateStr != null && !fromDateStr.isBlank()) {
            fromDate = ZonedDateTime.parse(fromDateStr);
        }
        if (toDateStr != null && !toDateStr.isBlank()) {
            toDate = ZonedDateTime.parse(toDateStr);
        }

        return flightRepository.searchFlights(fNumber, aName, fromDate, toDate);
    }

    @Async
    public CompletableFuture<Integer> createManyFlights(List<NewFlightRequestDTO> flightDTOs) {
        List<Flight> flightsToSave = new ArrayList<>();

        for (NewFlightRequestDTO dto : flightDTOs) {
            if (!flightRepository.existsByFlightNumber(dto.getFlightNumber())) {
                Flight flight = new Flight();
                flight.setAirlineName(dto.getAirlineName());
                flight.setFlightNumber(dto.getFlightNumber());
                flight.setEstDepartureTime(dto.getEstDepartureTime());
                flight.setEstArrivalTime(dto.getEstArrivalTime());
                flight.setAvailableSeats(dto.getAvailableSeats());
                flightsToSave.add(flight);
            }
        }

        flightRepository.saveAll(flightsToSave);
        return CompletableFuture.completedFuture(flightsToSave.size());
    }
}
