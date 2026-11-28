package software.creational.singleton.task2;

/** Simulated client: Software Lab 1. */
public class SoftwareLab1 {

    private final PrintSpooler spooler = PrintSpooler.getInstance();

    public PrintSpooler getSpooler() {
        return spooler;
    }

    public void submitJobs() {
        spooler.addPrintJob("SoftwareLab1", "OOP_Assignment.pdf");
        spooler.addPrintJob("SoftwareLab1", "Lab_Report_9.docx");
    }
}
