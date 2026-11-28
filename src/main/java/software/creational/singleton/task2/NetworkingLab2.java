package software.creational.singleton.task2;

/** Simulated client: Networking Lab 2. */
public class NetworkingLab2 {

    private final PrintSpooler spooler = PrintSpooler.getInstance();

    public PrintSpooler getSpooler() {
        return spooler;
    }

    public void submitJobs() {
        spooler.addPrintJob("NetworkingLab2", "Subnetting_Practice.pdf");
    }
}
