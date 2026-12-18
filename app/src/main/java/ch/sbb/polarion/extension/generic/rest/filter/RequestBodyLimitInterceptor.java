package ch.sbb.polarion.extension.generic.rest.filter;

import ch.sbb.polarion.extension.generic.rest.exception.RequestBodyLimitExceededException;
import com.fasterxml.jackson.core.exc.StreamConstraintsException;

import jakarta.ws.rs.ext.Provider;
import jakarta.ws.rs.ext.ReaderInterceptor;
import jakarta.ws.rs.ext.ReaderInterceptorContext;
import java.io.IOException;

/**
 * Turns a Jackson read limit violation in the request body into {@link RequestBodyLimitExceededException}.
 *
 * <p>An exception mapper cannot do this alone: Jackson also throws {@link StreamConstraintsException}
 * when it writes a response, for example one nested too deep. That is a server error and must stay 500.
 * This interceptor wraps only the request body read, so everything it catches is a client error.
 *
 * <p>Jackson usually wraps the violation in a {@code JsonMappingException}, so the whole cause chain is checked.
 */
@Provider
public class RequestBodyLimitInterceptor implements ReaderInterceptor {

    @Override
    public Object aroundReadFrom(ReaderInterceptorContext context) throws IOException {
        try {
            return context.proceed();
        } catch (IOException | RuntimeException e) {
            if (hasStreamConstraintsCause(e)) {
                throw new RequestBodyLimitExceededException(e);
            }
            throw e;
        }
    }

    private static boolean hasStreamConstraintsCause(Throwable throwable) {
        for (Throwable current = throwable; current != null; current = current.getCause()) {
            if (current instanceof StreamConstraintsException) {
                return true;
            }
        }
        return false;
    }
}
