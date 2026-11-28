package software.creational.singleton.task3.naive;

import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Lab Task 3 (PART 1): NAIVE Lazy Singleton - race condition ===");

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
            t.start();                           // all five start at almost the same moment
        }
        for (Thread t : threads) {
            t.join();                            // wait for all to finish
        }

        System.out.println();
        System.out.println("Distinct hash codes seen : " + distinctHashCodes.size());
        System.out.println("Constructor ran          : " + AuditLogger.getInstancesCreated() + " time(s)");
        System.out.println(distinctHashCodes.size() > 1
                ? "RACE CONDITION: more than one instance of a 'Singleton' was created!"
                : "Only one instance this time - run again, the race is timing dependent.");
    }
}
