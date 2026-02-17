package com.example.countryrouting.provider;

import com.example.countryrouting.model.Country;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.toMap;

@Slf4j
@Component
@RequiredArgsConstructor
public class CountryDataProvider {
    private final ObjectMapper objectMapper;
    @Getter
    private Map<String, List<String>> borderMap;

    public void loadCountries() throws IOException {
        var resource = new ClassPathResource("countries.json");
        var countries = objectMapper.readValue(
                resource.getInputStream(),
                new TypeReference<List<Country>>() {
                }
        );

        borderMap = countries.stream()
                .collect(toMap(
                        Country::cca3,
                        CountryDataProvider::getBorders
                ));

        log.info("Loaded {} countries", borderMap.size());
    }

    private static List<String> getBorders(Country country) {
        return country.borders() != null ? country.borders() : List.of();
    }
}