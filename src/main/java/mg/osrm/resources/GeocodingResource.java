
package mg.osrm.resources;

import java.util.List;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import mg.osrm.dto.GeocodedLocation;
import mg.osrm.services.GeocodingService;

@Path("/api/geocoding")
@Produces(MediaType.APPLICATION_JSON)
public class GeocodingResource {

    @Inject
    GeocodingService geocodingService;

    @GET
    @Path("/cities")
    public List<GeocodedLocation> searchCities(
        @QueryParam("q") String city
    ) {
        return geocodingService.searchCities(city);
    }
}
