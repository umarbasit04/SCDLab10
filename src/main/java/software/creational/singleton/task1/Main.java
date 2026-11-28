package software.creational.singleton.task1;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Lab Task 1: Database Connection Manager (Lazy Singleton) ===");

        StudentPortal portal = new StudentPortal();
        FeeBillingService billing = new FeeBillingService();
        AttendanceTracker attendance = new AttendanceTracker();

        DatabaseConnectionManager c1 = portal.getConnection();
        DatabaseConnectionManager c2 = billing.getConnection();
        DatabaseConnectionManager c3 = attendance.getConnection();

        System.out.println();
        System.out.println("StudentPortal      hash code: " + System.identityHashCode(c1));
        System.out.println("FeeBillingService  hash code: " + System.identityHashCode(c2));
        System.out.println("AttendanceTracker  hash code: " + System.identityHashCode(c3));

        System.out.println();
        portal.run();
        billing.run();
        attendance.run();

        System.out.println();
        System.out.println("c1 == c2 : " + (c1 == c2));
        System.out.println("c2 == c3 : " + (c2 == c3));
        System.out.println("c1 == c3 : " + (c1 == c3));
        System.out.println("Constructor executed " + DatabaseConnectionManager.getConstructorCallCount()
                + " time(s) -> only one connection object was created.");
    }
}
