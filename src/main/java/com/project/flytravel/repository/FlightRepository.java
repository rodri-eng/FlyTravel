package com.project.flytravel.repository;

import com.project.flytravel.model.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.ZonedDateTime;
import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    Boolean existsByFlightNumber(String flightNumber);

    @Query("SELECT f FROM Flight f WHERE " +
            "(:flightNumber IS NULL OR LOWER(f.flightNumber) LIKE LOWER(CONCAT('%', :flightNumber, '%'))) AND " +
            "(:airlineName IS NULL OR LOWER(f.airlineName) LIKE LOWER(CONCAT('%', :airlineName, '%'))) AND " +
            "(:fromDate IS NULL OR f.estDepartureTime >= :fromDate) AND " +
            "(:toDate IS NULL OR f.estDepartureTime <= :toDate)")
    List<Flight> searchFlights(@Param("flightNumber") String flightNumber,
                               @Param("airlineName") String airlineName,
                               @Param("fromDate") ZonedDateTime fromDate,
                               @Param("toDate") ZonedDateTime toDate);
}
