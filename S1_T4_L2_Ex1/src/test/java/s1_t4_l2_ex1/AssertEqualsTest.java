package s1_t4_l2_ex1;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AssertEqualsTest {

    @Test
    @DisplayName("Test whit assert J the method testAreEquals() that proves that " +
            "the value of two integer objects is equal")

    void testAreEquals (){

        assertThat("abc").isEqualTo("abc");
    }

    @Test
    @DisplayName("Test assertion with assert J the method testAreNotEquals() that " +
            "proves that the value of two integer objects is equal")

    void testAreNotEquals (){

        assertThat("abc").isNotEqualTo("abcdef");
    }



}
