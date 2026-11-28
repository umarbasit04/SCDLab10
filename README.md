# Lab 09 – Creational Design Patterns: The Singleton Pattern

## Description
Solution for **Lab Task 09** of **Software Construction** (5th Semester, Software Engineering,
UET Abbottabad Campus, Instructor: Engr. Rizwan Shah).

## Objective
Apply creational software construction principles by designing centralized, memory-safe,
and thread-safe Singleton components that prevent duplicate resource allocation and
maintain consistent shared state across modules.

## Technologies Used
Java 17, Apache Maven, NetBeans IDE, JUnit 5

## Project Structure
```
SingletonPatternLab/
├── pom.xml
└── src/
    ├── main/java/software/creational/singleton/
    │   ├── UniversityConfigManager.java      guided walkthrough from the lab manual (has its own main)
    │   ├── task1/   DatabaseConnectionManager, StudentPortal, FeeBillingService, AttendanceTracker, Main
    │   ├── task2/   PrintSpooler, SoftwareLab1, NetworkingLab2, Main
    │   ├── task3/
    │   │   ├── naive/   AuditLogger (no synchronization), Main  -> shows the race condition
    │   │   └── fixed/   AuditLogger (volatile + double-checked locking), Main
    │   └── variants/    EagerSingleton, EnumSingleton, VariantsDemo (extra, for comparison)
    └── test/java/...    JUnit 5 tests
```

## Tasks Completed
- **Walkthrough – UniversityConfigManager:** classic lazy Singleton; two modules share one
  configuration object (`==` is true, same identity hash code).
- **Task 1 – Database Connection Manager (Lazy Singleton):** `StudentPortal`,
  `FeeBillingService` and `AttendanceTracker` all receive the same `DatabaseConnectionManager`;
  a static counter proves the constructor ran only once.
- **Task 2 – Campus Print Spooler:** `SoftwareLab1` and `NetworkingLab2` share one
  `PrintSpooler` queue; three jobs are processed in FIFO order with none lost.
- **Task 3 – Race conditions:** a naive lazy `AuditLogger` (with `Thread.sleep(50)`) creates
  several instances under 5 threads; the fixed version uses `volatile` plus double-checked
  locking and always gives one instance.

## How to Run the Code
In NetBeans open a file below and use right-click → **Run File**:
- `UniversityConfigManager.java`
- `task1/Main.java`
- `task2/Main.java`
- `task3/naive/Main.java` (run it a few times – the race is timing dependent)
- `task3/fixed/Main.java`
- `variants/VariantsDemo.java` (optional)

## How to Run the Tests
- NetBeans: right-click the project → **Test**
- Command line: `mvn test`

## Author
[Student Name] – [Registration Number]
