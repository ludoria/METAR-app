package com.example.metarapp.requests;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class AirportSubscriptionRequest {
    @NotBlank(message = "ICAO code cannot be empty.")
    @Size(min = 4, max = 4, message = "ICAO code must be exactly 4 characters.")
    @Pattern(regexp = "^[A-Z]{4}$", message = "ICAO code must be 4 uppercase letters.")
    private String icaoCode;

    public AirportSubscriptionRequest() {}

    public AirportSubscriptionRequest(String icaoCode) {
        this.icaoCode = icaoCode;
    }

    public String getIcaoCode() {
        return icaoCode;
    }

    public void setIcaoCode(String icaoCode) {
        this.icaoCode = icaoCode;
    }
}
