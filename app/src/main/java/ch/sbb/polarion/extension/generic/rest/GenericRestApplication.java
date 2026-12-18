package ch.sbb.polarion.extension.generic.rest;

import ch.sbb.polarion.extension.generic.rest.controller.info.ExtensionInfoApiController;
import ch.sbb.polarion.extension.generic.rest.controller.info.ExtensionInfoInternalController;
import ch.sbb.polarion.extension.generic.rest.controller.openapi.OpenApiController;
import ch.sbb.polarion.extension.generic.rest.controller.settings.NamedSettingsApiController;
import ch.sbb.polarion.extension.generic.rest.controller.settings.NamedSettingsInternalController;
import ch.sbb.polarion.extension.generic.rest.controller.swagger.SwaggerController;
import ch.sbb.polarion.extension.generic.rest.controller.swagger.SwaggerDefinitionController;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.BadRequestExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.DuplicateSettingNameExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.ForbiddenExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.IllegalArgumentExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.IllegalStateExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.InternalServerErrorExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.JobsRegistryShutDownExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.JsonParseExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.MismatchedInputExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.NotFoundExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.ObjectNotFoundExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.NotAuthorizedExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.PermissionDeniedExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.RequestBodyLimitExceededExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.UncaughtExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.feature.LifecycleBindingFeature;
import ch.sbb.polarion.extension.generic.rest.filter.AuthenticationFilter;
import ch.sbb.polarion.extension.generic.rest.filter.CorsFilter;
import ch.sbb.polarion.extension.generic.rest.filter.LogoutFilter;
import ch.sbb.polarion.extension.generic.rest.filter.RequestBodyLimitInterceptor;
import ch.sbb.polarion.extension.generic.settings.NamedSettingsRegistry;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.jetbrains.annotations.NotNull;

import jakarta.ws.rs.core.Application;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class GenericRestApplication extends Application {

    @Override
    @NotNull
    @SuppressWarnings("deprecation") // jakarta.ws.rs.core.Application#getSingletons() is deprecated, but Jersey still relies on it for singleton registration
    public Set<Object> getSingletons() {
        Set<Object> singletons = new HashSet<>();
        singletons.add(JacksonFeature.withoutExceptionMappers());
        singletons.add(LifecycleBindingFeature.bindFrom(getClasses()));
        singletons.addAll(getAllExceptionMapperSingletons());
        singletons.addAll(getAllFilterSingletons());
        singletons.addAll(getAllControllerSingletons());
        return singletons;
    }

    @Override
    @NotNull
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();
        classes.addAll(getAllExceptionMapperClasses());
        classes.addAll(getAllFilterClasses());
        classes.addAll(getAllControllerClasses());
        return classes;
    }

    @NotNull
    protected Set<Object> getGenericControllerSingletons() {
        return Set.of();
    }

    @NotNull
    protected Set<Object> getGenericFilterSingletons() {
        return Set.of(
                new AuthenticationFilter(),
                new CorsFilter(),
                new LogoutFilter(),
                new RequestBodyLimitInterceptor()
        );
    }

    protected Set<Object> getGenericExceptionMapperSingletons() {
        return Set.of(
                new BadRequestExceptionMapper(),
                new DuplicateSettingNameExceptionMapper(),
                new ForbiddenExceptionMapper(),
                new IllegalArgumentExceptionMapper(),
                new IllegalStateExceptionMapper(),
                new InternalServerErrorExceptionMapper(),
                new JobsRegistryShutDownExceptionMapper(),
                new JsonParseExceptionMapper(),
                new MismatchedInputExceptionMapper(),
                new NotAuthorizedExceptionMapper(),
                new NotFoundExceptionMapper(),
                new ObjectNotFoundExceptionMapper(),
                new PermissionDeniedExceptionMapper(),
                new RequestBodyLimitExceededExceptionMapper(),
                new UncaughtExceptionMapper()
        );
    }

    @NotNull
    protected Set<Object> getExtensionControllerSingletons() {
        return Set.of();
    }

    /**
     * Request/response filter instances contributed by the extension. Jersey reads each filter's
     * {@link jakarta.annotation.Priority} off its class and uses it as the binding rank, so the order is
     * decided by the annotation alone - registering as an instance here or as a class in
     * {@link #getExtensionFilterClasses()} makes no difference to it.
     * <p>
     * Ordering contract: the generic {@code AuthenticationFilter} runs at {@link jakarta.ws.rs.Priorities#AUTHENTICATION}.
     * A filter that must run <em>after</em> authentication (e.g. an authorization filter that reads the request
     * subject) must carry a strictly larger priority - annotate it {@code @Priority(Priorities.AUTHORIZATION)}.
     * A filter with no {@code @Priority} falls back to {@link jakarta.ws.rs.Priorities#USER} and would then run
     * after authentication by accident rather than by contract.
     * <p>
     * {@link jakarta.annotation.Priority} is not {@link java.lang.annotation.Inherited}: a filter that extends an
     * annotated one does <em>not</em> inherit its priority and falls back to {@link jakarta.ws.rs.Priorities#USER}.
     * Annotate the subclass itself.
     */
    @NotNull
    protected Set<Object> getExtensionFilterSingletons() {
        return Set.of();
    }

    @NotNull
    protected Set<Object> getExtensionExceptionMapperSingletons() {
        return Set.of();
    }

    @NotNull
    protected Set<Class<?>> getGenericControllerClasses() {
        HashSet<Class<?>> genericControllerClasses = new HashSet<>(Arrays.asList(
                ExtensionInfoApiController.class,
                ExtensionInfoInternalController.class,
                OpenApiController.class,
                SwaggerController.class,
                SwaggerDefinitionController.class
        ));
        if (isNamedSettingsEnabled()) {
            genericControllerClasses.add(NamedSettingsApiController.class);
            genericControllerClasses.add(NamedSettingsInternalController.class);
        }
        return genericControllerClasses;
    }

    /**
     * Whether the REST application serves the named settings endpoints. Jersey asks once, when the REST application
     * starts. By default, the endpoints are served if {@link NamedSettingsRegistry} is not empty at that moment.
     * <p>
     * Override it to return {@code true} if the extension registers its named settings later than the constructor of
     * this class, for example in its bundle activator. The endpoints are otherwise missing if the registration comes last.
     */
    protected boolean isNamedSettingsEnabled() {
        return !NamedSettingsRegistry.INSTANCE.getAll().isEmpty();
    }

    @NotNull
    protected Set<Class<?>> getGenericFilterClasses() {
        return Set.of();
    }

    @NotNull
    protected Set<Class<?>> getGenericExceptionMapperClasses() {
        return Set.of();
    }

    @NotNull
    protected Set<Class<?>> getExtensionControllerClasses() {
        return Set.of();
    }

    @NotNull
    protected Set<Class<?>> getExtensionExceptionMapperClasses() {
        return Set.of();
    }

    @NotNull
    protected Set<Class<?>> getExtensionFilterClasses() {
        return Set.of();
    }

    @NotNull
    private Set<Object> getAllControllerSingletons() {
        return Stream.concat(getGenericControllerSingletons().stream(), getExtensionControllerSingletons().stream())
                .collect(Collectors.toSet());
    }

    @NotNull
    private Set<Object> getAllFilterSingletons() {
        return Stream.concat(getGenericFilterSingletons().stream(), getExtensionFilterSingletons().stream())
                .collect(Collectors.toSet());
    }

    @NotNull
    private Set<Object> getAllExceptionMapperSingletons() {
        return Stream.concat(getGenericExceptionMapperSingletons().stream(), getExtensionExceptionMapperSingletons().stream())
                .collect(Collectors.toSet());
    }

    @NotNull
    private Set<Class<?>> getAllControllerClasses() {
        return Stream.concat(getGenericControllerClasses().stream(), getExtensionControllerClasses().stream())
                .collect(Collectors.toSet());
    }

    @NotNull
    private Set<Class<?>> getAllFilterClasses() {
        return Stream.concat(getGenericFilterClasses().stream(), getExtensionFilterClasses().stream())
                .collect(Collectors.toSet());
    }

    @NotNull
    private Set<Class<?>> getAllExceptionMapperClasses() {
        return Stream.concat(getGenericExceptionMapperClasses().stream(), getExtensionExceptionMapperClasses().stream())
                .collect(Collectors.toSet());
    }
}
