package ch.sbb.polarion.extension.generic.util;

import org.junit.jupiter.api.Test;

import java.net.URL;
import java.net.URLClassLoader;

import static org.assertj.core.api.Assertions.assertThat;

class NamedDaemonThreadFactoryTest {

    @Test
    void shouldCreateNamedDaemonThreads() {
        NamedDaemonThreadFactory factory = new NamedDaemonThreadFactory("TestThread");

        Thread first = factory.newThread(() -> { });
        Thread second = factory.newThread(() -> { });

        assertThat(first.isDaemon()).isTrue();
        assertThat(first.getName()).isEqualTo("TestThread-1");
        assertThat(second.getName()).isEqualTo("TestThread-2");
    }

    @Test
    void shouldNotPassTheCallersContextClassLoaderToItsThreads() throws Exception {
        // Tomcat reports a thread whose context class loader is a webapp's as leaked when the webapp stops
        NamedDaemonThreadFactory factory = new NamedDaemonThreadFactory("TestThread");
        Thread caller = Thread.currentThread();
        ClassLoader callerLoader = caller.getContextClassLoader();
        try (URLClassLoader webappLoader = new URLClassLoader(new URL[0], callerLoader)) {
            caller.setContextClassLoader(webappLoader);

            Thread thread = factory.newThread(() -> { });

            assertThat(thread.getContextClassLoader()).isSameAs(NamedDaemonThreadFactory.class.getClassLoader());
        } finally {
            caller.setContextClassLoader(callerLoader);
        }
    }
}
