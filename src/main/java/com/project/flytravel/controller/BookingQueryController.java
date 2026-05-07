package com.project.flytravel.controller;

import com.project.flytravel.dto.BookingResponseDTO;
import com.project.flytravel.model.Booking;
import com.project.flytravel.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingQueryController {

    private final BookingService bookingService;

    public BookingQueryController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/flights/book/{id}")
    public ResponseEntity<BookingResponseDTO> getBooking(@PathVariable Long id) {
        Booking booking = bookingService.getBookingById(id);
        if (booking == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(new BookingResponseDTO(booking));
    }
}
