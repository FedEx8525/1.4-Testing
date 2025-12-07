package s1_t4_l2_ex6;

import org.junit.Test;

import static org.assertj.core.api.Assertions.*;

public class ThrowExceptionTest {

    @Test
    public void testGetNumberThrowsArrayIndexOutOfBounds() {
        ThrowException thrower = new ThrowException();

        final int invalidIndex = 4;

        assertThatThrownBy(() -> {
            thrower.getNumber(invalidIndex);
        })
                .isInstanceOf(ArrayIndexOutOfBoundsException.class)
                .hasMessageContaining(String.valueOf(invalidIndex));
    }

}
