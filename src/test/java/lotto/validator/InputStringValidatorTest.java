package lotto.validator;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("입력 문자열 검증 테스트")
class InputStringValidatorTest {

    private final InputStringValidator validator = InputStringValidator.getInstance();

    @Test
    @DisplayName("유효한 입력은 검증 통과")
    void 유효한_입력은_검증_통과() {
        // given
        String validInput = "1,2,3,4,5,6";

        // when & then
        assertThatCode(() -> validator.validate(validInput))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("null 입력은 예외 발생")
    void null_입력은_예외_발생() {
        // given
        String nullInput = null;

        // when & then
        assertThatThrownBy(() -> validator.validate(nullInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열은 예외 발생")
    void 빈_문자열은_예외_발생() {
        // given
        String emptyInput = "";

        // when & then
        assertThatThrownBy(() -> validator.validate(emptyInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("공백만 있는 문자열은 예외 발생")
    void 공백만_있는_문자열은_예외_발생() {
        // given
        String blankInput = "   ";

        // when & then
        assertThatThrownBy(() -> validator.validate(blankInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("연속된 쉼표는 예외 발생")
    void 연속된_쉼표는_예외_발생() {
        // given
        String consecutiveCommas = "1,,2,3,4,5,6";

        // when & then
        assertThatThrownBy(() -> validator.validate(consecutiveCommas))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("쉼표로 시작하는 입력은 예외 발생")
    void 쉼표로_시작하는_입력은_예외_발생() {
        // given
        String startsWithComma = ",1,2,3,4,5,6";

        // when & then
        assertThatThrownBy(() -> validator.validate(startsWithComma))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("쉼표로 끝나는 입력은 예외 발생")
    void 쉼표로_끝나는_입력은_예외_발생() {
        // given
        String endsWithComma = "1,2,3,4,5,6,";

        // when & then
        assertThatThrownBy(() -> validator.validate(endsWithComma))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("쉼표를 제외한 구분자는 예외 발생")
    void 허용되지_않은_구분자는_예외_발생() {
        // given
        String invalidDelimiter = "1;2;3;4;5;6";

        // when & then
        assertThatThrownBy(() -> validator.validate(invalidDelimiter))
                .isInstanceOf(IllegalArgumentException.class);
    }
}