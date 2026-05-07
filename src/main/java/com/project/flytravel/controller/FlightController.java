package com.project.flytravel.controller;

import com.project.flytravel.dto.*;
import com.project.flytravel.model.Booking;
import com.project.flytravel.model.Flight;
import com.project.flytravel.service.BookingService;
import com.project.flytravel.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;
    private final BookingService bookingService;

    public FlightController(FlightService flightService,  BookingService bookingService) {
        this.flightService = flightService;
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public ResponseEntity<NewIdDTO> create(@Valid @RequestBody NewFlightRequestDTO newFlight) {
        try{
            Flight savedFlight = flightService.createFlight(newFlight);
            return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED)
                    .body(new NewIdDTO(savedFlight.getId().toString()));
        }catch(IllegalArgumentException e){
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlightById(@PathVariable Long id) {
        Flight flight = flightService.getFlightById(id);
        if (flight == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(flight);
    }

    @GetMapping("/search")
    public ResponseEntity<FlightSearchResponseDTO> search(
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) String airlineName,
            @RequestParam(required = false) String estDepartureTimeFrom,
            @RequestParam(required = false) String estDepartureTimeTo) {

        List<Flight> foundFlights = flightService.searchFlights(
                flightNumber, airlineName, estDepartureTimeFrom, estDepartureTimeTo);

        return ResponseEntity.ok(new FlightSearchResponseDTO(foundFlights));
    }

    @PostMapping("/create-many")
    public ResponseEntity<NewFlightManyResponseDTO> createMany(@RequestBody NewFlightManyRequestDTO requestDTO) {
        flightService.createManyFlights(requestDTO.getInputs());

        return ResponseEntity.status(org.springframework.http.HttpStatus.CREATED)
                .body(new NewFlightManyResponseDTO(requestDTO.getInputs().size()));
    }

    @PostMapping("/book")
    public ResponseEntity<NewIdDTO> book(@RequestBody FlightBookRequestDTO requestDTO) {
        try {
            String userEmail = SecurityContextHolder.getContext().getAuthentication().getName();

            Booking savedBooking = bookingService.bookFlight(requestDTO.getFlightId(), userEmail);

            return ResponseEntity.ok(new NewIdDTO(savedBooking.getId().toString()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
