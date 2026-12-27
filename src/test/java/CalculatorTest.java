import java.math.BigDecimal;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    @ParameterizedTest
    @CsvSource({"1250,15,1062.50", "350,0,350.00", "350,100,0.00",
                "0,25,0.00", "19.99,50,10.00", "19.97,10,17.97"})
    void calculatesPrice(String price, int discount, String expected) {
        assertEquals(new BigDecimal(expected),
                Calculator.discountedPrice(new BigDecimal(price), discount));
    }

    @ParameterizedTest
    @CsvSource({"-1,10", "50,-1", "50,101"})
    void rejectsInvalidInput(String price, int discount) {
        assertThrows(IllegalArgumentException.class,
                () -> Calculator.discountedPrice(new BigDecimal(price), discount));
    }
}
