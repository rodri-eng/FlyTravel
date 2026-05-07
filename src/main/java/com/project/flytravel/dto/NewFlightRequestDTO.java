package com.project.flytravel.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.time.ZonedDateTime;

public class NewFlightRequestDTO {
    @NotNull
    private String airlineName;

    @NotNull
    @Pattern(regexp = "^[A-Z]{2,3}[0-9]{3}$", message = "Formato de numero de vuelo no valido")
    private String flightNumber;

    @NotNull
    private ZonedDateTime estDepartureTime;

    @NotNull
    private ZonedDateTime estArrivalTime;

    @NotNull
    @Min(value = 1, message = "Los asientos disponibles deben ser mayores a 0")
    private Integer availableSeats;

    public NewFlightRequestDTO() {}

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
