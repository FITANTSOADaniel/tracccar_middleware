package mg.osrm.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import tools.jackson.databind.JsonNode;

@Path("/search")
@RegisterRestClient(configKey = "nominatim-api")
@Produces(MediaType.APPLICATION_JSON)
public interface NominatimClient {

    @GET
    JsonNode search(
        @QueryParam("q") String city,
        @QueryParam("format") String format,
        @QueryParam("limit") int limit,
        @QueryParam("countrycodes") String countryCodes
    );
}