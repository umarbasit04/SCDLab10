package software.creational.singleton.task1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

public class DatabaseConnectionManagerTest {

    @Test
    void threeModules_shareOneConnectionObject() {
        StudentPortal portal = new StudentPortal();
        FeeBillingService billing = new FeeBillingService();
        AttendanceTracker attendance = new AttendanceTracker();

        assertSame(portal.getConnection(), billing.getConnection());
        assertSame(billing.getConnection(), attendance.getConnection());
    }

    @Test
    void constructorRunsOnlyOnce_nomatterHowManyTimesGetInstanceIsCalled() {
        DatabaseConnectionManager.getInstance();
        DatabaseConnectionManager.getInstance();
        DatabaseConnectionManager.getInstance();
        assertEquals(1, DatabaseConnectionManager.getConstructorCallCount());
    }
}
