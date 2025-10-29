package study;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class SetTest {
    private Set<Integer> numbers;

    @BeforeEach
    void setUp() {
        numbers = new HashSet<>();
        numbers.add(1);
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
    }

    @Test
    @DisplayName("size 메서드로 Set의 크기 확인하기")
    void Set_크기_확인() {
        assertThat(numbers.size()).isEqualTo(3);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("contains 메서드로 Set의 내부 값 확인하기")
    void Set_내부_값_확인(int element) {
        assertTrue(numbers.contains(element));
    }

    @ParameterizedTest
    @CsvSource(value = {
            "1,true",
            "2,true",
            "3,true",
            "4,false",
            "5,false",
            "6,false"
    }, delimiter = ',')
    @DisplayName("contains 메서드로 Set의 내부 값이 일치할 다를 경우 모두 확인하기")
    void contains_메서드로_True와_False_값_확인(int element, boolean expected) {
        assertEquals(expected, numbers.contains(element));
    }
}
