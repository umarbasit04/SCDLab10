package software.creational.singleton.task2;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 2: Campus Print Spooler (Shared State) ===");

        SoftwareLab1 lab1 = new SoftwareLab1();
        NetworkingLab2 lab2 = new NetworkingLab2();

        System.out.println("Both labs share one spooler (lab1 == lab2): "
                + (lab1.getSpooler() == lab2.getSpooler()));
        System.out.println("Hash codes: " + System.identityHashCode(lab1.getSpooler())
                + " and " + System.identityHashCode(lab2.getSpooler()));
        System.out.println();

        lab1.submitJobs();      // two jobs from SoftwareLab1
        lab2.submitJobs();      // one job from NetworkingLab2

        System.out.println();
        System.out.println("Pending jobs seen by SoftwareLab1 : " + lab1.getSpooler().getPendingJobCount());
        System.out.println("Pending jobs seen by NetworkingLab2: " + lab2.getSpooler().getPendingJobCount());
        System.out.println();

        // Process everything in FIFO order.
        PrintSpooler spooler = PrintSpooler.getInstance();
        while (spooler.getPendingJobCount() > 0) {
            spooler.processNextJob();
        }
        System.out.println();
        System.out.println("Pending jobs after processing: " + spooler.getPendingJobCount());
    }
}
