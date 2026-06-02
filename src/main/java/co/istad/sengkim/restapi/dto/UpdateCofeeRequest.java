package co.istad.sengkim.restapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateCofeeRequest(
        @NotBlank(message = "Name is required")
        @Size(min = 3, max = 250)
        String name,
        @NotBlank(message = "Description is required")
        @Size(min = 3, max = 1000)
        String description,
        @Positive(message = "Price most be positive!")
        @NotNull(message = "Price is require")
        Double price
) {
}
