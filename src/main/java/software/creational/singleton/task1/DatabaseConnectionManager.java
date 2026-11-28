package software.creational.singleton.task1;

/**
 * Lab Task 1: Lazy Singleton for a (simulated) database connection.
 * Every module shares ONE connection instead of opening its own.
 */
public class DatabaseConnectionManager {

    private static DatabaseConnectionManager instance;

    // Counts how many times the constructor has run (should stay at 1).
    private static int constructorCallCount = 0;

    private final String connectionUrl;

    private DatabaseConnectionManager() {
        constructorCallCount++;
        this.connectionUrl = "jdbc:mysql://localhost:3306/university_db";
        System.out.println("[DB] Opening connection to " + connectionUrl
                + "  (constructor call #" + constructorCallCount + ")");
    }

    public static DatabaseConnectionManager getInstance() {
        if (instance == null) {
            instance = new DatabaseConnectionManager();
        }
        return instance;
    }

    public static int getConstructorCallCount() {
        return constructorCallCount;
    }

    public void executeQuery(String moduleName, String sql) {
        System.out.println("[DB] " + moduleName + " ran query: " + sql);
    }
}
