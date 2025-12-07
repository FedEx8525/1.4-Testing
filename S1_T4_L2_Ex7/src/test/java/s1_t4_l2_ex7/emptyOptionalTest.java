package s1_t4_l2_ex7;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

public class emptyOptionalTest {
    Optional<String> emptyOptional= Optional.empty();

    @DisplayName("Test that Optional object is empty")
    @Test
    void testOptionalIsEmpty (){
        assertThat(emptyOptional).isEmpty();
    }

}
