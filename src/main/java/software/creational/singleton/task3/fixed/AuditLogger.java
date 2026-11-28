package software.creational.singleton.task3.fixed;

/**
 * Lab Task 3 (PART 2): thread-safe Singleton using Double-Checked Locking.
 * 'volatile' makes sure every thread sees the fully built instance.
 * The same Thread.sleep(50) is kept so the fix is tested under the same latency.
 */
public class AuditLogger {

    private static volatile AuditLogger instance;
    private static int instancesCreated = 0;

    private AuditLogger() {
        instancesCreated++;
    }

    public static AuditLogger getInstance() {
        if (instance == null) {                         // 1st check: no lock (fast path)
            synchronized (AuditLogger.class) {          // only one thread at a time gets in
                if (instance == null) {                 // 2nd check: still null once I hold the lock?
                    try {
                        Thread.sleep(50);               // simulated initialization latency
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                    instance = new AuditLogger();
                }
            }
        }
        return instance;
    }

    public static int getInstancesCreated() {
        return instancesCreated;
    }
}
