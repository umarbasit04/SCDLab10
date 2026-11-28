package software.creational.singleton;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

public class UniversityConfigManagerTest {

    @Test
    void getInstance_alwaysReturnsTheSameObject() {
        assertSame(UniversityConfigManager.getInstance(), UniversityConfigManager.getInstance());
    }

    @Test
    void stateChangedThroughOneReference_isSeenThroughTheOther() {
        UniversityConfigManager a = UniversityConfigManager.getInstance();
        UniversityConfigManager b = UniversityConfigManager.getInstance();
        a.setActiveSemester("Spring 2027");
        assertEquals("Spring 2027", b.getActiveSemester());
    }
}
