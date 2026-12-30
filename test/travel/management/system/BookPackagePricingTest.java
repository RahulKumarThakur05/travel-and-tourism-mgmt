package travel.management.system;

/**
 * Dependency-free regression checks for package pricing and quantity validation.
 * From the repository root, with a JDK installed:
 *   javac -d build/test-pricing src/travel/management/system/Conn.java src/travel/management/system/BookPackage.java test/travel/management/system/BookPackagePricingTest.java
 *   java -Djava.awt.headless=true -cp build/test-pricing travel.management.system.BookPackagePricingTest
 */
public final class BookPackagePricingTest {
    public static void main(String[] args) {
        expectPrice("Gold Package", "2", 24000L);
        expectPrice("Silver Package", "1", 25000L);
        expectPrice("Bronze Package", " 3 ", 96000L);
        expectPrice("Bronze Package", "2147483647", 68719476704000L);

        for (String invalid : new String[] {"", "  ", "0", "-1", "1.5", "abc", "2147483648"}) {
            expectRejected("Gold Package", invalid);
        }
        expectRejected("Unknown Package", "1");
        System.out.println("12 package pricing regression checks passed.");
    }

    private static void expectPrice(String packageName, String quantity, long expected) {
        long actual = BookPackage.packagePrice(packageName, quantity);
        if (actual != expected) {
            throw new AssertionError(packageName + " x " + quantity + ": expected " + expected + ", got " + actual);
        }
    }

    private static void expectRejected(String packageName, String quantity) {
        try {
            BookPackage.packagePrice(packageName, quantity);
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Unexpectedly accepted " + packageName + " x " + quantity);
    }
}
