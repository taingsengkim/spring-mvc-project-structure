package co.istad.sengkim.restapi.dto;

public record CoffeeResponse(
        String name,
        String description,
        Double price
) {
}
