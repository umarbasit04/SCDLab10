package software.creational.singleton.task2;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Lab Task 2: one print queue shared by every computer lab.
 * getInstance() and the queue methods are synchronized so two labs submitting
 * at the same moment cannot corrupt the queue.
 */
public class PrintSpooler {

    private static PrintSpooler instance;

    private final Queue<String> pendingJobs = new LinkedList<>();

    private PrintSpooler() {
        System.out.println("[Spooler] PrintSpooler created once.");
    }

    public static synchronized PrintSpooler getInstance() {
        if (instance == null) {
            instance = new PrintSpooler();
        }
        return instance;
    }

    public synchronized void addPrintJob(String labName, String documentName) {
        pendingJobs.add(labName + " -> " + documentName);
        System.out.println("[Spooler] Job added by " + labName + ": " + documentName
                + "  (pending: " + pendingJobs.size() + ")");
    }

    /** Prints and removes the oldest job (FIFO). Returns it, or null if the queue is empty. */
    public synchronized String processNextJob() {
        String job = pendingJobs.poll();
        if (job == null) {
            System.out.println("[Spooler] No jobs to process.");
        } else {
            System.out.println("[Spooler] Printing: " + job + "  (pending: " + pendingJobs.size() + ")");
        }
        return job;
    }

    public synchronized int getPendingJobCount() {
        return pendingJobs.size();
    }
}
