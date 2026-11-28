package software.creational.singleton.task2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PrintSpoolerTest {

    @BeforeEach
    void emptyTheSharedQueue() {
        // The spooler is a Singleton, so its queue survives between tests: drain it first.
        PrintSpooler spooler = PrintSpooler.getInstance();
        while (spooler.getPendingJobCount() > 0) {
            spooler.processNextJob();
        }
    }

    @Test
    void bothLabs_getTheSameSpooler() {
        assertSame(new SoftwareLab1().getSpooler(), new NetworkingLab2().getSpooler());
    }

    @Test
    void jobsFromBothLabs_shareOneQueue() {
        SoftwareLab1 lab1 = new SoftwareLab1();
        NetworkingLab2 lab2 = new NetworkingLab2();
        lab1.submitJobs();   // 2 jobs
        lab2.submitJobs();   // 1 job
        assertEquals(3, lab1.getSpooler().getPendingJobCount());
        assertEquals(3, lab2.getSpooler().getPendingJobCount());
    }

    @Test
    void jobsAreProcessedInFifoOrder() {
        PrintSpooler spooler = PrintSpooler.getInstance();
        spooler.addPrintJob("SoftwareLab1", "A.pdf");
        spooler.addPrintJob("SoftwareLab1", "B.pdf");
        spooler.addPrintJob("NetworkingLab2", "C.pdf");

        assertEquals("SoftwareLab1 -> A.pdf", spooler.processNextJob());
        assertEquals("SoftwareLab1 -> B.pdf", spooler.processNextJob());
        assertEquals("NetworkingLab2 -> C.pdf", spooler.processNextJob());
    }

    @Test
    void processingAnEmptyQueue_returnsNull() {
        assertNull(PrintSpooler.getInstance().processNextJob());
    }
}
