package com.project.flytravel.dto;

import com.project.flytravel.model.Booking;

import java.time.format.DateTimeFormatter;

public class BookingResponseDTO {
    private Long id;
    private String bookingDate;
    private Long flightId;
    private String flightNumber;
    private Long customerId;
    private String customerFirstName;
    private String customerLastName;
    private String estDepartureTime;
    private String estArrivalTime;

    public BookingResponseDTO() {}

    public BookingResponseDTO(Booking booking) {
        this.id = booking.getId();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss'Z'");
        this.bookingDate = booking.getBookingDate().format(formatter);
        this.flightId = booking.getFlight().getId();
        this.flightNumber = booking.getFlight().getFlightNumber();
        this.customerId = booking.getUser().getId();
        this.customerFirstName = booking.getUser().getFirstName();
        this.customerLastName = booking.getUser().getLastName();
        this.estDepartureTime = booking.getFlight().getEstDepartureTime().format(formatter);
        this.estArrivalTime = booking.getFlight().getEstArrivalTime().format(formatter);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public Long getFlightId() {
        return flightId;
    }

    public void setFlightId(Long flightId) {
        this.flightId = flightId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getCustomerFirstName() {
        return customerFirstName;
    }

    public void setCustomerFirstName(String customerFirstName) {
        this.customerFirstName = customerFirstName;
    }

    public String getCustomerLastName() {
        return customerLastName;
    }

    public void setCustomerLastName(String customerLastName) {
        this.customerLastName = customerLastName;
    }

    public String getEstDepartureTime() {
        return estDepartureTime;
    }

    public void setEstDepartureTime(String estDepartureTime) {
        this.estDepartureTime = estDepartureTime;
    }

    public String getEstArrivalTime() {
        return estArrivalTime;
    }

    public void setEstArrivalTime(String estArrivalTime) {
        this.estArrivalTime = estArrivalTime;
    }
}
