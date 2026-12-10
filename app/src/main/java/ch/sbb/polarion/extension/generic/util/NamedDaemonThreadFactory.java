package ch.sbb.polarion.extension.generic.util;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Thread factory that names its threads and makes them daemon, so they do not keep the JVM alive.
 * <p>
 * The threads get the class loader of this class as their context class loader instead of the caller's one. A thread
 * created from a webapp would otherwise keep the webapp's class loader, and Tomcat reports it as leaked when the
 * webapp stops before the bundle shuts the thread down.
 */
public class NamedDaemonThreadFactory implements ThreadFactory {
    private final AtomicInteger counter = new AtomicInteger(1);
    private final String namePrefix;

    public NamedDaemonThreadFactory(@NotNull String namePrefix) {
        this.namePrefix = namePrefix;
    }

    @Override
    public Thread newThread(@NotNull Runnable runnable) {
        Thread thread = Executors.defaultThreadFactory().newThread(runnable);
        thread.setDaemon(true);
        thread.setContextClassLoader(NamedDaemonThreadFactory.class.getClassLoader());
        thread.setName("%s-%s".formatted(namePrefix, counter.getAndIncrement()));
        return thread;
    }
}
