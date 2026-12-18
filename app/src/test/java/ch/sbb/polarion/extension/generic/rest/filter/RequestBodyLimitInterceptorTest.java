package ch.sbb.polarion.extension.generic.rest.filter;

import ch.sbb.polarion.extension.generic.rest.exception.RequestBodyLimitExceededException;
import com.fasterxml.jackson.core.exc.StreamConstraintsException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import org.junit.jupiter.api.Test;

import jakarta.ws.rs.ext.ReaderInterceptorContext;
import java.io.IOException;
import java.math.BigInteger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RequestBodyLimitInterceptorTest {

    private static final String TOO_LONG_NUMBER = "1".repeat(2100);

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final RequestBodyLimitInterceptor interceptor = new RequestBodyLimitInterceptor();

    public static class Payload {
        public Inner inner;
    }

    public static class Inner {
        public long value;
    }

    @Test
    void testTooLongNumberInNestedFieldMappedToLimitExceeded() throws IOException {
        JsonMappingException exception = assertThrows(JsonMappingException.class,
                () -> objectMapper.readValue("{\"inner\":{\"value\":" + TOO_LONG_NUMBER + "}}", Payload.class));
        assertInstanceOf(StreamConstraintsException.class, exception.getCause());

        RequestBodyLimitExceededException thrown = assertThrows(RequestBodyLimitExceededException.class,
                () -> interceptor.aroundReadFrom(contextThrowing(exception)));
        assertSame(exception, thrown.getCause());
        assertEquals(exception.getMessage(), thrown.getMessage());
    }

    @Test
    void testTooLongTopLevelNumberMappedToLimitExceeded() throws IOException {
        StreamConstraintsException exception = assertThrows(StreamConstraintsException.class,
                () -> objectMapper.readValue(TOO_LONG_NUMBER, BigInteger.class));

        RequestBodyLimitExceededException thrown = assertThrows(RequestBodyLimitExceededException.class,
                () -> interceptor.aroundReadFrom(contextThrowing(exception)));
        assertSame(exception, thrown.getCause());
    }

    @Test
    void testOtherReadFailurePassesThrough() throws IOException {
        MismatchedInputException exception = assertThrows(MismatchedInputException.class,
                () -> objectMapper.readValue("\"abc\"", Integer.class));

        assertSame(exception, assertThrows(MismatchedInputException.class,
                () -> interceptor.aroundReadFrom(contextThrowing(exception))));
    }

    @Test
    void testServerSideFailurePassesThrough() throws IOException {
        InvalidDefinitionException exception = InvalidDefinitionException.from(
                objectMapper.createParser("{}"), "no creator", objectMapper.constructType(Payload.class));

        assertSame(exception, assertThrows(InvalidDefinitionException.class,
                () -> interceptor.aroundReadFrom(contextThrowing(exception))));
    }

    @Test
    void testRuntimeFailurePassesThrough() throws IOException {
        IllegalStateException exception = new IllegalStateException("boom");

        assertSame(exception, assertThrows(IllegalStateException.class,
                () -> interceptor.aroundReadFrom(contextThrowing(exception))));
    }

    @Test
    void testSuccessfulReadReturnsEntity() throws IOException {
        Payload payload = new Payload();
        ReaderInterceptorContext context = mock(ReaderInterceptorContext.class);
        when(context.proceed()).thenReturn(payload);

        assertSame(payload, interceptor.aroundReadFrom(context));
    }

    private static ReaderInterceptorContext contextThrowing(Throwable throwable) throws IOException {
        ReaderInterceptorContext context = mock(ReaderInterceptorContext.class);
        when(context.proceed()).thenThrow(throwable);
        return context;
    }
}
