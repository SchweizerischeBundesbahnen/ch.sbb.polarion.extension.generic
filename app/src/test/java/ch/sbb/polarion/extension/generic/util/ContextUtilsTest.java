package ch.sbb.polarion.extension.generic.util;

import io.github.classgraph.ClassGraph;
import io.github.classgraph.ScanResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.MockedConstruction;
import org.mockito.MockedStatic;

import java.lang.reflect.Field;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Set;
import java.util.jar.Attributes;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Answers.RETURNS_DEEP_STUBS;
import static org.mockito.Answers.RETURNS_SELF;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.withSettings;

class ContextUtilsTest {

    public static Stream<Arguments> testGetConfigurationPropertiesPrefixProvider() {
        // if expected is null means that an IllegalStateException is expected
        return Stream.of(
                // configurationPropertiesPrefix is not provided
                Arguments.of(null, null, null),
                Arguments.of(null, "", null),
                Arguments.of(null, "extension-name", ContextUtils.CH_SBB_POLARION_EXTENSION + "extension-name."),
                // configurationPropertiesPrefix is empty
                Arguments.of("", null, null),
                Arguments.of("", "", null),
                Arguments.of("", "extension-name", ContextUtils.CH_SBB_POLARION_EXTENSION + "extension-name."),
                // configurationPropertiesPrefix is provided without ending dot
                Arguments.of("com.name.test.without.dot", null, "com.name.test.without.dot."),
                Arguments.of("com.name.test.without.dot", "", "com.name.test.without.dot."),
                Arguments.of("com.name.test.without.dot", "extension-name", "com.name.test.without.dot."),
                // configurationPropertiesPrefix is provided and ends with a dot
                Arguments.of("com.name.test.with.dot.", null, "com.name.test.with.dot."),
                Arguments.of("com.name.test.with.dot.", "", "com.name.test.with.dot."),
                Arguments.of("com.name.test.with.dot.", "extension-name", "com.name.test.with.dot.")
        );
    }

    @ParameterizedTest
    @MethodSource("testGetConfigurationPropertiesPrefixProvider")
    void testGetConfigurationPropertiesPrefix(String configurationPropertiesPrefix, String extensionContext, String expected) {
        try (MockedStatic<ManifestUtils> manifestUtilsMockedStatic = mockStatic(ManifestUtils.class)) {

            Attributes attributes = new Attributes();
            attributes.put(new Attributes.Name(ContextUtils.CONFIGURATION_PROPERTIES_PREFIX), configurationPropertiesPrefix);
            attributes.put(new Attributes.Name(ContextUtils.EXTENSION_CONTEXT), extensionContext);

            manifestUtilsMockedStatic.when(ManifestUtils::getManifestAttributes).thenReturn(attributes);

            if (expected == null) {
                assertThrows(IllegalStateException.class, ContextUtils::getConfigurationPropertiesPrefix);
            } else {
                assertEquals(expected, ContextUtils.getConfigurationPropertiesPrefix());
            }
        }
    }

    @Test
    void testFindSubTypesReturnsOnlyDiscoverableSubTypes() {
        Set<Class<? extends TestDiscoverableService>> subTypes = ContextUtils.findSubTypes(TestDiscoverableService.class);

        assertEquals(Set.of(DiscoverableImpl.class), subTypes);
    }

    @Test
    void testFindSubTypesExcludesQueriedTypeItself() {
        assertTrue(ContextUtils.findSubTypes(DiscoverableImpl.class).isEmpty());
    }

    @Test
    void testFindSubTypesScansTheClassLoaderOfTheExtensionWhateverTheContextClassLoaderOfTheThread() throws Exception {
        // The hotreload extension starts a bundle from its own web application, whose class loader the startup thread inherits
        Field cache = ContextUtils.class.getDeclaredField("discoverableClasses");
        cache.setAccessible(true);
        cache.set(null, null);
        Thread thread = Thread.currentThread();
        ClassLoader original = thread.getContextClassLoader();
        try (URLClassLoader otherWebapp = new URLClassLoader(new URL[0], null);
             MockedConstruction<ClassGraph> classGraphs = mockConstruction(ClassGraph.class, withSettings().defaultAnswer(RETURNS_SELF),
                     (classGraph, context) -> when(classGraph.scan()).thenReturn(mock(ScanResult.class, RETURNS_DEEP_STUBS)))) {
            thread.setContextClassLoader(otherWebapp);

            ContextUtils.findSubTypes(TestDiscoverableService.class);

            verify(classGraphs.constructed().get(0)).overrideClassLoaders(ContextUtils.class.getClassLoader());
        } finally {
            thread.setContextClassLoader(original);
            cache.set(null, null);
        }
    }

    public interface TestDiscoverableService {
    }

    @Discoverable
    public static class DiscoverableImpl implements TestDiscoverableService {
    }

    @SuppressWarnings("unused")
    public static class NotDiscoverableImpl implements TestDiscoverableService {
    }
}
