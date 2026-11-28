package software.creational.singleton.variants;

public class VariantsDemo {

    public static void main(String[] args) {
        System.out.println("=== Extra: Eager and Enum Singleton ===");

        System.out.println("Eager same instance: "
                + (EagerSingleton.getInstance() == EagerSingleton.getInstance()));

        EnumSingleton a = EnumSingleton.INSTANCE;
        EnumSingleton b = EnumSingleton.INSTANCE;
        a.nextNumber();
        System.out.println("Enum same instance : " + (a == b));
        System.out.println("Enum shared state  : b.nextNumber() = " + b.nextNumber() + "  (continues from a)");
    }
}
