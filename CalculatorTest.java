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
}