package study;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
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
    @DisplayName("Set의 size() 메서드를 이용해 Set의 크기를 확인한다.")
    public void size_Set의_크기를_확인한다() {
        assertThat(numbers.size()).isEqualTo(3);
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3})
    @DisplayName("Set의 contains() 메서드를 이용해 1,2,3의 값이 존재하는지 확인한다.")
    public void contains_Set의_요소를_확인한다(int value) {
        assertTrue(numbers.contains(value));
    }

    @ParameterizedTest
    @CsvSource({
            "1, true",
            "2, true",
            "3, true",
            "4, false",
            "5, false"
    })
    @DisplayName("Set의 contains() 메서드가 값의 존재 여부를 판단하는지 확인한다. ")
    void contains_값이_존재하는지_검증한다(int input, boolean expected) {
        // when
        boolean actual = numbers.contains(input);

        // then
        assertThat(actual).isEqualTo(expected);
    }
}
