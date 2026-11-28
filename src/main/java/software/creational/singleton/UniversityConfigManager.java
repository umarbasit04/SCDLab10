package software.creational.singleton;

// 1. The Singleton Class (Controlled Instantiation)
public class UniversityConfigManager {

    // Private static field holding the single shared instance
    private static UniversityConfigManager instance;

    private String universityName;
    private String activeSemester;
    private int maxCreditHours;

    // 2. Private Constructor (Blocks external 'new UniversityConfigManager()')
    private UniversityConfigManager() {
        this.universityName = "UET Peshawar - Abbottabad Campus";
        this.activeSemester = "Fall 2026";
        this.maxCreditHours = 18;
        System.out.println("[System] UniversityConfigManager initialized once in memory.");
    }

    // 3. Public Static Global Access Point
    public static UniversityConfigManager getInstance() {
        if (instance == null) {
            instance = new UniversityConfigManager();
        }
        return instance;
    }

    // Shared configuration getters and setters
    public String getActiveSemester() {
        return activeSemester;
    }

    public void setActiveSemester(String activeSemester) {
        this.activeSemester = activeSemester;
    }

    public void displayConfig(String callerModule) {
        System.out.println("[" + callerModule + "] " + universityName
                + " | Semester: " + activeSemester
                + " | Max Credits: " + maxCreditHours);
    }

    // Client Verification
    public static void main(String[] args) {
        // Module A requests configuration
        UniversityConfigManager admissionConfig = UniversityConfigManager.getInstance();
        admissionConfig.displayConfig("Admission Module");

        // Module B requests configuration
        UniversityConfigManager examConfig = UniversityConfigManager.getInstance();

        // Update state via Module A
        admissionConfig.setActiveSemester("Spring 2027");

        // Verify Module B immediately sees the updated state
        examConfig.displayConfig("Examination Module");

        // Prove both references point to the exact same object in heap memory
        System.out.println("Same Instance (admissionConfig == examConfig): "
                + (admissionConfig == examConfig));
        System.out.println("Admission HashCode: " + System.identityHashCode(admissionConfig));
        System.out.println("Exam HashCode: " + System.identityHashCode(examConfig));
    }
}
