package ch.sbb.polarion.extension.generic.rest;

import ch.sbb.polarion.extension.generic.rest.controller.settings.NamedSettingsApiController;
import ch.sbb.polarion.extension.generic.rest.controller.settings.NamedSettingsInternalController;
import ch.sbb.polarion.extension.generic.rest.exception.mapper.RequestBodyLimitExceededExceptionMapper;
import ch.sbb.polarion.extension.generic.rest.feature.LifecycleBindingFeature;
import ch.sbb.polarion.extension.generic.rest.filter.RequestBodyLimitInterceptor;
import ch.sbb.polarion.extension.generic.settings.GenericNamedSettings;
import ch.sbb.polarion.extension.generic.settings.NamedSettingsRegistry;
import ch.sbb.polarion.extension.generic.test_extensions.PlatformContextMockExtension;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.container.ContainerResponseFilter;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

@ExtendWith({MockitoExtension.class, PlatformContextMockExtension.class})
class GenericRestApplicationTest {

    @BeforeEach
    @AfterEach
    void clearRegistry() {
        NamedSettingsRegistry.INSTANCE.clear();
    }

    @Test
    void getSingletons() {
        GenericRestApplication app = new GenericRestApplication();
        assertFalse(app.getSingletons().isEmpty());
    }

    @Test
    void getSingletonsContainsLifecycleBindingFeature() {
        GenericRestApplication app = new GenericRestApplication();
        assertTrue(app.getSingletons().stream().anyMatch(LifecycleBindingFeature.class::isInstance));
    }

    @Test
    void getSingletonsContainsTheGenericFilters() {
        GenericRestApplication app = new GenericRestApplication();
        assertTrue(app.getSingletons().stream()
                .anyMatch(s -> s instanceof ContainerRequestFilter || s instanceof ContainerResponseFilter));
    }

    @Test
    void getSingletonsContainsTheRequestBodyLimitHandling() {
        Set<Object> singletons = new GenericRestApplication().getSingletons();
        assertTrue(singletons.stream().anyMatch(RequestBodyLimitInterceptor.class::isInstance));
        assertTrue(singletons.stream().anyMatch(RequestBodyLimitExceededExceptionMapper.class::isInstance));
    }

    @Test
    void getClassesContainsGenericControllers() {
        GenericRestApplication app = new GenericRestApplication();
        Set<Class<?>> classes = app.getClasses();
        assertFalse(classes.isEmpty());
        assertFalse(classes.contains(NamedSettingsApiController.class));
        assertFalse(classes.contains(NamedSettingsInternalController.class));
    }

    @Test
    void getClassesContainsNamedSettingsControllersWhenRegistryNotEmpty() {
        GenericNamedSettings<?> mockSettings = mock(GenericNamedSettings.class);
        NamedSettingsRegistry.INSTANCE.register(List.of(mockSettings));

        GenericRestApplication app = new GenericRestApplication();
        Set<Class<?>> classes = app.getClasses();
        assertTrue(classes.contains(NamedSettingsApiController.class));
        assertTrue(classes.contains(NamedSettingsInternalController.class));
    }

    @Test
    void getClassesContainsNamedSettingsControllersWhenEnabledBeforeRegistration() {
        // An extension which registers its named settings after Jersey reads the classes, for example in its bundle activator
        GenericRestApplication app = new GenericRestApplication() {
            @Override
            protected boolean isNamedSettingsEnabled() {
                return true;
            }
        };

        Set<Class<?>> classes = app.getClasses();
        assertTrue(classes.contains(NamedSettingsApiController.class));
        assertTrue(classes.contains(NamedSettingsInternalController.class));
    }

    @Test
    void getClassesOmitsNamedSettingsControllersWhenDisabled() {
        NamedSettingsRegistry.INSTANCE.register(List.of(mock(GenericNamedSettings.class)));
        GenericRestApplication app = new GenericRestApplication() {
            @Override
            protected boolean isNamedSettingsEnabled() {
                return false;
            }
        };

        Set<Class<?>> classes = app.getClasses();
        assertFalse(classes.contains(NamedSettingsApiController.class));
        assertFalse(classes.contains(NamedSettingsInternalController.class));
    }
}
