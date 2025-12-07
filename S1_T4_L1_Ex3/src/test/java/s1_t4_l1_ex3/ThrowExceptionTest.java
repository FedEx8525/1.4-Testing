package s1_t4_l1_ex3;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class ThrowExceptionTest {
    private ThrowException throwNumber;

    @BeforeEach
    void setUp() {
        throwNumber = new ThrowException();
    }

    @DisplayName("Test getNumber(index) throws IndexOutOffBoundsException")
    @Test
    void testGetNumberThrowsException() {
        IndexOutOfBoundsException e = assertThrows(IndexOutOfBoundsException.class, () ->
                throwNumber.getNumber(4));
    }


}
