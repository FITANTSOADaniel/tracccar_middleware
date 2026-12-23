package mg.osrm.dto;

public record CityRouteRequest(
    String departure,
    String destination
) {}