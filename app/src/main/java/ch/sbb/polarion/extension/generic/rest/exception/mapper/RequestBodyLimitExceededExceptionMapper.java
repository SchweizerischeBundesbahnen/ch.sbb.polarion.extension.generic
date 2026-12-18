package ch.sbb.polarion.extension.generic.rest.exception.mapper;

import ch.sbb.polarion.extension.generic.rest.exception.RequestBodyLimitExceededException;
import ch.sbb.polarion.extension.generic.rest.model.ErrorEntity;
import com.polarion.core.util.logging.Logger;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

/**
 * Maps a request body that exceeds a Jackson read limit to a 400 Bad Request.
 *
 * <p>The parser message is returned to the client to aid diagnosis. It may reference DTO class
 * names and package paths, but these extensions are open-source, so that detail is not sensitive.
 */
@Provider
public class RequestBodyLimitExceededExceptionMapper implements ExceptionMapper<RequestBodyLimitExceededException> {

    private static final Logger logger = Logger.getLogger(RequestBodyLimitExceededExceptionMapper.class);

    @Override
    public Response toResponse(RequestBodyLimitExceededException exception) {
        logger.warn("Request body exceeds a read limit: " + exception.getMessage(), exception);
        return Response.status(Response.Status.BAD_REQUEST.getStatusCode())
                .entity(new ErrorEntity(exception.getMessage()))
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
