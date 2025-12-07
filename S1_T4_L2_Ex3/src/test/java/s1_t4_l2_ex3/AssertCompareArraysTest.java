package s1_t4_l2_ex3;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class AssertCompareArraysTest {

    @Test
    @DisplayName("Test whit assert J the method testArraysAreEquals() that proves if " +
            " two different arrays are identical.")
    void testArraysAreEquals () {

        int[] numbers1 = {1, 2, 3};
        int[] numbers2 = {1, 2, 3};

        assertThat(numbers1).containsExactly(numbers2);
    }
}
