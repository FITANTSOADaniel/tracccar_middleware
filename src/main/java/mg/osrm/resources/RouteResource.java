package mg.osrm.resources;

import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import jakarta.inject.Inject;
import mg.osrm.dto.CityRouteRequest;
import mg.osrm.dto.RouteRequest;
import mg.osrm.dto.RouteResponse;
import mg.osrm.services.RoutingService;

@Path("/api/routes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class RouteResource {

    @Inject
    RoutingService routingService;

    @POST
    @Path("/calculate")
    public RouteResponse calculate(RouteRequest request) {
        return routingService.calculate(request);
    }
    @POST
    @Path("/cities")
    public RouteResponse calculateFromCities(CityRouteRequest request) {
        return routingService.calculateFromCities(request);
    }
}