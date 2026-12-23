package mg.osrm.dto;

public record RouteOption(
    int index,
    double distanceMeters,
    double durationSeconds,
    Object geometry
) {}