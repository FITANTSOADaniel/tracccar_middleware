package mg.osrm.dto;

public record RouteRequest(
    double startLat,
    double startLon,
    double endLat,
    double endLon
) {}
