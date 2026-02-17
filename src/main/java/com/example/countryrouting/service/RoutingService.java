package com.example.countryrouting.service;

import com.example.countryrouting.exception.CountryNotFoundException;
import com.example.countryrouting.exception.NoRouteFoundException;
import com.example.countryrouting.provider.CountryDataProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class RoutingService {

    private final CountryDataProvider dataProvider;

    public List<String> getRoute(String origin, String destination) {
        return findRoute(origin, destination);
    }

    private List<String> findRoute(String source, String destination) {
        var borderMap = dataProvider.getBorderMap();

        if (!borderMap.containsKey(source)) {
            throw new CountryNotFoundException(source);
        }
        if (!borderMap.containsKey(destination)) {
            throw new CountryNotFoundException(destination);
        }

        if (source.equals(destination)) {
            return List.of(source);
        }

        var queue = new LinkedList<String>();
        var parents = new HashMap<String, String>();
        var visited = new HashSet<String>();

        queue.add(source);
        visited.add(source);
        parents.put(source, null);

        while (!queue.isEmpty()) {
            var current = queue.poll();

            if (current.equals(destination)) {
                return buildPath(parents, destination);
            }

            var borders = borderMap.get(current);
            if (borders != null) {
                for (var border : borders) {
                    if (!visited.contains(border) && borderMap.containsKey(border)) {
                        visited.add(border);
                        parents.put(border, current);
                        queue.add(border);
                    }
                }
            }
        }

        throw new NoRouteFoundException(source, destination);
    }

    private List<String> buildPath(Map<String, String> parents, String destination) {
        var path = new ArrayList<String>();
        var current = destination;

        while (current != null) {
            path.add(current);
            current = parents.get(current);
        }

        Collections.reverse(path);
        return path;
    }
}