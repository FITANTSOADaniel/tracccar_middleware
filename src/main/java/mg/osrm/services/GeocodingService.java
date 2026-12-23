package mg.osrm.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.ArrayList;
import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RestClient;
import mg.osrm.client.NominatimClient;
import mg.osrm.dto.GeocodedLocation;
import tools.jackson.databind.JsonNode;

@ApplicationScoped
public class GeocodingService {
    @Inject
    @RestClient
    NominatimClient nominatimClient;

    public GeocodedLocation searchCity(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException(
                "Le nom de la ville est obligatoire"
            );
        }
        JsonNode results = nominatimClient.search(
            city.trim(),
            "jsonv2",
            1,
            "mg"
        );

        if (!results.isArray() || results.isEmpty()) {
            throw new IllegalArgumentException(
                "Ville introuvable : " + city
            );
        }

        JsonNode location = results.get(0);

        return new GeocodedLocation(
            location.path("display_name").asText(),
            Double.parseDouble(location.path("lat").asText()),
            Double.parseDouble(location.path("lon").asText())
        );
    }

    public List<GeocodedLocation> searchCities(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException(
                "Le nom de la ville est obligatoire"
            );
        }

        JsonNode results = nominatimClient.search(
            city.trim(),
            "jsonv2",
            20,
            "mg"
        );
        List<GeocodedLocation> locations = new ArrayList<>();

        if (!results.isArray()) {
            return locations;
        }

        for (JsonNode location : results) {
            String latitude = location.path("lat").asText();
            String longitude = location.path("lon").asText();

            if (latitude.isBlank() || longitude.isBlank()) {
                continue;
            }

            locations.add(
                new GeocodedLocation(
                    location.path("display_name").asText(),
                    Double.parseDouble(latitude),
                    Double.parseDouble(longitude)
                )
            );
        }
        return locations;
    }
}