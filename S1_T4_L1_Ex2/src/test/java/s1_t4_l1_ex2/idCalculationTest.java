package s1_t4_l1_ex2;

import s1_t4_l1_ex2.IdCalculation;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class idCalculationTest {
    private IdCalculation calculation = new IdCalculation();

    @ParameterizedTest
    @CsvSource({
            "46988526, D",
            "12345678, Z",
            "87654321, X",
            "77788899, R",
            "23456789, D",
            "62624498, Y",
            "78910123, K",
            "93847562, H",
            "19374628, A",
            "28760987, Q"
    })

    void testIdCalculationReturnsTheCorrectValidLetter(int idNumber, char letter) {
        char validLetter = calculation.calculator(idNumber);
        assertEquals(letter, validLetter, "The method NOT return the right letter");
    }






}
