package ch.sbb.polarion.extension.generic.rest.exception.mapper;

import ch.sbb.polarion.extension.generic.rest.exception.RequestBodyLimitExceededException;
import ch.sbb.polarion.extension.generic.rest.model.ErrorEntity;
import com.fasterxml.jackson.core.exc.StreamConstraintsException;
import org.junit.jupiter.api.Test;

import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import static org.junit.jupiter.api.Assertions.*;

class RequestBodyLimitExceededExceptionMapperTest {

    @Test
    void testLimitExceededMappedToBadRequest() {
        RequestBodyLimitExceededException exception = new RequestBodyLimitExceededException(
                new StreamConstraintsException("Number value length (2100) exceeds the maximum allowed (1000)"));

        try (Response response = new RequestBodyLimitExceededExceptionMapper().toResponse(exception)) {
            assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
            assertEquals(MediaType.APPLICATION_JSON_TYPE, response.getMediaType());
            ErrorEntity entity = (ErrorEntity) response.getEntity();
            assertNotNull(entity);
            assertEquals(exception.getMessage(), entity.getMessage());
        }
    }
}
