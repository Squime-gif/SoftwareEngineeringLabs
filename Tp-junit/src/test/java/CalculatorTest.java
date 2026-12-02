import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class CalculatorTest {

    @Test
    void add_twoPositiveNumbers_shouldReturnSum() {
        // Arrange
         Calculator calc = new Calculator();
        // Act
        int result = calc.add(2, 3);
        // Assert
         assertEquals(5, result, "2 + 3 should equal 5");
         }



    @Test
    void subtract_twoPositiveNumbers_shouldReturnResult() {
        Calculator calc = new Calculator();
        // Act
        int result = calc.subtract(7, 3);
        // Assert
        assertEquals(4, result, "7 -3 should equal 4");
    }


    @Test
    void multiply() {
        Calculator calc = new Calculator();
        // Act
        int result = calc.multiply(7, 3);
        // Assert
        assertEquals(21, result, "7*3 should equal 21");

    }

    @Test
    void divide() {
        Calculator calc = new Calculator();
        // Act
//        double result = calc.divide(6, 0);
        // Assert
//        assertEquals(2, result, "7/3 should equal 2");
        assertThrows(ArithmeticException.class, ()->calc.divide(6, 0));

    }
}