package software.creational.singleton.variants;

/** Eager initialization: created when the class is loaded, so it is naturally thread-safe. */
public class EagerSingleton {

    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {
    }

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }
}
