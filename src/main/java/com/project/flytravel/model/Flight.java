package com.project.flytravel.model;
import jakarta.persistence.*;

import java.time.ZonedDateTime;

@Entity
@Table(name = "flights")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String airlineName;

    @Column(nullable = false, unique = true, length = 6)
    private String flightNumber;

    @Column(nullable = false)
    private ZonedDateTime estDepartureTime;

    @Column(nullable = false)
    private ZonedDateTime estArrivalTime;

    @Column(nullable = false)
    private Integer availableSeats;

    public Flight() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        this.airlineName = airlineName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public ZonedDateTime getEstDepartureTime() {
        return estDepartureTime;
    }

    public void setEstDepartureTime(ZonedDateTime estDepartureTime) {
        this.estDepartureTime = estDepartureTime;
    }

    public ZonedDateTime getEstArrivalTime() {
        return estArrivalTime;
    }

    public void setEstArrivalTime(ZonedDateTime estArrivalTime) {
        this.estArrivalTime = estArrivalTime;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }
}