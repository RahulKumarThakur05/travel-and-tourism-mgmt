package travel.management.system;

/**
 * Headless regression checks for hotel charges, input validation and overflow.
 * Run from the repository root with a JDK:
 *   javac -d build/test-pricing src/travel/management/system/Conn.java src/travel/management/system/BookHotel.java test/travel/management/system/BookHotelPricingTest.java
 *   java -Djava.awt.headless=true -cp build/test-pricing travel.management.system.BookHotelPricingTest
 */
public final class BookHotelPricingTest {
    public static void main(String[] args) {
        expect(6000L, BookHotel.hotelPrice(1000, 200, 100, 2, 3, false, false));
        expect(7200L, BookHotel.hotelPrice(1000, 200, 100, 2, 3, true, false));
        expect(6600L, BookHotel.hotelPrice(1000, 200, 100, 2, 3, false, true));
        expect(7800L, BookHotel.hotelPrice(1000, 200, 100, 2, 3, true, true));
        expect(0L, BookHotel.hotelPrice(0, 0, 0, 1, 1, true, true));
        expect(3L, BookHotel.positiveCount(" 3 "));
        expect(Integer.MAX_VALUE, BookHotel.positiveCount("2147483647"));
        for (String invalid : new String[] {"", "0", "-1", "1.5", "abc", "2147483648"}) {
            reject(() -> BookHotel.positiveCount(invalid));
        }
        reject(() -> BookHotel.hotelPrice(-1, 0, 0, 1, 1, false, false));
        reject(() -> BookHotel.hotelPrice(1000, -1, 0, 1, 1, true, false));
        reject(() -> BookHotel.hotelPrice(1000, 0, -1, 1, 1, false, true));
        reject(() -> BookHotel.hotelPrice(1000, 0, 0, 0, 1, false, false));
        reject(() -> BookHotel.hotelPrice(1000, 0, 0, 1, -1, false, false));
        reject(() -> BookHotel.hotelPrice(Long.MAX_VALUE, 1, 0, 1, 1, true, false));
        reject(() -> BookHotel.hotelPrice(Long.MAX_VALUE, 0, 0, 2, 1, false, false));
        expect(99999999999999999L, BookHotel.hotelPrice(99999999999999999L, 0, 0, 1, 1, false, false));
        reject(() -> BookHotel.hotelPrice(100000000000000000L, 0, 0, 1, 1, false, false));
        System.out.println("22 hotel pricing regression checks passed.");
    }

    private static void expect(long expected, long actual) {
        if (expected != actual) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    private static void reject(Runnable operation) {
        try {
            operation.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Invalid booking input was accepted");
    }
}
