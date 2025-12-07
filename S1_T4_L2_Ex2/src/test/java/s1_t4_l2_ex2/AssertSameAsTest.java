package s1_t4_l2_ex2;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AssertSameAsTest {

    @Test
    @DisplayName("Test whit assert J the method testIsSameAS() that proves that " +
            "the value of two integer objects is the same")
    void testIsSameAs () {

        Object object1 = new Object();
        Object object2 = object1;

        assertThat(object1).isSameAs(object2);
    }

    @Test
    @DisplayName("Test whit assert J the method testIsNotSame() that proves that " +
            "the value of two integer objects is not the same")
    void testIsNotSameAs () {

        Object object1 = new Object();
        Object object2 = new Object();

        assertThat(object1).isNotSameAs(object2);
    }

}
