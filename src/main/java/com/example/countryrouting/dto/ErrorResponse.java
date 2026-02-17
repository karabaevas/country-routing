package com.example.countryrouting.dto;


public record ErrorResponse(
        String message,
        int status
) { }