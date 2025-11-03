package lotto.validator;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("당첨 번호 검증 테스트")
class WinningNumbersValidatorTest {

    private final WinningNumbersValidator validator = WinningNumbersValidator.getInstance();

    @Test
    @DisplayName("유효한 당첨 번호는 검증 통과")
    void 유효한_당첨_번호는_검증_통과() {
        // given
        List<Integer> validNumbers = List.of(1, 2, 3, 4, 5, 6);

        // when & then
        assertThatCode(() -> validator.validate(validNumbers))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("null 입력은 예외 발생")
    void null_입력은_예외_발생() {
        // given
        List<Integer> nullNumbers = null;

        // when & then
        assertThatThrownBy(() -> validator.validate(nullNumbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 리스트는 예외 발생")
    void 빈_리스트는_예외_발생() {
        // given
        List<Integer> emptyNumbers = List.of();

        // when & then
        assertThatThrownBy(() -> validator.validate(emptyNumbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("null 요소가 포함된 리스트는 예외 발생")
    void null_요소가_포함된_리스트는_예외_발생() {
        // given
        List<Integer> numbersWithNull = Arrays.asList(1, 2, 3, null, 5, 6);

        // when & then
        assertThatThrownBy(() -> validator.validate(numbersWithNull))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("6개가 아닌 번호는 예외 발생")
    void 여섯개가_아닌_번호는_예외_발생() {
        // given
        List<Integer> invalidSizeNumbers = List.of(1, 2, 3, 4, 5);

        // when & then
        assertThatThrownBy(() -> validator.validate(invalidSizeNumbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("중복된 번호는 예외 발생")
    void 중복된_번호는_예외_발생() {
        // given
        List<Integer> duplicateNumbers = List.of(1, 2, 3, 4, 5, 5);

        // when & then
        assertThatThrownBy(() -> validator.validate(duplicateNumbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("범위를 벗어난 번호는 예외 발생 - 최소값")
    void 범위를_벗어난_번호는_예외_발생_최소값() {
        // given
        List<Integer> belowMinNumbers = List.of(0, 1, 2, 3, 4, 5);

        // when & then
        assertThatThrownBy(() -> validator.validate(belowMinNumbers))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("범위를 벗어난 번호는 예외 발생 - 최대값")
    void 범위를_벗어난_번호는_예외_발생_최대값() {
        // given
        List<Integer> aboveMaxNumbers = List.of(1, 2, 3, 4, 5, 46);

        // when & then
        assertThatThrownBy(() -> validator.validate(aboveMaxNumbers))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
