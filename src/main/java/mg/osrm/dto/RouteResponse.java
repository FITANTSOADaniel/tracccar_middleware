package mg.osrm.dto;

import java.util.List;

public record RouteResponse(
    List<RouteOption> routes
) {}
