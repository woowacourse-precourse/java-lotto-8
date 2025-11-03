package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class BasicNumbersTest {

    static Stream<Arguments> validBasicNumbers() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6)),
                Arguments.of(List.of(40, 41, 42, 43, 44, 45))
        );
    }

    static Stream<Arguments> invalidBasicNumbers() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5)),
                Arguments.of(List.of(1, 2, 3, 4, 5, 6, 7)),
                Arguments.of(List.of(0, 1, 2, 3, 4, 5)),
                Arguments.of(List.of(1, 2, 3, 4, 5, 46))
        );
    }

    static Stream<Arguments> containsNumberTestCases() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), 3, true),
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), 1, true),
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), 6, true),
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), 7, false)
        );
    }

    @ParameterizedTest
    @MethodSource("validBasicNumbers")
    @DisplayName("경계값을 테스트한다")
    void 경계값을_테스트한다(List<Integer> numbers) {
        BasicNumbers basicNumbers = new BasicNumbers(numbers);

        assertThat(basicNumbers).isNotNull();
    }

    @ParameterizedTest
    @MethodSource("invalidBasicNumbers")
    @DisplayName("잘못된 당첨 번호는 예외가 발생한다")
    void 잘못된_당첨_번호는_예외가_발생한다(List<Integer> numbers) {
        assertThatThrownBy(() -> new BasicNumbers(numbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @MethodSource("containsNumberTestCases")
    @DisplayName("번호 포함 여부를 확인한다")
    void 번호_포함_여부를_확인한다(List<Integer> numbers, int target, boolean expected) {
        BasicNumbers basicNumbers = new BasicNumbers(numbers);

        boolean hasNumber = basicNumbers.hasNumber(target);

        assertThat(hasNumber).isEqualTo(expected);
    }
}
