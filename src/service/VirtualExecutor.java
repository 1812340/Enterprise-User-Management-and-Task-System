package service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualExecutor {

    // Java 21 virtual thread executor
    public static final ExecutorService EXECUTOR =
            Executors.newVirtualThreadPerTaskExecutor();
}
