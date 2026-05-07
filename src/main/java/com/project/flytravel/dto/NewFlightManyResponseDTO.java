package com.project.flytravel.dto;

public class NewFlightManyResponseDTO {
    private int count;

    public NewFlightManyResponseDTO() {}

    public NewFlightManyResponseDTO(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}
