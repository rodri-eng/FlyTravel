package com.project.flytravel.dto;

import com.project.flytravel.model.Flight;

import java.util.List;

public class FlightSearchResponseDTO {
    private List<Flight> items;

    public FlightSearchResponseDTO() {}

    public FlightSearchResponseDTO(List<Flight> items) {
        this.items = items;
    }

    public List<Flight> getItems() { return items; }
    public void setItems(List<Flight> items) { this.items = items; }
}
