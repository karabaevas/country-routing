package com.example.countryrouting.config;

import com.example.countryrouting.provider.CountryDataProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer {
    private final CountryDataProvider countryDataProvider;

    @EventListener(ContextRefreshedEvent.class)
    public void onContextRefreshed() {
        try {
            countryDataProvider.loadCountries();
        } catch (Exception e) {
            log.error("Failed to load country data", e);
            throw new RuntimeException("Failed to initialize country data", e);
        }
    }
}
