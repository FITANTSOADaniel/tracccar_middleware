package mg.osrm.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import tools.jackson.databind.JsonNode;

@Path("/route/v1/driving")
@RegisterRestClient(configKey = "osrm-api")
@Produces(MediaType.APPLICATION_JSON)
public interface OsrmClient {

    @GET
    @Path("/{coordinates}")
    JsonNode calculateRoute(
        @PathParam("coordinates") String coordinates,
        @QueryParam("overview") String overview,
        @QueryParam("geometries") String geometries,
        @QueryParam("steps") boolean steps,
        @QueryParam("alternatives") boolean alternatives
    );
}