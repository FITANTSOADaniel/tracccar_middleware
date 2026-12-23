package mg.osrm.services;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import org.eclipse.microprofile.rest.client.inject.RestClient;

import mg.osrm.client.OsrmClient;
import mg.osrm.dto.RouteRequest;
import mg.osrm.dto.RouteResponse;
import mg.osrm.dto.RouteOption;
import mg.osrm.dto.CityRouteRequest;
import mg.osrm.dto.GeocodedLocation;
import mg.osrm.exception.OsrmUnavailableException;
import mg.osrm.exception.RouteNotFoundException;

import tools.jackson.databind.JsonNode;

@ApplicationScoped
public class RoutingService {

    @Inject
    GeocodingService geocodingService;

    @Inject
    @RestClient
    OsrmClient osrmClient;

    public RouteResponse calculate(RouteRequest request) {
        validateCoordinates(request);
        String coordinates = request.startLon() + "," + request.startLat() + ";" + request.endLon() + "," + request.endLat();
        try {
            JsonNode result = osrmClient.calculateRoute(
                coordinates,
                "full",
                "geojson",
                false,
                true
            );
            if (!"Ok".equals(result.path("code").asText())) {
                throw new RouteNotFoundException(
                    "OSRM n'a trouvé aucun itinéraire"
                );
            }
            JsonNode routes = result.path("routes");
            if (!routes.isArray() || routes.isEmpty()) {
                throw new RouteNotFoundException(
                    "Aucun itinéraire disponible"
                );
            }

            List<RouteOption> options = new ArrayList<>();
            for (int i = 0; i < routes.size(); i++) {
                JsonNode route = routes.get(i);
                RouteOption option = new RouteOption(
                    i,
                    route.path("distance").asDouble(),
                    route.path("duration").asDouble(),
                    route.path("geometry")
                );
                options.add(option);
            }
            return new RouteResponse(options);

        } catch (RouteNotFoundException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new OsrmUnavailableException(
                "Impossible de communiquer avec OSRM"
            );
        }
    }

    public RouteResponse calculateFromCities(CityRouteRequest request) {
        if (request == null
                || request.departure() == null
                || request.destination() == null
                || request.departure().isBlank()
                || request.destination().isBlank()) {

            throw new IllegalArgumentException(
                "Les villes de départ et d'arrivée sont obligatoires"
            );
        }

        GeocodedLocation departure = geocodingService.searchCity(request.departure());

        GeocodedLocation destination = geocodingService.searchCity(request.destination());

        RouteRequest coordinates = new RouteRequest(
            departure.latitude(),
            departure.longitude(),
            destination.latitude(),
            destination.longitude()
        );
        return calculate(coordinates);
    }

    private void validateCoordinates(RouteRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("La requête est vide");
        }

        if (!Double.isFinite(request.startLat())
                || !Double.isFinite(request.endLat())
                || !Double.isFinite(request.startLon())
                || !Double.isFinite(request.endLon())) {

            throw new IllegalArgumentException(
                "Les coordonnées doivent être des nombres finis"
            );
        }

        if (request.startLat() < -90 || request.startLat() > 90
                || request.endLat() < -90 || request.endLat() > 90) {

            throw new IllegalArgumentException(
                "Latitude invalide : valeur comprise entre -90 et 90"
            );
        }

        if (request.startLon() < -180 || request.startLon() > 180
                || request.endLon() < -180 || request.endLon() > 180) {

            throw new IllegalArgumentException(
                "Longitude invalide : valeur comprise entre -180 et 180"
            );
        }
    }
}