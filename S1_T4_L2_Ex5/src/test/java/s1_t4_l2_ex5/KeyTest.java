package s1_t4_l2_ex5;

import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;


public class KeyTest {
    Map<String, String> directorsAndFilms;

    @BeforeEach
    void setUp() {
        directorsAndFilms = new HashMap<>();

        directorsAndFilms.put("Tarantino", "Reservoir Dogs");
        directorsAndFilms.put("Nolan", "Interstellar");
        directorsAndFilms.put("Cameron", "Avatar");
    }

    @DisplayName("Test if directorsAndFilms HashMap has one of the key added")
    @Test
    void testMapHasKey () {
        assertThat(directorsAndFilms).containsKey("Nolan");
    }

}
