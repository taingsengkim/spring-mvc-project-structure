package co.istad.sengkim.restapi.exception;


import lombok.Builder;

@Builder
public record FieldErrorResponse (
        String field,
        String message
){

}
