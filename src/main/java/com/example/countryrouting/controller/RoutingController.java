package com.example.countryrouting.controller;

import com.example.countryrouting.dto.RouteResponse;
import com.example.countryrouting.service.RoutingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/routing")
@RequiredArgsConstructor
public class RoutingController {
    private final RoutingService routingService;

    @GetMapping("/{origin}/{destination}")
    public RouteResponse getRoute(
            @PathVariable String origin,
            @PathVariable String destination) {
        List<String> route = routingService.getRoute(origin, destination);
        return new RouteResponse(route);
    }
}