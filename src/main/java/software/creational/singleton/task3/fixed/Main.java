package software.creational.singleton.task3.fixed;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Lab Task 3 (PART 2): FIXED with Double-Checked Locking ===");

        final int threadCount = 5;
        Thread[] threads = new Thread[threadCount];
        Set<Integer> distinctHashCodes = java.util.Collections.synchronizedSet(new HashSet<>());

        for (int i = 0; i < threadCount; i++) {
            threads[i] = new Thread(() -> {
                AuditLogger logger = AuditLogger.getInstance();
                int hash = System.identityHashCode(logger);
                distinctHashCodes.add(hash);
                System.out.println(Thread.currentThread().getName() + " got AuditLogger hash code: " + hash);
            }, "Thread-" + (i + 1));
        }

        for (Thread t : threads) {
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }

        System.out.println();
        System.out.println("Distinct hash codes seen : " + distinctHashCodes.size());
        System.out.println("Constructor ran          : " + AuditLogger.getInstancesCreated() + " time(s)");
        System.out.println(distinctHashCodes.size() == 1
                ? "SAFE: all 5 threads received the exact same instance."
                : "Unexpected: more than one instance was created.");
    }
}
