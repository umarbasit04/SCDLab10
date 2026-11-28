package software.creational.singleton.task3.fixed;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.Test;

public class FixedAuditLoggerTest {

    @Test
    void fiveConcurrentThreads_allGetTheSameInstance() throws InterruptedException {
        Set<Integer> hashCodes = Collections.synchronizedSet(new HashSet<>());
        Thread[] threads = new Thread[5];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> hashCodes.add(System.identityHashCode(AuditLogger.getInstance())));
        }
        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }

        assertEquals(1, hashCodes.size());
        assertEquals(1, AuditLogger.getInstancesCreated());
    }
}
