package ch.sbb.polarion.extension.generic.rest.exception;

import ch.sbb.polarion.extension.generic.rest.filter.RequestBodyLimitInterceptor;

/**
 * A request body exceeds a Jackson read limit, for example a number longer than 1000 digits.
 * Only {@link RequestBodyLimitInterceptor} throws it, so it always marks a client error.
 */
public class RequestBodyLimitExceededException extends RuntimeException {

    public RequestBodyLimitExceededException(Throwable cause) {
        super(cause.getMessage(), cause);
    }
}
