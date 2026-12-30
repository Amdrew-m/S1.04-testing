package level1.exercise2;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class CalculoDniTest {
    private final CalculoDni calculoDni = new CalculoDni();

    @ParameterizedTest
    @CsvSource({
            "12345678, Z",
            "87654321, X",
            "11111111, H",
            "22222222, J",
            "45678901, G",
            "99999999, R",
            "0, T",
            "1, R",
            "23, T",
            "30, F"

    })
    void calculateLetterReturnsCorrectLetter(int dniNumber, char expectedLetter) {
        char letter = calculoDni.calculateLetter(dniNumber);
        assertEquals(expectedLetter, letter);
    }

    @ParameterizedTest
    @CsvSource({
            "-1",
            "-5",
            "100000000",
            "123456789"
    })
    void invalidNumberThrowsException(int dniNumber) {
        assertThrows(IllegalArgumentException.class, () -> calculoDni.calculateLetter(dniNumber));
    }


}
