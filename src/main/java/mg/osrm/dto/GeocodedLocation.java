package mg.osrm.dto;

public record GeocodedLocation(
    String displayName,
    double latitude,
    double longitude
) {}
