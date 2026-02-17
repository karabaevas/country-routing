package com.example.countryrouting.exception;

public class NoRouteFoundException extends RuntimeException {
    public NoRouteFoundException(String origin, String destination) {
        super("No land route found between " + origin + " and " + destination);
    }
}