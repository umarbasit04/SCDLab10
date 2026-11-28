package software.creational.singleton.task3.naive;

/**
 * Lab Task 3 (PART 1): a NAIVE lazy Singleton - no synchronization.
 * Thread.sleep(50) simulates slow initialization, which makes the race condition easy to see.
 */
public class AuditLogger {

    private static AuditLogger instance;
    private static int instancesCreated = 0;

    private AuditLogger() {
        instancesCreated++;
    }

    public static AuditLogger getInstance() {
        if (instance == null) {                 // several threads can pass this check together...
            try {
                Thread.sleep(50);               // simulated initialization latency
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            instance = new AuditLogger();       // ...and each one creates its own object
        }
        return instance;
    }

    public static int getInstancesCreated() {
        return instancesCreated;
    }
}
