package software.creational.singleton.variants;

/**
 * Enum Singleton: the JVM guarantees exactly one INSTANCE, even against
 * reflection and serialization attacks. Usually the safest choice in Java.
 */
public enum EnumSingleton {
    INSTANCE;

    private int counter = 0;

    public int nextNumber() {
        return ++counter;
    }
}
