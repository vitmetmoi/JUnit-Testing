import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    public void testIsPrime_basic() {
        assertFalse(Calculator.isPrime(1)); // đi vào nhánh n <= 1
        assertTrue(Calculator.isPrime(5)); // đi hết vòng lặp
    }

    @Test
    public void testSumToN() {
        assertEquals(15, Calculator.sumToN(5));
    }

    @Test
    public void testIsPrime_paths() {
        assertFalse(Calculator.isPrime(1)); // path 1
        assertFalse(Calculator.isPrime(4)); // path 2 (chia hết)
        assertTrue(Calculator.isPrime(7)); // path 3 (không chia hết)
    }
}