package com.example.library.dto;
import com.example.library.domain.AvailabilityStatus;
import jakarta.validation.constraints.NotNull;
public class BookStatusUpdateRequest {
    @NotNull
    private AvailabilityStatus availabilityStatus;

    public AvailabilityStatus getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }
}