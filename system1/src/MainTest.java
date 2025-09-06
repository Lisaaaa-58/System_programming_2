import org.testng.annotations.Test;
import static org.testng.Assert.assertThrows;
import static org.testng.AssertJUnit.assertEquals;

public class MainTest {

    @Test
    public void testMultiplyByAdding() {
        System.out.println("Running testMultiplyByAdding...");
        assertEquals(20, Main.multiplyByAdding(4, 5));
        assertEquals(0, Main.multiplyByAdding(0, 5));
        assertEquals(0, Main.multiplyByAdding(4, 0));
        assertEquals(100, Main.multiplyByAdding(10, 10));
        assertEquals(1000, Main.multiplyByAdding(100, 10));
        System.out.println("testMultiplyByAdding passed ✓");
    }

    @Test
    public void testMultiplyByDividing() {
        System.out.println("Running testMultiplyByDividing...");
        assertEquals(20, Main.multiplyByDividing(4, 5));
        assertEquals(0, Main.multiplyByDividing(0, 5));
        assertEquals(100, Main.multiplyByDividing(10, 10));
        System.out.println("testMultiplyByDividing passed ✓");
    }

    @Test
    public void testMultiplyRecursive() {
        System.out.println("Running testMultiplyRecursive...");
        assertEquals(20, Main.multiplyRecursive(4, 5));
        assertEquals(0, Main.multiplyRecursive(0, 5));
        assertEquals(0, Main.multiplyRecursive(4, 0));
        assertEquals(100, Main.multiplyRecursive(10, 10));
        assertEquals(-20, Main.multiplyRecursive(4, -5));
        assertEquals(-20, Main.multiplyRecursive(-4, 5));
        assertEquals(20, Main.multiplyRecursive(-4, -5));
        System.out.println("testMultiplyRecursive passed ✓");
    }

    @Test
    public void testMultiplyWithLogs() {
        System.out.println("Running testMultiplyWithLogs...");
        assertEquals(20, Main.multiplyWithLogs(4, 5));
        assertEquals(0, Main.multiplyWithLogs(0, 5));
        assertEquals(0, Main.multiplyWithLogs(4, 0));
        assertEquals(100, Main.multiplyWithLogs(10, 10));
        assertEquals(6, Main.multiplyWithLogs(2, 3));
        System.out.println("testMultiplyWithLogs passed ✓");
    }

    @Test
    public void testMultiplyByShifting() {
        System.out.println("Running testMultiplyByShifting...");
        assertEquals(8, Main.multiplyByShifting(2, 4));
        assertEquals(16, Main.multiplyByShifting(2, 8));
        assertEquals(32, Main.multiplyByShifting(4, 8));
        assertEquals(0, Main.multiplyByShifting(0, 4));
        System.out.println("testMultiplyByShifting passed ✓");
    }

    @Test
    public void testEdgeCases() {
        System.out.println("Running testEdgeCases...");
        // Граничные случаи
        assertEquals(0, Main.multiplyByAdding(0, 0));
        assertEquals(0, Main.multiplyRecursive(0, 0));
        assertEquals(0, Main.multiplyWithLogs(0, 0));

        // Большие числа
        assertEquals(1000000, Main.multiplyByAdding(1000, 1000));
        assertEquals(1000000, Main.multiplyRecursive(1000, 1000));
        System.out.println("testEdgeCases passed ✓");
    }

    @Test
    public void testMultiplyByDividingWithZero() {
        System.out.println("Running testMultiplyByDividingWithZero...");
        assertThrows(ArithmeticException.class, () -> {
            Main.multiplyByDividing(5, 0);
        });
        System.out.println("testMultiplyByDividingWithZero passed ✓");
    }

    @Test
    public void testConsistencyBetweenMethods() {
        System.out.println("Running testConsistencyBetweenMethods...");
        int a = 7;
        int b = 6;

        int result1 = Main.multiplyByAdding(a, b);
        int result2 = Main.multiplyRecursive(a, b);
        int result3 = Main.multiplyWithLogs(a, b);

        System.out.println("Results: multiplyByAdding=" + result1 +
                ", multiplyRecursive=" + result2 +
                ", multiplyWithLogs=" + result3);

        assertEquals(42, result1);
        assertEquals(42, result2);
        assertEquals(42, result3);
        System.out.println("testConsistencyBetweenMethods passed ✓");
    }

    // Добавим метод для вывода информации перед всеми тестами
    @Test
    public void testSuiteInfo() {
        System.out.println("====================================");
        System.out.println("Starting MainTest test suite");
        System.out.println("Testing multiplication methods");
        System.out.println("====================================");
    }

    // Добавим метод для вывода информации после всех тестов
    @Test
    public void testSuiteComplete() {
        System.out.println("====================================");
        System.out.println("MainTest test suite completed");
        System.out.println("====================================");
    }
}