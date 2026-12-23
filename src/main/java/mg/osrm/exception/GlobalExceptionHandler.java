package mg.osrm.exception;

import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.MediaType;

import java.util.Map;

@Provider
public class GlobalExceptionHandler
        implements ExceptionMapper<Exception> {

    @Override
    public Response toResponse(Exception exception) {

        int status = 500;
        String message = "Erreur interne du serveur";

        if (exception instanceof IllegalArgumentException) {
            status = 400;
            message = exception.getMessage();

        } else if (exception instanceof RouteNotFoundException) {
            status = 404;
            message = exception.getMessage();

        } else if (exception instanceof OsrmUnavailableException) {
            status = 503;
            message = exception.getMessage();
        }

        return Response.status(status)
            .type(MediaType.APPLICATION_JSON)
            .entity(Map.of(
                "status", status,
                "error", message
            ))
            .build();
    }
}